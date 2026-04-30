package com.lucas.baselearn.module

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.baselearn.module.activity.JumpPageActivity
import com.lucas.baselearn.module.activity.LifeActivity
import com.lucas.basemodule.view.recyclerview.MyRecyclerView


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class PageActivity :AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_page)
        val rv = findViewById<MyRecyclerView>(R.id.module_page_content_rv)
        val titleList = listOf("生命周期", "页面跳转", "页面传值")
        val clsList = listOf(
            LifeActivity::class.java,
            JumpPageActivity::class.java,
            BroadCastReceiverActivity::class.java
        )
        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@PageActivity, clsList[it])
        }
    }
}