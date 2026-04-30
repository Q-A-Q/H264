package com.lucas.baselearn.java.annotation

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp

/**
 * ***注解***
 * 元注解：
 *      @retention:标记"注解"的保存方式-运行时，编译时，源码时
 *              source：只存在源码中，.class文件中不包含
 *              class：存在.class文件中，运行时遗弃
 *              runtime：存在运行期间，jvm可读入
 *
 *      @documented-标记注解是否包含在用户文档中
 *
 *      @target：标记"注解"的类型
 *              TYPE 意味着，它能标注"类、接口（包括注释类型）或枚举声明"。
 *              FIELD 意味着，它能标注"字段声明"。
 *              METHOD 意味着，它能标注"方法"。
 *              PARAMETER 意味着，它能标注"参数"。
 *              CONSTRUCTOR 意味着，它能标注"构造方法"。
 *              LOCAL_VARIABLE 意味着，它能标注"局部变量"。
 *
 *      @inherited：标记注解是继承什么类
 * 内置注解：
 *      @override :检查该方法是否是重写方法。如果发现其父类，或者是引用的接口中并没有该方法时，会报编译错误
 *      @deprecated:标记过时方法。如果使用该方法，会报编译警告
 *      @suppressWarnings:指示编译器去忽略注解中声明的警告
 * 自定义注解：
 * ①使用@interface标记这个类 ，kotlin 是使用 annotation class
 * ②标记注解对象@target，注解作用域@retention，类的构造方法里面注解返回值
 */

/**
 * @author lucas
 * @data 2024/1/10
 * @desc
 */

class AnnotationActivity : AppCompatActivity() {
    private val tv by lazy { findViewById<TextView>(R.id.java_annotation_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_annotation)
        tv.text = FileHelp.getDescribe(this, "java/annotation/describe.txt")
    }
}

@Retention(AnnotationRetention.RUNTIME)
@Target(
    AnnotationTarget.FIELD,
    AnnotationTarget.FUNCTION,
    AnnotationTarget.FILE,
    AnnotationTarget.TYPE,
    AnnotationTarget.CLASS,
    AnnotationTarget.PROPERTY
)
annotation class MAnnotation(val name: String) {
}