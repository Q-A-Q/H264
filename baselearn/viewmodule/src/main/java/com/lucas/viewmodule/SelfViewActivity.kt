package com.lucas.viewmodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.viewmodule.anima.ViewAnimaViewActivity
import com.lucas.viewmodule.base.BaseViewActivity

class SelfViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_activity_self_view)

        //数据
        val titleList = listOf("绘图基础","视图动画")
        val activityList= listOf(BaseViewActivity::class.java, ViewAnimaViewActivity::class.java)
        val rv = findViewById<MyRecyclerView>(R.id.self_view_content_rv)

        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@SelfViewActivity, activityList[it])
        }
    }
}