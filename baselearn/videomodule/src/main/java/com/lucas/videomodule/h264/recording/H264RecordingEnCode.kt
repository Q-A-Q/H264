package com.lucas.videomodule.h264.recording

import android.hardware.display.DisplayManager
import android.media.MediaCodec
import android.media.MediaCodec.CONFIGURE_FLAG_ENCODE
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.projection.MediaProjection
import android.view.Surface
import com.lucas.basemodule.tool.FileHelp
import java.io.IOException


/**
 * @author lucas
 * @data 2024/3/11
 * @desc h264编码
 */

class H264RecordingEnCode( //    数据源
    private val mMediaProjection: MediaProjection,
    private val path:String
) : Thread() {
    private val width = 640
    private val height = 1920

    //    编码器
    var mediaCodec: MediaCodec? = null

    // 输出 文件
    init {
        //        解码  ======》json----》 自身提供了 你想要的信息 jiema
        //        编码   -----》 输出json  基本  款考 sps pps 解码   json
//        编码   json
        val format = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_AVC, width, height)
        try {
            mediaCodec = MediaCodec.createEncoderByType("video/avc")
//            GOP   很长 -----》   30 I强制  直播  强制
//
            format.setInteger(MediaFormat.KEY_FRAME_RATE, 20)
            //            30帧    一个I帧
            format.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 30)
            //            码率     width heigth  帧  码率    zip   txt 100k  zip（h264）    50k    20k
            format.setInteger(MediaFormat.KEY_BIT_RATE, width * height)
            format.setInteger(
                MediaFormat.KEY_COLOR_FORMAT,
                MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface
            )
            //            后面   编码标志位
            mediaCodec!!.configure(format, null, null, CONFIGURE_FLAG_ENCODE)
            //            mediaCodec  david   ---》场地 越大   1  越小 2        1dp-----
            val surface: Surface = mediaCodec!!.createInputSurface()
            //            mMediaProjection---屏幕  ----》    虚拟的屏幕
            mMediaProjection.createVirtualDisplay(
                "jett-david", width, height, 2,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_PUBLIC,
                surface, null, null
            )
            //前面事情做完了
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    override fun run() {
        super.run()
        mediaCodec!!.start()
        val info = MediaCodec.BufferInfo()
        while (true) {
//直接拿到输出，不用管输入，输入已经被实现了
            val outIndex = mediaCodec!!.dequeueOutputBuffer(info, 10000)
            if (outIndex >= 0) {
//                编码的数据
                val byteBuffer = mediaCodec!!.getOutputBuffer(outIndex)
                val ba = ByteArray(byteBuffer!!.remaining())
                byteBuffer[ba] //将容器的byteBuffer  内部的数据 转移到 byte[]中
                FileHelp.writeBytes(path+"/recording/codec.h264",ba)
                FileHelp.writeContent(path+"/recording/codecH264.txt",ba)
                mediaCodec!!.releaseOutputBuffer(
                    outIndex, false
                )
            }
        }
    }
}