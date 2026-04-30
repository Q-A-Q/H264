package com.lucas.baselearn.java

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.baselearn.R
import com.lucas.baselearn.java.annotation.AnnotationActivity
import com.lucas.baselearn.java.base.JavaBaseActivity
import com.lucas.baselearn.java.file.FilesOperateActivity
import com.lucas.baselearn.java.memory.JavaMemoryActivity
import com.lucas.baselearn.java.reflect.ReflectActivity
import com.lucas.baselearn.java.stream.StreamActivity
import com.lucas.baselearn.java.thread.ThreadActivity
import com.lucas.basemodule.view.recyclerview.MyRecyclerView

class JavaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java)
        //date
        val titleList =
            listOf("java基础", "内外存储基础知识", "文件操作", "注解", "反射", "线程", "流操作")
        val clsList = listOf(
            JavaBaseActivity::class.java,
            JavaMemoryActivity::class.java,
            FilesOperateActivity::class.java,
            AnnotationActivity::class.java,
            ReflectActivity::class.java,
            ThreadActivity::class.java,
            StreamActivity::class.java
        )
        //operate
        val rv = findViewById<MyRecyclerView>(R.id.java_content_rv)
        rv.setOnItemClick(titleList) {
            JumpHelp.jumpActivity(this@JavaActivity, clsList[it])
        }
    }
}