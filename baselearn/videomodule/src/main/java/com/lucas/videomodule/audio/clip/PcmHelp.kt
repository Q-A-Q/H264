package com.lucas.videomodule.audio.clip

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import android.util.Log
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.nio.ByteBuffer


/**
 * @author lucas
 * @data 2024/4/10
 * @desc
 */
object PcmHelp {
    private const val TAG = "PcmHelp"
    private var audioTrack: AudioTrack? = null

    @SuppressLint("WrongConstant")
    @Throws(Exception::class)
    fun clip(sourcePath: String, outPath: String, begin: Long, end: Long) {
        if (begin > end) {
            Log.i(TAG, "invalid time")
            return
        }
        /** 步骤一获取轨道信息*/
        //解码器
        val mediaExtractor = MediaExtractor()
        //设置数据源
        mediaExtractor.setDataSource(sourcePath)
        //过滤轨道
        val audioTrack = selectTrack(mediaExtractor)
        Log.i(TAG, "audioTrack:$audioTrack")
        //选择轨道
        mediaExtractor.selectTrack(audioTrack)
        //seek：timeUs是指定的时间点，单位是微秒
        mediaExtractor.seekTo(begin, MediaExtractor.SEEK_TO_NEXT_SYNC)
        //获取轨道信息
        val format = mediaExtractor.getTrackFormat(audioTrack)

        /** 步骤二 初始化解码器,相关配置：输出地址，容器等*/
        //创建解码器-根据解压得到的format
        val mediaCodec =
            MediaCodec.createDecoderByType(format.getString(MediaFormat.KEY_MIME) ?: "")
        val mediaCodecBufferInfo = MediaCodec.BufferInfo()
        //设置解码器参数
        mediaCodec.configure(format, null, null, 0)
        //开始解码
        mediaCodec.start()
        //设置解码数据容器最大
        val maxBufferSize = if (format.containsKey(MediaFormat.KEY_MAX_INPUT_SIZE)) {
            format.getInteger(MediaFormat.KEY_MAX_INPUT_SIZE)
        } else {
            100 * 1000
        }
        //设置解码数据容器
        val readPcmBuffer = ByteBuffer.allocateDirect(maxBufferSize)

        //设置输出后文件
        val outPCM = File(outPath)
        val writeChannel = FileOutputStream(outPCM).channel


        /** 步骤二 解码读取文件，核心：1.解压器解压数据 2.判断时长丢弃内容 3.解码数据*/
        while (true) {
            Log.i(TAG, "解压器解压数据")
            //查询解码器可用内容
            val inIndex = mediaCodec.dequeueInputBuffer(1000)

            val inputBuffer = mediaCodec.getInputBuffer(inIndex)

            Log.i(TAG, "inIndex：$inIndex")
            //读取解压数据到解码器内
            if (inIndex > 0) {
                //视频当前时间戳
                val sampleTime = mediaExtractor.sampleTime
                Log.i(TAG, "判断时长:$sampleTime")
                if (sampleTime == -1L) {
                    Log.i(TAG, "时长-1，跳出循环")
                    break
                } else if (sampleTime < begin) {
                    //丢弃
                    Log.i(TAG, "时长小于开始时间，丢弃当前帧")
                    mediaExtractor.advance()
                } else if (sampleTime > end) {
                    Log.i(TAG, "时长大于开始时间跳出循环")
                    break
                }
                Log.i(TAG, "sampleTime:$sampleTime")
                //核心点：解压数据
                //读取到的数据大小
                mediaCodecBufferInfo.size = mediaExtractor.readSampleData(readPcmBuffer, 0)
                //读取的时间
                mediaCodecBufferInfo.presentationTimeUs = sampleTime
                //是否可用的标志位
                mediaCodecBufferInfo.flags = mediaExtractor.sampleFlags

                //获取真实数据
                val pcmContent = ByteArray(readPcmBuffer.remaining())
                readPcmBuffer.get(pcmContent)

                //解码数据
                Log.i(TAG, "解码数据")
                inputBuffer?.clear()
                inputBuffer?.put(pcmContent)
                mediaCodec.queueInputBuffer(
                    inIndex,
                    0,
                    mediaCodecBufferInfo.size,
                    mediaCodecBufferInfo.presentationTimeUs,
                    mediaCodecBufferInfo.flags
                )

                //释放当前解压
                mediaExtractor.advance()
            }

            val outIndex = mediaCodec.dequeueOutputBuffer(mediaCodecBufferInfo, 1000)
            Log.i(TAG, "outIndex：$outIndex")
            if (outIndex >= 0) {
                Log.i(TAG, "-----------解码完成读取文件---------------")
                val decodeBuffer = mediaCodec.getOutputBuffer(outIndex)
                writeChannel.write(decodeBuffer)
                mediaCodec.releaseOutputBuffer(outIndex, false)
            }
        }
        writeChannel.close()
        mediaExtractor.release()
        mediaCodec.stop()
        mediaCodec.release()
    }

