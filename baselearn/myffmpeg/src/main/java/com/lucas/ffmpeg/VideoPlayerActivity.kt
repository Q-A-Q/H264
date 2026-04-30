package com.lucas.ffmpeg

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.widget.Button

class VideoPlayerActivity : AppCompatActivity() {

    private val surfaceView by lazy { findViewById<SurfaceView>(R.id.fg_video_surface) }
    private var surface: Surface? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_video_player)
        surfaceView.holder.addCallback(object : SurfaceHolder.Callback {
            override fun surfaceCreated(p0: SurfaceHolder) {
                surface = p0.surface

            }

            override fun surfaceChanged(p0: SurfaceHolder, p1: Int, p2: Int, p3: Int) {
            }

            override fun surfaceDestroyed(p0: SurfaceHolder) {
            }

        })

        findViewById<Button>(R.id.fg_video_play).setOnClickListener {


            val player=VideoPlayer(surfaceView)
            val url = "http://zhibo.hkstv.tv/livestream/mutfysrq/playlist.m3u8";
            player.play(url,surface)
        }
    }

}