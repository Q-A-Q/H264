package com.lucas.baselearn.view.camera

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

import android.widget.Toast

import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.lucas.baselearn.R

class CameraActivity : AppCompatActivity() {
//    val surface by lazy { findViewById<PreviewView>(R.id.view_camera_preview) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_camera)
        if (allPermissionsGranted()) {
            openCamera()
        } else {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, 10)
        }
    }

    private fun allPermissionsGranted() = REQUIRED_PERMISSIONS.all {
        ContextCompat.checkSelfPermission(baseContext, it) == PackageManager.PERMISSION_GRANTED
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 10) {
            if (allPermissionsGranted()) {
                openCamera()
            } else {
                Toast.makeText(this, "权限被拒绝了", Toast.LENGTH_SHORT).show()
            }
        }
    }

    companion object {
        private const val ZOOM_SENSITIVITY = 0.1f
        private const val TAG = "CameraActivity"
        private const val REQUEST_CODE_PERMISSION = 10
        private val REQUIRED_PERMISSIONS = mutableListOf(
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO
        ).apply {
            if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
                add(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            }
        }.toTypedArray()
    }

    private fun openCamera() {
        Toast.makeText(this, "打开摄像头", Toast.LENGTH_SHORT).show()
//        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

//        cameraProviderFuture.addListener({
//            val cameraProvider = cameraProviderFuture.get()
//            val perview=Preview.Builder().build().also{
//                it.setSurfaceProvider(surface.surfaceProvider)
//            }
//
//            try {
//                cameraProvider.unbindAll()
//                val camera=cameraProvider.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA,perview)
//
//                val cameraInfo = camera.cameraInfo
//                val cameraControl = camera.cameraControl
//                val meteringPointFactory = SurfaceOrientedMeteringPointFactory(
//                    surface.width.toFloat(),
//                    surface.height.toFloat())
//                val gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
//                    override fun onScroll(
//                        e1: MotionEvent,
//                        e2: MotionEvent,
//                        distanceX: Float,
//                        distanceY: Float
//                    ): Boolean {
//                        val currentZoomRatio = cameraInfo.zoomState.value?.zoomRatio ?: 1f
//                        val delta = (e1?.y ?: 0f) - (e2?.y ?: 0f)
//                        val scale = delta / surface.height.toFloat()
//                        val zoomRatio = currentZoomRatio + scale * ZOOM_SENSITIVITY
//                        cameraControl.setZoomRatio(zoomRatio.coerceIn(0f, cameraInfo.zoomState.value?.maxZoomRatio ?: 1f))
//                        return true
//                    }
//                    override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
//                        e?.let {
//                            val meteringPoint = meteringPointFactory.createPoint(it.x, it.y)
//                            val action = FocusMeteringAction.Builder(meteringPoint).build()
//                            cameraControl.startFocusAndMetering(action)
//                            //cameraControl.setLinearZoom(0.5f)
//                        }
//                        return true
//                    }
//                })
//
//                surface.setOnTouchListener { _, event ->
//                    gestureDetector.onTouchEvent(event)
//                    true
//                }
//
//            }catch (e:Exception){
//
//            }
//
//        }, ContextCompat.getMainExecutor(this))
    }
}