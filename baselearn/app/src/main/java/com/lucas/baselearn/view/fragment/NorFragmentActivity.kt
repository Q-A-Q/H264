package com.lucas.baselearn.view.fragment

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2024/1/8
 * @desc
 */

class NorFragmentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_fragment_nor)
        findViewById<TextView>(R.id.view_fragment_nor_content_tv).text =
            FileHelp.getDescribe(this, "view/fragment/nor.txt")
        initFragment()
    }

    private fun initFragment() {
        supportFragmentManager.beginTransaction().apply {
            addToBackStack(null)
        }.replace(R.id.fragment_nor_container_fl, NorFragment()).commit()

        findViewById<Button>(R.id.fragment_btn_one).setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_nor_container_fl, StaticFragmentOne()).commit()
        }
        findViewById<Button>(R.id.fragment_btn_two).setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_nor_container_fl, StaticFragmentTwo()).commit()
        }
    }
}

