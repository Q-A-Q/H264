package com.lucas.baselearn.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.baselearn.view.camera.CameraActivity
import com.lucas.baselearn.view.fragment.FragmentActivity
import com.lucas.baselearn.view.recyclerview.RecyclerViewActivity
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import com.lucas.viewmodule.SelfViewActivity


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class ViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_view)

        //数据
        val titleList = listOf("自定义控件", "Recycler", "Fragment", "摄像头","摄像头X")
        val activityList = listOf(
            SelfViewActivity::class.java,
            RecyclerViewActivity::class.java,
            FragmentActivity::class.java,
            CameraActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.view_content_rv)

        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@ViewActivity, activityList[it])
        }
    }
}