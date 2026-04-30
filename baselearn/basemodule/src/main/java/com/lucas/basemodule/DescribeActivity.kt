package com.lucas.basemodule

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.lucas.basemodule.tool.FileHelp

class DescribeActivity : AppCompatActivity() {
    private val contentTv by lazy { findViewById<TextView>(R.id.describe_content_tv) }
    private val titleTv by lazy { findViewById<TextView>(R.id.describe_title_tv) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_describe)

        intent.getStringExtra(BaseConst.TITLE)?.let {
            titleTv.text = it
        }

        intent.getStringExtra(BaseConst.DESCRIBE_PATH)?.let {
            val describeContent = FileHelp.getDescribe(this, it)
            contentTv.text = describeContent
        }
    }
}