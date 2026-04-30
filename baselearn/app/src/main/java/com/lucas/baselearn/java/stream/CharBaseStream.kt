package com.lucas.baselearn.java.stream

import android.content.Context
import android.util.Log
import com.lucas.baselearn.BaseAble
import com.lucas.basemodule.tool.FileHelp
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.FileReader
import java.io.FileWriter


/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 * --字符流 Reader/Writer--
1、Reader:输入字符流抽象基类

//Reader的重要方法
//都是将内容以字符（char）的形式读取到输入流中。
int read()
int read(char[] b)
int read(char[] b , int off ,int len)

2、Writer：输出字符流抽象基类

void write(char[] b)
void write(char[] b, int off, int len)
void write(int b)

void write(String str)
void write(String str, int off, int len)
Writer append(char c)
Writer append(CharSequence csq)
Writer append(CharSequence csq, int start, int end)

3、FileReader/FileWriter

 * FileReader
 * FileReader常用构造方法
public FileReader(String fileName)
public FileReader(File file)
 * 重要方法

//都是继承自Reader的方法
int read()
int read(char[] b)
int read(char[] b , int off ,int len)

 * FileWriter
 * FileWriter常用构造方法
public FileWriter(String fileName)
public FileWriter(String fileName, boolean append) //boolean append是否在原有基础上继续写
public FileWriter(File file)
public FileWriter(File file, boolean append)//boolean append是否在原有基础上继续写
 * 重要方法
//都是继承自Writer
void write(char[] b)
void write(char[] b, int off, int len)
void write(int b)


void write(String str)
void write(String str, int off, int len)
Writer append(char c)
Writer append(CharSequence csq)
Writer append(CharSequence csq, int start, int end)

4、处理流：BufferedReader/BufferedWriter(需要inflush才能及时读取到数据 )

读取字符时会一次读取若干字符到缓冲区，然后逐个返回给程序，降低读取文件的次数。
 *         BufferedReader
 * 读取字符时会一次读取若干字符到缓冲区，然后逐个返回给程序，降低读取文件的次数。
 * 常用构造方法
public BufferedReader(Reader in)
 * 重要方法
public int read()
public int read(char cbuf[], int off, int len)
String readLine(boolean ignoreLF)
public String readLine()

 *         BurreredWriter
 * 写出字符时先写到缓冲区，缓冲区写满再写到文件，降低写文件的次数，提高效率。
 * 常用构造方法
public BufferedWriter(Writer out)
 * 重要方法
public void write(int c)
public void write(char cbuf[], int off, int len)
public void write(String s, int off, int len)
public void newLine() //可输入一个跨平台的换行符
public void flush()
public void close()

 */

class CharBaseStream(context: Context) : BaseAble(context) {
    companion object {
        private const val TAG = "CharBaseStream"
        private const val PATH = "java/stream/charBaseStream.txt"
    }

    private val filePath by lazy {
        "${context.cacheDir}/java/stream/char"
    }

    init {
        describePath = PATH
        showWriterStream()
        showReadStream()
        copyFile()
        copyBufferFile()
    }


    //    读取一个文件的内容
    private fun showReadStream() {
        val file = FileHelp.createFile(filePath, "showBaseStream.txt")
        val fr = FileReader(file)
        val charArray = CharArray(1024)
        var len = 0
        while (fr.read(charArray).apply {
                len = this ?: 0
            } != -1) {
            Log.i(TAG, "[showReadStream] read content:${String(charArray, 0, len)}")
        }
        fr.close()

    }

    //    写入一个文件内容
    private fun showWriterStream() {
        val file = FileHelp.createFile(filePath, "showBaseStream.txt")
        val fw = FileWriter(file,true)
        fw.write("time:${FileHelp.getTime()},show fileWriter\n")
        fw.close()
    }

    //拷贝文件
    private fun copyFile() {
        val file = FileHelp.createFile(filePath, "showBaseStream.txt")
        val copyFile = FileHelp.createFile(filePath, "copy_showBaseStream.txt")

        val fr = FileReader(file)
        val fw = FileWriter(copyFile)

        var len = 0
        val charArray = CharArray(1024)
        while (fr.read(charArray).apply {
                len = this ?: 0
            } != -1) {
            fw.write(charArray, 0, len)
            Log.i(TAG, "[copyFile] read content:${String(charArray, 0, len)}")
        }
        fr.close()
        fw.close()
    }

    //拷贝文件
    fun copyBufferFile() {
        val file = FileHelp.createFile(filePath, "showBaseStream.txt")
        val copyFile = FileHelp.createFile(filePath, "copy_showBaseStream.txt")

        val fr = FileReader(file)
        val fw = FileWriter(copyFile)
        val br=BufferedReader(fr)
        val bw=BufferedWriter(fw)
        var line=""
        val sb=StringBuffer()

        while (br.readLine().apply {
                line = this?:""
            } != null) {
            sb.append(line).append("\n")
            bw.write(sb.toString())
            Log.i(TAG, "[copyBufferFile] read content:${sb}")
        }
        fr.close()
        fw.close()
    }
}