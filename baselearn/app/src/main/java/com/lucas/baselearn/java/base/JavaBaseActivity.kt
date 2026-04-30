package com.lucas.baselearn.java.base

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView

class JavaBaseActivity : AppCompatActivity() {

    private val tv by lazy { findViewById<TextView>(R.id.java_base_content_tv) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_base)

        //date
        val titleList =
            listOf(
                "一、基本知识和数据类型",
                "二、方法和数组",
                "三、面对对象",
                "四、类的内部细节",
                "五、继承",
                "六、多态",
                "七、参数，包，修饰符，内部类",
                "八、object和string",
                "九、集合"
            )
        val pathList = listOf(
            "java/base/_1_basetype.txt",
            "java/base/_2_methodandarray.txt",
            "java/base/_3_faceobjece.txt",
            "java/base/_4_class.txt",
            "java/base/_5_extend.txt",
            "java/base/_6_implement.txt",
            "java/base/_7_param.txt",
            "java/base/_8_objectandstring.txt",
            "java/base/_9_collection.txt"
        )
        //operate
        val rv = findViewById<MyRecyclerView>(R.id.java_base_content_rv)
        rv.setOnItemClick(titleList) {
            tv.text = FileHelp.getDescribe(this, pathList[it])
        }
    }
}