package com.lucas.baselearn.java.stream

import android.content.Context
import android.util.Log
import com.lucas.baselearn.BaseAble
import com.lucas.basemodule.tool.FileHelp
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.FileWriter
import java.lang.Exception


/**
--字节流：inputStream/outputStream--
1、inputStream:字节输出流的抽象基类
//InputStream的三个重要方法,都是将内容以字节（byte）的形式读取到输入流中。
// 返回下一个字节的整形(int)表示，其实它每次只从数据源中读取一个字节的内容，而将所读的内容放入（int） 4个字节的最低8位中，其余3个字节不变。
int read()
//从输入流中最多读取b.length个字节存储在数组 b 中 ，并返回实际读入的字节数
int read(byte[] b)
//将输入流中最多 len 个数据字节读入到 byte 数组脚标。
int read(byte[] b , int off ,int len)
//跳过和丢弃此输入流中数据的 n 个字节，并返回实际跳过的字节数
long skip(long n)
//返回此输入流下一个方法调用可以不受阻塞地从此输入流读取（或跳过）估计字节数的
int available()
//在此输入流中标记当前的位置 ,允许最多再读入readlimit个字节
void mark(int readlimit)
//测试此输入流是否支持 mark 和 reset 方法
markSupported()
//将此流重新定位到最后一次对此输入流调用 mark 方法时的位置
reset()
//关闭此输入流并释放与该流关联的所有系统资源
close()
2、outputStream:字节输入流的抽象基类
//OutputStream的三个重要方法
//将 b.length 个字节从指定的 byte 数组写入此输出流 ,会自动调
void write(byte[] b)
//将指定 byte 数组中从偏移量 off 开始的 len 个字节
void write(byte[] b, int off, int len)
//将指定的字节写入此输出流 ，不会自动调用flush方法
void write(int b)
写入此输出流
//刷新此输出流并强制写出所有缓冲的输出字节
void flush()
//关闭此输出流并释放与此流有关的所有系统资源
void close()
3、FileInputStream/FileOutputStream 字节流的子类
 * FileOutputStream
 * FileOutputStream常用构造方法
public FileOutputStream(File file)
//append为true则会在原来文件的基础上写，而不会覆盖。
public FileOutputStream(File file, boolean append)
 *  重要方法
void write(byte[] b)
void write(byte[] b, int off, int len)
void write(int b)
 * FileOutputStream
 * FileInputStream常用构造方法
public FileInputStream(String name)
public FileInputStream(File file)
 * 重要方法
public int read() //返回读取的下一个字节 如果没有返回-1
public int read(byte b[]) //返回读取的总字节数，没有返回-1
public int read(byte b[], int off, int len) //返回读取的总字节数，没有返回-1
 *
 */
/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 */

class ByteBaseStream(context: Context) : BaseAble(context) {
    companion object {
        private const val TAG = "ByteBaseStream"
        private const val PATH = "java/stream/byteBaseStream.txt"
    }

    private val filePath by lazy {
        "${context.cacheDir}/java/stream/byte"
    }

    init {
        describePath = PATH
        createDescribeFile()
        showFileOutputStream()
        showFileInputStream()
        copyFile()
        bufferedStreamCopy()
    }

    //创建一个有描述的文件
    private fun createDescribeFile() {
        //        路径
//        val path = context.cacheDir
//        //        创建路径
//        File("${context.cacheDir}/javaStream").mkdirs()
//        val file = File("${context.cacheDir}/javaStream/describe.txt")
//        //        创建文件
//        if (!file.exists()) {
//            file.createNewFile()
//        }
        val file = FileHelp.createFile("${context.cacheDir}/javaStream", "describe.txt")
        val ops = FileWriter(file)
        ops.write("ok,i am create")
        ops.flush()
        ops.close()

    }

    //    读取一个文件的内容
    private fun showFileInputStream() {
        val file =
            FileHelp.createFile(filePath, "showBaseStream.txt")
        var fis: FileInputStream? = null
        try {
            val byteArray = ByteArray(1024)
            var len: Int = 0

            fis = FileInputStream(file)
            while ((fis?.read(byteArray).apply { len = this ?: 0 }) != -1) {
                Log.i(TAG, "[showFileInputStream]:${String(byteArray, 0, len)} ")
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            fis?.close()
        }
    }

    //    写入一个文件内容
    private fun showFileOutputStream() {
        val file =
            FileHelp.createFile(filePath, "showBaseStream.txt")
        var fos: FileOutputStream? = null
        try {
            fos = FileOutputStream(file, true)
            fos.write("time:${FileHelp.getTime()}-showFileOutPutStream is ok\n".toByteArray())
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            fos?.close()
        }
    }

    //拷贝文件
    private fun copyFile() {
        val file =
            FileHelp.createFile(filePath, "showBaseStream.txt")
        val copyFile =
            FileHelp.createFile(
                filePath,
                "copy_showBaseStream.txt"
            )

        var fis: FileInputStream? = null
        var fos: FileOutputStream? = null
        var len = 0
        var byteArray = ByteArray(1024)
        try {
            fis = FileInputStream(file)
            fos = FileOutputStream(copyFile)
            while (fis.read(byteArray).apply { len = this ?: 0 } != -1) {
                fos.write(byteArray, 0, len)
                Log.i(TAG, "[copyFile] content:\n${String(byteArray, 0, len)} ")
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            fis?.close()
            fos?.close()
        }
    }

    private fun bufferedStreamCopy() {
        val file =
            FileHelp.createFile(filePath, "showBaseStream.txt")
        val copyFile =
            FileHelp.createFile(
                filePath,
                "copy_buffered_showBaseStream.txt"
            )

        val fis = FileInputStream(file)
        val bis = BufferedInputStream(fis)
        val fos = FileOutputStream(copyFile)
        val bos = BufferedOutputStream(fos)
        var len = 0
        val byteArray = ByteArray(1024)
        while (bis.read(byteArray).apply { len = this ?: 0 } != -1) {
            bos.write(byteArray, 0, len)
            Log.i(TAG, "[bufferedStreamCopy] content:\n${String(byteArray, 0, len)} ")
        }
        bos.flush()
        fis?.close()
        bis?.close()
        fos?.close()
        bos?.close()

    }
}