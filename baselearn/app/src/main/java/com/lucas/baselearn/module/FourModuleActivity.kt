package com.lucas.baselearn.module

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.basemodule.view.recyclerview.MyRecyclerView

class FourModuleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module)
        val rv = findViewById<MyRecyclerView>(R.id.module_content_rv)
        val titleList = listOf("Activity", "Service", "BroadCastReceiver")
        val clsList = listOf(
            PageActivity::class.java,
            ServiceActivity::class.java,
            BroadCastReceiverActivity::class.java
        )

        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@FourModuleActivity, clsList[it])
        }
    }
}