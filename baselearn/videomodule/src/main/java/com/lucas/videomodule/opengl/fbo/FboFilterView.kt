package com.lucas.videomodule.opengl.fbo

import android.content.Context
import android.graphics.SurfaceTexture
import android.opengl.EGL14
import android.opengl.EGLContext
import android.opengl.GLSurfaceView
import android.util.AttributeSet
import android.util.Log
import androidx.annotation.AttrRes
import androidx.camera.core.Preview
import androidx.lifecycle.LifecycleOwner
import com.lucas.videomodule.opengl.CameraHelper
import com.lucas.videomodule.opengl.fbo.filter.FboBeautyFilter
import com.lucas.videomodule.opengl.fbo.filter.FboCameraFilter
import com.lucas.videomodule.opengl.fbo.filter.FboSplitFilter
import com.lucas.videomodule.opengl.filter.filter.CameraScreenFilter
import java.io.IOException
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class FboFilterView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes def: Int = -1
) : GLSurfaceView(context, attrs), Preview.OnPreviewOutputUpdateListener, GLSurfaceView.Renderer,
    SurfaceTexture.OnFrameAvailableListener {

    private var mCameraTexture: SurfaceTexture? = null

    private var screenFilter: CameraScreenFilter? = null
    private var soulFilter: FboSoulFilter? = null
    private var splitFilter: FboSplitFilter? = null
    private var beautyFilter: FboBeautyFilter? = null
    var cameraFilter: FboCameraFilter? = null

    var mMediaRecorder: MediaRecorder? = null

    //   gpu 数据所在地方 cpu   gpu 意义
    private var textures = 0

    fun start() {
        setEGLContextClientVersion(2);
        setRenderer(this);
        renderMode = GLSurfaceView.RENDERMODE_WHEN_DIRTY;
        initCamera()
    }

    fun recording(){
        try {
            mMediaRecorder!!.start(1f)
        } catch (e: IOException) {
            Log.i("david", "startRecord: " + e.message)
            e.printStackTrace()
        }
    }

    fun stop(){
        mMediaRecorder?.stop()
    }

    private fun initCamera() {
        val cameraHelper = CameraHelper(
            context as LifecycleOwner,
            this
        )
    }

    override fun onUpdated(output: Preview.PreviewOutput) {
        mCameraTexture = output.surfaceTexture
    }

    override fun onSurfaceCreated(p0: GL10?, p1: EGLConfig?) {
        mCameraTexture?.attachToGLContext(textures)
        mCameraTexture?.setOnFrameAvailableListener(this)
        cameraFilter = FboCameraFilter(this.context)
        screenFilter = CameraScreenFilter(this.context)
        soulFilter = FboSoulFilter(this.context)
        splitFilter = FboSplitFilter(this.context)
        beautyFilter = FboBeautyFilter(this.context)

        val eglContext: EGLContext = EGL14.eglGetCurrentContext()
        val path=context.cacheDir.absolutePath
        mMediaRecorder = MediaRecorder(context, path, width, height, eglContext)

    }

    override fun onSurfaceChanged(p0: GL10?, p1: Int, p2: Int) {
        cameraFilter?.setSize(width, height)
        screenFilter?.setSize(width, height)
        soulFilter?.setSize(width, height)
        splitFilter?.setSize(width, height)
        beautyFilter?.setSize(width, height)
    }


    override fun onFrameAvailable(p0: SurfaceTexture?) {
        requestRender()
    }

    override fun onDrawFrame(p0: GL10?) {
        mCameraTexture?.updateTexImage()
        val mtx = FloatArray(16)
        mCameraTexture?.getTransformMatrix(mtx)
        cameraFilter?.setMatrix(mtx)
//        纹理ID  摄像头的数据
        //        纹理ID  摄像头的数据
        var id = cameraFilter?.onDraw(textures) ?: 0
        id = soulFilter?.onDraw(id) ?: 0
        id = splitFilter?.onDraw(id) ?: 0
        id = beautyFilter?.onDraw(id) ?: 0
        screenFilter?.onDraw(id)


        mCameraTexture?.timestamp?.let { mMediaRecorder?.encodeFrame(id, it) };

    }

}