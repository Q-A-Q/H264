package com.lucas.baselearn.view.recyclerview

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.view.recyclerview.adapter.BaseAdapter

/**
 * 基本使用3步骤：1.适配器 2.实例化+manager 3.布局 4.item点击
 * 步骤一：[RvAapter]
 * 步骤二：
 *      1.创建数据
 *      2、实例化rv对象，实例化适配器对象，设置数据，设置manager
 *
 */


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class RecyclerViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_view_recyclerview)
        findViewById<TextView>(R.id.recyclerview_content_tv).text= FileHelp.getDescribe(this,"view/recyclerview/describe.txt")

        //数据
        val list = listOf("基本的RecyclerView", "头脚RecyclerView", "中间变大")
        val activityList = listOf(
            RecyclerViewActivity::class.java,
            FootRVActivity::class.java,
            MidBigRvActivity::class.java
        )
        val rv = findViewById<RecyclerView>(R.id.recyclerview_content_rv)
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        BaseAdapter(list).apply {
            rv.adapter = this
        }.setItemOnClickListing(object : BaseAdapter.RvItemOnClickListener {
            override fun onItemClick(position: Int, text: String) {
                Toast.makeText(this@RecyclerViewActivity, text, Toast.LENGTH_SHORT).show()
                JumpHelp.jumpActivity(this@RecyclerViewActivity, activityList[position])
            }
        })


    }
}