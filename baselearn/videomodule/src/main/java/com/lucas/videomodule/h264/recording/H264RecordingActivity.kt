package com.lucas.videomodule.h264.recording

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.lucas.videomodule.R


class H264RecordingActivity : AppCompatActivity() {

    //    录屏工具类
    private var mMediaProjectionManager: MediaProjectionManager? = null
    var mediaProjection: MediaProjection? = null
    fun checkPermission(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf<String>(
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.CAMERA
                ), 1
            )
        }
        return false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_h264_recording)
        checkPermission()
    }

    fun start(view: View?) {
        mMediaProjectionManager =
            getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        //        请求用户同意录屏
        val captureIntent = mMediaProjectionManager?.createScreenCaptureIntent()
        startActivityForResult(captureIntent, 1)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK || requestCode != 1) return
        //      用户  代码---》 这一步
//        下面开始   进行录屏 ---》H264
        mediaProjection = mMediaProjectionManager?.getMediaProjection(resultCode, data!!)
        //        mediaProjection

        mediaProjection?.let {
            H264RecordingEnCode(it,cacheDir.absolutePath).start()
        }
    }
}