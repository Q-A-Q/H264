package com.lucas.videomodule.camera

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.TextureView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.lucas.videomodule.R


class CameraXActivity : AppCompatActivity() {

    private val textureView by lazy { findViewById<TextureView>(R.id.h264_camera_preview) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_camerax)

        if (allPermissionsGranted()) {
            openCamera()
        } else {
            ActivityCompat.requestPermissions(this@CameraXActivity, REQUIRED_PERMISSIONS, 10)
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
        VideoChanel(this, textureView,this.cacheDir.absolutePath)
    }




}