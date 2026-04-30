package com.lucas.videomodule.h264.player

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.BaseConst
import com.lucas.basemodule.BaseConst.SOURCE_PATH_VIDEO_H264_PLAYER
import com.lucas.basemodule.DescribeActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.videomodule.R

/**
 * @author lucas
 * @data 2024/1/20
 * @desc
 */

class H264PlayerActivity : AppCompatActivity() {

    private val decodeBt by lazy {
        findViewById<Button>(R.id.video_h264_decode_bt)
    }

    private val stopDecodeBt by lazy {
        findViewById<Button>(R.id.video_h264_stop_decode_bt)
    }

    private val titleTv by lazy {
        findViewById<TextView>(R.id.video_h264_title_tv)
    }

    private val renderSv by lazy {
        findViewById<SurfaceView>(R.id.video_h264_render_sv)
    }

    private var player: H264Player? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_h264_player)
        titleTv.setOnClickListener {
            JumpHelp.jumpActivity(
                this@H264PlayerActivity,
                DescribeActivity::class.java,
                "${titleTv.text}",
                BaseConst.DESCRIBE_PATH_VIDEO_H264_PLAYER
            )
        }

        decodeBt.setOnClickListener {
            player?.play()
        }

        stopDecodeBt.setOnClickListener {
            player?.stop()
        }

        checkPermission()
        initView()

    }

    private fun initView() {
        renderSv.holder.addCallback(object : SurfaceHolder.Callback {
            override fun surfaceCreated(p0: SurfaceHolder) {
                val surface = p0.surface
                player = H264Player(
                    this@H264PlayerActivity,
                    //摄像头视频录制的地址
//                    "$cacheDir/codec.h264",
                    //fbo视频录制的地址
                    "$cacheDir/fbo.h264",
                    //固定录制的视频地址
//                    SOURCE_PATH_VIDEO_H264_PLAYER,
                    surface
                )
            }

            override fun surfaceChanged(p0: SurfaceHolder, p1: Int, p2: Int, p3: Int) {
            }

            override fun surfaceDestroyed(p0: SurfaceHolder) {
                player = null
            }

        })

    }

    private fun checkPermission(): Boolean {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
            && checkSelfPermission(
                Manifest.permission.MANAGE_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
            && checkSelfPermission(
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf(
                    Manifest.permission.MANAGE_EXTERNAL_STORAGE,
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ), 1
            )
            return false
        } else {
            return true
        }
    }


}