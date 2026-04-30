package com.lucas.baselearn.module

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.baselearn.module.service.BindServiceActivity
import com.lucas.baselearn.module.service.RemoteServiceActivity
import com.lucas.baselearn.module.service.StartServiceActivity
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class ServiceActivity : AppCompatActivity() {

    private val tv by lazy { findViewById<TextView>(R.id.module_service_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_service)
        tv.text = FileHelp.getDescribe(this,"module/service/life.txt")

        val titleList = listOf("start服务", "bind服务", "远程服务")
        val clsList = listOf(
            StartServiceActivity::class.java,
            BindServiceActivity::class.java,
            RemoteServiceActivity::class.java
        )
        val rv = findViewById<MyRecyclerView>(R.id.module_service_content_rv)

        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@ServiceActivity, clsList[it])
        }
    }
}