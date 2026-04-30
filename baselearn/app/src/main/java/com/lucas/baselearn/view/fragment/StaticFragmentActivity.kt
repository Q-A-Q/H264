package com.lucas.baselearn.view.fragment

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2024/1/8
 * @desc
 */
class StaticFragmentActivity :AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_fragment_static)
        findViewById<TextView>(R.id.view_fragment_static_content_tv).text= FileHelp.getDescribe(this,"view/fragment/static.txt")
    }
}