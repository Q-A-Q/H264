package com.lucas.videomodule.opengl.normal

import android.content.Context
import android.graphics.SurfaceTexture
import android.opengl.GLSurfaceView
import android.util.AttributeSet
import androidx.annotation.AttrRes
import androidx.camera.core.Preview
import androidx.lifecycle.LifecycleOwner
import com.lucas.videomodule.opengl.CameraHelper
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class CameraView1 @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes def: Int = -1
) : GLSurfaceView(context, attrs), Preview.OnPreviewOutputUpdateListener, GLSurfaceView.Renderer,
    SurfaceTexture.OnFrameAvailableListener {

    private var mCameraTexture: SurfaceTexture? = null
    var screenFilter: Screen1Filter? = null
    //   gpu 数据所在地方 cpu   gpu 意义
    private var textures = 0

    fun start() {
        setEGLContextClientVersion(2);
        setRenderer(this);
        renderMode = GLSurfaceView.RENDERMODE_WHEN_DIRTY;
        initCamera()
    }

    private fun initCamera() {
        val cameraHelper = CameraHelper(
            context as LifecycleOwner,
            this
        )
    }

    override fun onUpdated(output: Preview.PreviewOutput) {
        mCameraTexture= output.surfaceTexture
    }

    override fun onSurfaceCreated(p0: GL10?, p1: EGLConfig?) {
        mCameraTexture?.attachToGLContext(textures)
        mCameraTexture?.setOnFrameAvailableListener(this)
        screenFilter= Screen1Filter(this.context)

    }

    override fun onSurfaceChanged(p0: GL10?, p1: Int, p2: Int) {
    }



    override fun onFrameAvailable(p0: SurfaceTexture?) {
        requestRender()
    }

    override fun onDrawFrame(p0: GL10?) {
        mCameraTexture?.updateTexImage()
        val mtx = FloatArray(16)
        mCameraTexture?.getTransformMatrix(mtx)
        screenFilter?.onDraw(getWidth(), getHeight(),mtx,textures);

    }

}