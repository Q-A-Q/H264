package com.lucas.baselearn.kotlin

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.view.recyclerview.MyRecyclerView

class KotlinActivity : AppCompatActivity() {

    private val tv by lazy { findViewById<TextView>(R.id.kotlin_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_kotlin)

        //date
        val titleList =
            listOf(
                "一、内置类型",
                "二、类型 初步",
                "三、表达式",
                "四、函数进阶",
                "五、类型进阶"
            )
        val pathList = listOf(
            "kotlin/_1_basetype.txt",
            "kotlin/_2_classandmethod.txt",
            "kotlin/_3_formula.txt.txt",
            "kotlin/_4_method.txt",
            "kotlin/_5_type.txt"
        )
        //operate
        val rv = findViewById<MyRecyclerView>(R.id.kotlin_content_rv)
        rv.setOnItemClick(titleList) {
            tv.text = FileHelp.getDescribe(this, pathList[it])
        }
    }

    /**
     * for  foreach循序的退出测试
     * for退出循序
     *      break
     * for退出当前表达式
     *      continue
     * foreach退出循环
     *      外层加run loop@{}
     * 满足条件return@loop
     *      foreach退出当前表达式
     * foreach后面加 loop@
     *      满足条件return@loop
     */
    fun loopTest(){
        val forList = intArrayOf(1, 2, 3, 4, 5)

        for (i in forList) {
            if (i == 4) {
                break
            }
            Log.i("KotlinTest", "for-break-{$i}")
        }

        for (i in forList) {
            if (i == 4) {
                continue
            }
            Log.i("KotlinTest", "for-continue-{$i}")
        }

        val foreachList= intArrayOf(1,2,3,4,5)
        run loop@{
            foreachList.forEach {
                if(it==2){
                    return@loop
                }
                Log.i("KotlinTest","foreach-run-{$it}")
            }
        }

        foreachList.forEach loop2@{
            if(it==3){
                return@loop2
            }
            Log.i("KotlinTest","foreach-loop2-{$it}")
        }
    }
}

class ApiWrapper(private val api: IApi) : IApi by api {
    override fun a() {
        api.a()
    }
}