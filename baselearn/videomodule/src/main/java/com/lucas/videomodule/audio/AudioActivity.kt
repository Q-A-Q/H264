package com.lucas.videomodule.audio

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.lucas.basemodule.BaseConst
import com.lucas.basemodule.DescribeActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter
import com.lucas.videomodule.R
import com.lucas.videomodule.audio.clip.AudioPcmClipActivity
import com.lucas.videomodule.audio.mix.AudioMixActivity

class AudioActivity : AppCompatActivity() {
    private val titleTv by lazy {
        findViewById<TextView>(R.id.audio_title_tv)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_audio)

        titleTv.setOnClickListener {
            JumpHelp.jumpActivity(this@AudioActivity, DescribeActivity::class.java,
                "${titleTv.text}", BaseConst.DESCRIBE_PATH_AUDIO) }

        //数据
        val list = listOf("音频剪辑","音频混合")
        val activityList = listOf(
            AudioPcmClipActivity::class.java,
            AudioMixActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.audio_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@AudioActivity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@AudioActivity, activityList[position])
            }
        })
    }
}