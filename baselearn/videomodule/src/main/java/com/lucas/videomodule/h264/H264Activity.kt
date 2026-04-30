package com.lucas.videomodule.h264

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.lucas.basemodule.BaseConst
import com.lucas.basemodule.DescribeActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter
import com.lucas.videomodule.R
import com.lucas.videomodule.camera.CameraXActivity
import com.lucas.videomodule.h264.player.H264Player
import com.lucas.videomodule.h264.player.H264PlayerActivity
import com.lucas.videomodule.h264.recording.H264RecordingActivity
import com.lucas.videomodule.opengl.OpenglActivity
import java.io.File

/**
 * @author lucas
 * @data 2024/1/20
 * @desc
 */

class H264Activity : AppCompatActivity() {

    private val titleTv by lazy {
        findViewById<TextView>(R.id.video_title_tv)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_h264)

        titleTv.setOnClickListener {
            JumpHelp.jumpActivity(this@H264Activity, DescribeActivity::class.java,
                "${titleTv.text}", BaseConst.DESCRIBE_PATH_VIDEO_H264) }

        //数据
        val list = listOf("播放器", "录屏","摄像头","opengl")
        val activityList = listOf(
            H264PlayerActivity::class.java,
            H264RecordingActivity::class.java,
            CameraXActivity::class.java,
            OpenglActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.h264_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@H264Activity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@H264Activity, activityList[position])
            }
        })
    }


}