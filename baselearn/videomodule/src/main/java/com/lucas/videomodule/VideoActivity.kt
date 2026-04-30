package com.lucas.videomodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter
import com.lucas.videomodule.audio.AudioActivity
import com.lucas.videomodule.h264.H264Activity
import com.lucas.videomodule.opengl.OpenglActivity

class VideoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_video)

        //数据
        val list = listOf("视频","音频","opengl")
        val activityList = listOf(
            H264Activity::class.java,
            AudioActivity::class.java,
            OpenglActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.video_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@VideoActivity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@VideoActivity, activityList[position])
            }
        })


    }
}