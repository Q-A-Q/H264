package com.lucas.videomodule.opengl.fbo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.lucas.videomodule.R

class FboOpenglActivity : AppCompatActivity() {
    val view: FboFilterView by lazy { findViewById(R.id.opengl_camera_fbo) }
    val startview: TextView by lazy { findViewById(R.id.opengl_camera_fbo_start) }
    val stopview: TextView by lazy { findViewById(R.id.opengl_camera_fbo_stop) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_fbo_opengl)

        if (allPermissionsGranted()) {
            view.start()
        } else {
            ActivityCompat.requestPermissions(this, REQUIRED_PERMISSIONS, 10)
        }
        startview.setOnClickListener {
            Toast.makeText(this, "start", Toast.LENGTH_SHORT).show()
            view.recording()
        }

        stopview.setOnClickListener {
            Toast.makeText(this, "stop", Toast.LENGTH_SHORT).show()
            view.stop() }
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
                view.start()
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
}