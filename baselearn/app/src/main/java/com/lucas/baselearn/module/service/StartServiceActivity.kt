package com.lucas.baselearn.module.service

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2023/12/26
 * @desc
 */
class StartServiceActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "StartServiceActivity"
    }

    private val tv by lazy{findViewById<TextView>(R.id.module_service_star_content_tv)}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_service_start)
        tv.text= FileHelp.getDescribe(this,"module/service/startService.txt")

        findViewById<TextView>(R.id.module_service_star_star_tv).setOnClickListener {
            Log.i(TAG,"start service")
            startService(Intent(this@StartServiceActivity, StartService::class.java))
        }
        findViewById<TextView>(R.id.module_service_star_stop_tv).setOnClickListener {
            Log.i(TAG,"stop service")
            stopService(Intent(this@StartServiceActivity, StartService::class.java))
        }
    }
}