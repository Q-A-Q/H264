package com.lucas.videomodule.camera

import android.graphics.SurfaceTexture
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.os.Handler
import android.os.HandlerThread
import android.util.Log
import android.util.Size
import android.view.TextureView
import android.view.ViewGroup
import androidx.camera.core.CameraX
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageAnalysisConfig
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.PreviewConfig
import androidx.lifecycle.LifecycleOwner
import com.lucas.basemodule.tool.FileHelp
import java.io.IOException
import java.util.concurrent.locks.ReentrantLock

//camerax简单
class VideoChanel(lifecycleOwner: LifecycleOwner?, private val textureView: TextureView,private val path:String) :
    Preview.OnPreviewOutputUpdateListener, ImageAnalysis.Analyzer {
    private val currentFacing: CameraX.LensFacing = CameraX.LensFacing.BACK

    //CameraX  适配摄像头宽高    摄像头
    var width = 720
    var height = 1048
    private val handlerThread: HandlerThread= HandlerThread("Analyze-thread")
    private var y: ByteArray?=null
    private var u: ByteArray?=null
    private var v: ByteArray?=null
    private var mediaCodec: MediaCodec? = null
    private var nv21: ByteArray?=null
    var nv21_rotated: ByteArray?=null
    var nv12: ByteArray?=null



    private val lock = ReentrantLock()

    //    CameraX  数据   拍照   视频分析 预览  数据cpu--->gpu    摄像头  gpu 能 1 不能  2 能
    //    lifecycleOwner activity
    init {
        handlerThread.start()
        val imageAnalysisConfig: ImageAnalysisConfig =
            ImageAnalysisConfig.Builder().setCallbackHandler(Handler(handlerThread.looper))
                .setLensFacing(currentFacing)
                .setImageReaderMode(ImageAnalysis.ImageReaderMode.ACQUIRE_LATEST_IMAGE)
                .setTargetResolution(Size(width, height))
                .build()
        val imageAnalysis = ImageAnalysis(imageAnalysisConfig)
        imageAnalysis.setAnalyzer(this)
        val previewConfig: PreviewConfig = PreviewConfig.Builder().setTargetResolution(Size(width, height))
            .setLensFacing(currentFacing) //前置或者后置摄像头
            .build()
        val preview = Preview(previewConfig)
        preview.setOnPreviewOutputUpdateListener(this)
        CameraX.bindToLifecycle(lifecycleOwner, preview, imageAnalysis)
    }

    //    推流   必然需要你编码的数据 是不是正常
    //    软解  直播
    //     直播里面
    //    medicodec   ---》 输出h264
    private fun initCodec(size: Size) {
        try {
            mediaCodec = MediaCodec.createEncoderByType("video/avc")
            val format = MediaFormat.createVideoFormat(
                "video/avc",
                size.height, size.width
            )
            //设置帧率
            format.setInteger(
                MediaFormat.KEY_COLOR_FORMAT,
                MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible
            )
            format.setInteger(MediaFormat.KEY_FRAME_RATE, 30)
            format.setInteger(MediaFormat.KEY_BIT_RATE, 8000000)
            format.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1) //2s一个I帧
            mediaCodec!!.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
            mediaCodec!!.start()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    //子线程
    override fun analyze(image: ImageProxy, rotationDegrees: Int) {
        Log.i("david", "analyze: ")
        //        数据了
        lock.lock()
        //        planes[0]  y
//        planes[1]  u
//        planes[2]  v
        val planes = image.planes
        //width  heigth
        if (y == null) {
            y = ByteArray(planes[0].buffer.limit() - planes[0].buffer.position())
            u = ByteArray(planes[1].buffer.limit() - planes[1].buffer.position())
            v = ByteArray(planes[2].buffer.limit() - planes[2].buffer.position())
        }
        if (image.planes[0].buffer.remaining() == y!!.size) {
            planes[0].buffer[y]
            planes[1].buffer[u]
            planes[2].buffer[v]
            val size = Size(image.width, image.height)
            val width = size.height
            val heigth = image.width
            if (nv21 == null) {
                nv21 = ByteArray(heigth * width * 3 / 2)
                nv21_rotated = ByteArray(heigth * width * 3 / 2)
            }
            if (mediaCodec == null) {
                initCodec(size)
            }
            ImageUtil.yuvToNv21(y, u, v, nv21, heigth, width)
            ImageUtil.nv21_rotate_to_90(nv21, nv21_rotated, heigth, width)
            val temp: ByteArray = ImageUtil.nv21toNV12(nv21_rotated, nv12)
            val info = MediaCodec.BufferInfo()
            val inIndex = mediaCodec!!.dequeueInputBuffer(100000)
            if (inIndex >= 0) {
                val byteBuffer = mediaCodec!!.getInputBuffer(inIndex)
                byteBuffer!!.clear()
                byteBuffer.put(temp, 0, temp.size)
                mediaCodec!!.queueInputBuffer(
                    inIndex, 0, temp.size,
                    0, 0
                )
            }
            val outIndex = mediaCodec!!.dequeueOutputBuffer(info, 100000)
            if (outIndex >= 0) {
                val byteBuffer = mediaCodec!!.getOutputBuffer(outIndex)
                val ba = ByteArray(byteBuffer!!.remaining())
                byteBuffer[ba]
                FileUtils.writeBytes(path+"/codec.h264",ba)
                FileHelp.writeContent(path+"/codecH264.txt",ba)
                Log.e("rtmp", "ba = " + ba.size + "")
                mediaCodec!!.releaseOutputBuffer(outIndex, false)
            }
        }
        //视频不花
        lock.unlock()
    }

    //    预览  TextureView
    override fun onUpdated(output: Preview.PreviewOutput){
        val surfaceTexture: SurfaceTexture = output.getSurfaceTexture()
        if (textureView.surfaceTexture !== surfaceTexture) {
            if (textureView.isAvailable) {
                // 当切换摄像头时，会报错
                val parent = textureView.parent as ViewGroup
                parent.removeView(textureView)
                parent.addView(textureView, 0)
                parent.requestLayout()
                textureView.setSurfaceTexture(surfaceTexture)
            }
        }
    }


}