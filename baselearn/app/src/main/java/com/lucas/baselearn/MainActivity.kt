package com.lucas.baselearn

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.lucas.baselearn.java.JavaActivity
import com.lucas.baselearn.module.FourModuleActivity
import com.lucas.baselearn.kotlin.KotlinActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.view.ViewActivity
import com.lucas.basemodule.view.recyclerview.MidManager
import com.lucas.basemodule.view.recyclerview.adapter.MidAdapter
import com.lucas.ffmpeg.FfmpegActivity
import com.lucas.videomodule.VideoActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //1.数据
        val titleList = listOf("四大组件", "基本控件","java", "kotlin","音视频","ffmpeg")
        val clsList = listOf(
            FourModuleActivity::class.java,
            ViewActivity::class.java,
            JavaActivity::class.java,
            KotlinActivity::class.java,
            VideoActivity::class.java,
            FfmpegActivity::class.java
        )
        //实例化
        val rv = findViewById<RecyclerView>(R.id.main_content_rv)
        val manager = MidManager()
        rv.layoutManager = manager
        rv.adapter = MidAdapter(titleList).apply {
            setItemOnClickListing(object : MidAdapter.RvItemOnClickListener {
                override fun onItemClick(position: Int, text: String) {
                    if (position < 0 || position > clsList.size - 1) {
                        Toast.makeText(this@MainActivity, "检查一下，数据越界了", Toast.LENGTH_SHORT)
                            .show()
                        return
                    }
                    Toast.makeText(this@MainActivity, text, Toast.LENGTH_SHORT).show()
                    JumpHelp.jumpActivity(this@MainActivity, clsList[position])
                }
            })
        }
    }
}