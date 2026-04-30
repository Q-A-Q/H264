package com.lucas.baselearn.java.stream

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import java.lang.StringBuilder
import java.sql.Time

/**
 * 一、基础知识
1、数据的存储形式（2种）：
 * ”二进制“文件形式存储（图片、视频、音频、exe）
 * ”字符“的形式储存（文本）
2、读写方式
 * 二进制文件 -> 字节流
 * 文本 -> 字符流
3、读写步骤
 *            (1).首先建立通道。
 *            (2).然后建立数据存储空间。
 *            (3).然后开始读写数据。
 *            (4).关闭流。

4、输入流，输出流
 * 输入流：读取到内存。数据源包括外界(键盘、文件、网络…)，即是将数据源读入到程序的通信通道。
 * 输出流：内存写到设备。将程序中的数据输出到外界（显示器、打印机、文件、网络…）的通信通道。

5、分类
 * 字节流：InputStream，OutputStream
 * 字符流：Reader,Writer
 * 注释
 * 字节流：处理字节byte，以字节为输入输出的基本单位I/O类
 * 字节流包装类：包装字节流对象
 * 字符流：处理字符，以字符为输入输出的基本单位I/Ol类
 * 字符流包装类：包装字符流对象
 * 节点流：节点流的的构造参数是物理IO节点，比如public FileInputStream(File file)
 * 处理流(包装类)：处理流的构造参数是已经存在的流(装饰设计模式)，比如public BufferedOutputStream(OutputStream out)
 */

/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 */

class StreamActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "StreamActivity"
    }

    private val documented by lazy { getString(R.string.java_stream_base_describe) }
    private val describe by lazy { StringBuilder() }
    private val describeTv by lazy { findViewById<TextView>(R.id.java_stream_describe_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_stream)
        initView()

    }

    private fun initView() {
        describe.append(documented)
        describeTv.text = describe

        findViewById<TextView>(R.id.java_stream_show_describe_bt).setOnClickListener {
            describe.clear()
            describe.append(documented)
            describeTv.text = describe
        }

        findViewById<TextView>(R.id.java_stream_byte_base_stream_bt).setOnClickListener {
            describe.clear()
            describe.append(ByteBaseStream(this).getDescribe())
            describeTv.text = describe
        }

        findViewById<TextView>(R.id.java_stream_char_base_stream_bt).setOnClickListener {
            describe.clear()
            describe.append(CharBaseStream(this).getDescribe())
            describeTv.text = describe
        }

        findViewById<TextView>(R.id.java_stream_deal_stream_bt).setOnClickListener {
            describe.clear()
            describe.append(DealStream(this).getDescribe())
            describeTv.text = describe
        }
        findViewById<TextView>(R.id.java_stream_other_stream_bt).setOnClickListener {
            describe.clear()
            describe.append(OtherStream(this).getDescribe())
            describeTv.text = describe
        }
    }


}