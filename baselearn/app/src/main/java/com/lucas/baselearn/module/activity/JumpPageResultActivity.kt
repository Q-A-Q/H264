package com.lucas.baselearn.module.activity

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R


/**
 * @author lucas
 * @data 2023/12/26
 * @desc
 */
class JumpPageResultActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "JumpPageResultActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_page_jump_result)
        val typeText = intent.getStringExtra("type")
        val data=intent.data
        findViewById<TextView>(R.id.module_page_jump_result_show_tv)?.text = "type:$typeText \n data:$data"
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        setResult(9)
    }
}