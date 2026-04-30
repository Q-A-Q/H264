package com.lucas.baselearn.module.activity

import android.content.Intent
import android.net.Uri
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
class JumpPageActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "JumpPageActivity"
    }

    private val tv by lazy { findViewById<TextView>(R.id.module_page_jump_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_page_jump)
        tv.text= FileHelp.getDescribe(this, "module/activity/jump.txt")

        findViewById<TextView>(R.id.module_page_jump_hidden_tv).setOnClickListener {
            Log.i(TAG, "隐式跳转")
            val intent = Intent().apply {
                action = "learn hidden jump"
                data = Uri.parse("hidden://Hello")
                addCategory("android.intent.category.DEFAULT")
                putExtra("type", "隐式跳转")
            }
            startActivity(intent)

        }
        findViewById<TextView>(R.id.module_page_jump_show_tv).setOnClickListener {
            Log.i(TAG, "显示跳转")
            val intent = Intent(this@JumpPageActivity, JumpPageResultActivity::class.java)
            intent.putExtra("type", "显示跳转")
            startActivity(intent)
        }
    }
}