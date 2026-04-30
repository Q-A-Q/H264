package com.lucas.baselearn.module.activity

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
class LifeActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "LifeActivity"
    }

    private val tv by lazy {
        findViewById<TextView>(R.id.module_page_life_content_tv)
    }

    private val text = StringBuilder()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_page_life)
        text.clear()
        text.append(FileHelp.getDescribe(this, "module/activity/life.txt"))
        tv.text = text
        Log.i(TAG, "创建的阶段-创建view，获取之前bundle的信息")
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "对用户可见阶段-onCreate的方法都可以在这里执行，部分初始化")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "开始交互阶段-申请资源，动画交互都可以在这里")
    }

    override fun onPause() {
        super.onPause()
        text.append("onPause:不能交互-回收资源，停止动画 \n")
        Log.i(TAG, "不能交互-回收资源，停止动画")
        tv.text = text
    }

    override fun onStop() {
        super.onStop()
        text.append("onStop:完全不可见-①新的activity被执行 ②一个已经存在的activity被切换到前端 ③activity被销毁 ")
        Log.i(
            TAG,
            "完全不可见-①新的activity被执行 ②一个已经存在的activity被切换到前端 ③activity被销毁"
        )
        tv.text = text
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "销毁阶段 ")
    }

}