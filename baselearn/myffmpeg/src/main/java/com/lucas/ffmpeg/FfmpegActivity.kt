package com.lucas.ffmpeg

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter

class FfmpegActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_ffmpeg)
        //数据
        val list = listOf("视频播放器","视频音频播放器","视频音频es播放器","视频opengl音频es播放器")
        val activityList = listOf(
            VideoPlayerActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.fg_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@FfmpegActivity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@FfmpegActivity, activityList[position])
            }
        })
    }
}