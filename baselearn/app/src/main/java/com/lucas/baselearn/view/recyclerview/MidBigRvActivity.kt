package com.lucas.baselearn.view.recyclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.lucas.baselearn.R
import com.lucas.basemodule.view.recyclerview.MidManager
import com.lucas.basemodule.view.recyclerview.adapter.MidAdapter


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class MidBigRvActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_view_rv_mid)
        //1.数据
        val list = List(10) { "${it + 1}" }
        //实例化
        val rv = findViewById<RecyclerView>(R.id.recyclerview_mid_content_rv)
        val manager= MidManager()
        rv.layoutManager = manager
        rv.adapter = MidAdapter(list)
        manager.scrollToPosition(3)


    }
}