    //    寻找音频轨
    fun selectTrack(extractor: MediaExtractor): Int {
        val numTracks = extractor.trackCount
        for (i in 0 until numTracks) {
//            轨道配置信息， 码流读取 ，sps  pps 解析
            val format = extractor.getTrackFormat(i)
            //轨道类型
            val mime = format.getString(MediaFormat.KEY_MIME)
            if (mime!!.startsWith("audio")) {
                return i
            }
        }
        return -1
    }


    @Throws(IOException::class)
    fun mixPcm(
        pcm1Path: String?, pcm2Path: String?, toPath: String?, vol1: Int, vol2: Int
    ) {
        val volume1 = vol1 / 100f * 1
        val volume2 = vol2 / 100f * 1

//待混音的两条数据流 还原 傅里叶 复杂
        val is1 = FileInputStream(pcm1Path)
        val is2 = FileInputStream(pcm2Path)
        var end1 = false
        var end2 = false

// 输出的数据流
        val fileOutputStream = FileOutputStream(toPath)
        val buffer1 = ByteArray(2048)
        val buffer2 = ByteArray(2048)
        val buffer3 = ByteArray(2048)
        var temp2: Short
        var temp1: Short
        while (!end1 || !end2) {
            if (!end2) {
                end2 = (is2.read(buffer2) == -1)
            }
            if (!end1) {
                end1 = (is1.read(buffer1) == -1)
            }
            var voice = 0

//2个字节
            var i = 0
            while (i < buffer2.size) {


//前 低字节 1 后面低字节 2 声量值
// 32767 -32768
                temp1 =
                    ((buffer1[i].toInt() and 0xff) or ((buffer1[i + 1].toInt() and 0xff shl 8))).toShort()
                temp2 =
                    ((buffer2[i].toInt() and 0xff) or ((buffer2[i + 1].toInt() and 0xff shl 8))).toShort()
                voice = (temp1 * volume1 + temp2 * volume2).toInt()
                if (voice > 32767) {
                    voice = 32767
                } else if (voice < -32768) {
                    voice = -32768
                }
                //
                buffer3[i] = (voice and 0xFF).toByte()
                buffer3[i + 1] = (voice ushr 8 and 0xFF).toByte()
                i += 2
            }
            fileOutputStream.write(buffer3)
        }
        is1.close()
        is2.close()
        fileOutputStream.close()
    }


    fun initPlay() {
        Log.i("Tag8", "go there")
        //配置播放器
        //音乐类型,扬声器播放
        val streamType = AudioManager.STREAM_MUSIC

        //录音时采用的采样频率,所有播放时同样的采样频率
        val sampleRate = 44100

        //单声道,和录音时设置的一样
        val channelConfig = AudioFormat.CHANNEL_OUT_MONO

        // 录音使用16bit,所有播放时同样采用该方式
        val audioFormat = AudioFormat.ENCODING_PCM_16BIT

        //流模式
        val mode = AudioTrack.MODE_STREAM


        //计算最小buffer大小
        val minBufferSize = AudioTrack.getMinBufferSize(sampleRate, channelConfig, audioFormat)


        //构造AudioTrack 不能小于AudioTrack的最低要求，也不能小于我们每次读的大小
        audioTrack = AudioTrack(
            streamType, sampleRate, channelConfig, audioFormat,
            minBufferSize, mode
        )
        audioTrack?.setVolume(16f)
    }

    fun doPlay(mBuffer: ByteArray) {
        audioTrack?.play()
        val ret: Int = audioTrack?.let{
            it.write(mBuffer, 1, mBuffer.size - 1)
        }?:-1
        Log.i("Tag8", "ret ===$ret")
        when (ret) {
            AudioTrack.ERROR_INVALID_OPERATION, AudioTrack.ERROR_BAD_VALUE, AudioManager.ERROR_DEAD_OBJECT -> return
            else -> {}
        }
        Log.i("Tag8", "播放成功。。。。")
    }
}