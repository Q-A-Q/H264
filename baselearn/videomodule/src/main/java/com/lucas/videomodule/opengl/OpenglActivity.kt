package com.lucas.videomodule.opengl


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast

import androidx.recyclerview.widget.LinearLayoutManager
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter
import com.lucas.videomodule.R
import com.lucas.videomodule.opengl.filter.FilterOpenglActivity
import com.lucas.videomodule.opengl.fbo.FboOpenglActivity
import com.lucas.videomodule.opengl.normal.BaseOpenglActivity

class OpenglActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_opengl)
        //数据
        val list = listOf("基础版本", "滤镜版本", "fbo")
        val activityList = listOf(
            BaseOpenglActivity::class.java,
            FilterOpenglActivity::class.java,
            FboOpenglActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.opengl_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@OpenglActivity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@OpenglActivity, activityList[position])
            }
        })
    }

}