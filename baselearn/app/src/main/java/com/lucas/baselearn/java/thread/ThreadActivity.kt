package com.lucas.baselearn.java.thread

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2024/1/12
 * @desc
 */

class ThreadActivity : AppCompatActivity() {

    private val tv by lazy {
        findViewById<TextView>(R.id.java_thread_content_tv)
    }

    companion object {
        private const val TAG = "ThreadActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_thread)
        tv.text= FileHelp.getDescribe(this,"java/thread/describe.txt")
    }
}