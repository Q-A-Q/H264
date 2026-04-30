package com.lucas.videomodule.h264.player

import android.content.Context
import android.media.MediaCodec
import android.media.MediaFormat
import android.util.Log
import android.view.Surface
import com.lucas.basemodule.tool.FileHelp.getAssetsStream
import com.lucas.basemodule.tool.FileHelp.getFileStream
import java.io.BufferedInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.lang.Thread.sleep


/**
 * @author lucas
 * @data 2024/1/21
 * @desc
 */

/**
 * 播放器
 * 1、需要的三个基本要素：视频地址，解码器，渲染的view
 * 2、解码器的初始化：
 *      format参数设置，renderView设置，解码器格式设置
 * 3、解码的核心
 *      a、数据解析：拿到路径，把文件解码的数据转成二进制
 *      b、获取帧数据：解析二进制数据的i帧位置：通过判断0x00，获取本帧起始index，长度
 *      c、硬解码的解码容器：
 *            获取空闲buffer：获取硬解码信息，拿到buffer中空闲位置，获取空闲buffer
 *            解码数据：buffer中传入数据，开始位置，长度
 *            获取解码状态：拿到解码状态，并渲染
 *      e、关键函数：mediaCodec对象
 *            *****数据的输入******
 *            dequeueInputBuffer：寻找空闲buffer
 *            getInputBuffer:获取buffer
 *            queueInputBuffer：把数据传输到dsp
 *            *****数据的输出，非同步******
 *            dequeueOutputBuffer：解码结果，返回索引数据
 *            releaseOutputBuffer：拿到索引得到数据，渲染
 */
class H264Player(val context: Context, private val path: String, private val surface: Surface) :
    Runnable {
    companion object {
        private const val TAG = "H264Player"
    }

    private var mediaCodec: MediaCodec? = null

    init {
        try {
            //创建解码器：设置解码类型
            mediaCodec = MediaCodec.createDecoderByType("video/avc")

            //创建解码器格式：视频解码，参数
            val mediaFormat = MediaFormat.createVideoFormat("video/avc", 2110, 1624)
            //设置解码器参数：帧率
            mediaFormat.setInteger(MediaFormat.KEY_FRAME_RATE, 60)
            //设置解码属性：参数，渲染view，是否加密
            mediaCodec?.configure(mediaFormat, surface, null, 0)

        } catch (e: Exception) {
            Log.e(TAG, "[init] e:${e.stackTraceToString()}")
        }
    }

    fun play() {
        Log.i(TAG, "[play]")
        mediaCodec?.start()
        Thread(this).start()
    }

    fun stop() {
        Log.i(TAG, "[stop]")
        mediaCodec?.stop()
        mediaCodec?.release()
    }

    override fun run() {
        try {
            decodeH264()
        } catch (e: Exception) {
            Log.i(TAG, "[run] e:${e.stackTraceToString()}")
        }
    }


    private fun decodeH264() {
        Log.i(TAG, "[decodeH264]")
        try {

            //解析数据
//            val fileBytes = getAssetsStream(context,path)
            val fileBytes = getFileStream(context,path)
            val fileBytesSize = fileBytes.size
            //拿到所有buffer
            val allBuffer = mediaCodec?.inputBuffers
            val mediaCodecInfo = MediaCodec.BufferInfo()

            //分隔符开始位置
            var separatorStartIndex = 0

            //分隔符结束位置
            var separatorEndIndex = 0

            while (true) {
                sleep(50)
                if (separatorStartIndex >= fileBytesSize) {
                    Log.i(TAG, "[decodeH264] break; separatorStartIndex >= fileBytesSize")
                    break
                }
                //找到结束的分隔符位置
                separatorEndIndex = findSeparatorIndexByFrame(fileBytes, separatorStartIndex + 2)

                val length = separatorEndIndex - separatorStartIndex

                if (length <= 0) {
                    separatorStartIndex = 0
                    separatorEndIndex = 0
                    Log.i(TAG, "[decodeH264] break; length <= 0 break")
                    break
                }

                //寻找可用的buffer
                val index = mediaCodec?.dequeueInputBuffer(10000) ?: -1
                if (index != -1) {
                    //获取可用buffer
                    val ableBuffer = allBuffer?.get(index)
                    ableBuffer?.clear()
                    Log.i(
                        TAG,
                        "[decodeH264] separatorStartIndex:$separatorStartIndex,length:$length"
                    )
                    //把数据塞进系统数组
                    ableBuffer?.put(fileBytes, separatorStartIndex, length)
                    //通知mediaCodec取数据
                    mediaCodec?.queueInputBuffer(index, 0, length, 0, 0)
                    separatorStartIndex = separatorEndIndex
                } else {
                    continue
                }

                val outIndex = mediaCodec?.dequeueOutputBuffer(mediaCodecInfo, 1000) ?: 0
                if (outIndex >= 0) {
                    mediaCodec?.releaseOutputBuffer(outIndex, true)
                } else {
                    Log.i(TAG, "[decodeH264] 解码失败")
                }
            }
        } catch (e: Exception) {
            Log.i(TAG, "[decodeH264] e:${e.stackTraceToString()}")
        }
    }

    private fun findSeparatorIndexByFrame(fileBytes: ByteArray, separatorStartIndex: Int): Int {
        for (i in separatorStartIndex..fileBytes.size - 4) {
            if (fileBytes[i] == 0x00.toByte() && fileBytes[i + 1] == 0x00.toByte() && fileBytes[i + 2] == 0x00.toByte() && fileBytes[i + 3] == 0x01.toByte()
                || fileBytes[i] == 0x00.toByte() && fileBytes[i + 1] == 0x00.toByte() && fileBytes[i + 2] == 0x01.toByte()
            ) {
                return i
            }
        }
        return -1
    }


    private fun getBytes(path: String): ByteArray {
        val bis = BufferedInputStream(FileInputStream(File(path)))
        val byteArray = ByteArray(1024)
        var len = 0

        val abos = ByteArrayOutputStream()

        while (bis.read(byteArray)?.apply {
                len = this
            } != -1) {
            abos.write(byteArray, 0, len)
        }
        return abos.toByteArray()

    }
}