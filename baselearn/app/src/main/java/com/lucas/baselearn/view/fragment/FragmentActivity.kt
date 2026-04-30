package com.lucas.baselearn.view.fragment

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class FragmentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_fragment)
        findViewById<TextView>(R.id.fragment_content_tv).text= FileHelp.getDescribe(this,"view/fragment/describe.txt")

        val titleList = listOf("静态fragment", "动态fragment")
        val clsList = listOf(StaticFragmentActivity::class.java,NorFragmentActivity::class.java)
        val rv = findViewById<MyRecyclerView>(R.id.fragment_container_rv)
        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@FragmentActivity, clsList[it])
        }
    }
}