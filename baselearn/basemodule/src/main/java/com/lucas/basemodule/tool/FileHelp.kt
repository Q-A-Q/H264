package com.lucas.basemodule.tool

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.util.Log
import java.io.BufferedInputStream
import java.io.BufferedReader
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.FileWriter
import java.io.IOException
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Date


/**
 * @author lucas
 * @data 2024/1/18
 * @desc
 */

object FileHelp {
    private const val TAG = "FileHelp"
    fun createFile(path: String, fileName: String): File {
        //创建路径
        File(path).apply {
            if (!this.exists()) {
                this.mkdirs()
            }
        }
        return File("$path/$fileName").apply {
            if (!this.exists()) {
                this.createNewFile()
            }
        }
    }

    fun getTime(): String {
        val currentTime = System.currentTimeMillis()
        val date = Date(currentTime)
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
        return sdf.format(date)
    }

    fun getDescribe(context: Context, path: String): String {
        val sb = StringBuffer()
        var line: String = ""
        val assetsStream = context.assets.open(path)
        val br = BufferedReader(InputStreamReader(assetsStream))
        while (br.readLine().apply {
                line = this ?: ""
            } != null) {
            sb.append(line).append("\n\n")
        }
        Log.i("FileHelp", "[getDescribe] $sb")

        return sb.toString()
    }

    fun getAssetsStream(context: Context, path: String): ByteArray {
        val sb = StringBuffer()
        var line: String = ""
        val assetsStream = context.assets.open(path)
        val bis = BufferedInputStream(assetsStream)
        val byteArray = ByteArray(1024)
        var len = 0

        val abos = ByteArrayOutputStream()

        while (bis.read(byteArray)?.apply {
                len = this
            } != -1) {
            abos.write(byteArray, 0, len)
        }
        return abos.toByteArray()
    }

    fun getFileStream(context: Context, path: String): ByteArray {
        val sb = StringBuffer()
        var line: String = ""
        val file = File(path)
        val fis=FileInputStream(file)
        val bis = BufferedInputStream(fis)
        val byteArray = ByteArray(1024)
        var len = 0

        val abos = ByteArrayOutputStream()

        while (bis.read(byteArray)?.apply {
                len = this
            } != -1) {
            abos.write(byteArray, 0, len)
        }
        return abos.toByteArray()
    }

    fun writeBytes(path: String, array: ByteArray?) {
        var writer: FileOutputStream? = null
        try {
            // 打开一个写文件器，构造函数中的第二个参数true表示以追加形式写文件
            writer = FileOutputStream(
                path, true
            )
            writer.write(array)
            writer.write('\n'.code)
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            try {
                writer?.close()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

    fun writeContent(path: String, array: ByteArray): String? {
        val HEX_CHAR_TABLE = charArrayOf(
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
        )
        val sb = StringBuilder()
        for (b in array) {
            sb.append(HEX_CHAR_TABLE[b.toInt() and 0xf0 shr 4])
            sb.append(HEX_CHAR_TABLE[b.toInt() and 0x0f])
        }
        Log.i(TAG, "writeContent: $sb")
        var writer: FileWriter? = null
        try {
            // 打开一个写文件器，构造函数中的第二个参数true表示以追加形式写文件
            writer = FileWriter(
                path,
                true
            )
            writer.write(sb.toString())
            writer.write("\n")
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            try {
                writer?.close()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
        return sb.toString()
    }

    @Throws(IOException::class)
    fun copyAssets(context: Context, assetsName: String, path: String) {
        Log.i("FileHelp", "[copyAssets] assetsName:$assetsName,path:$path")
        val assetFileDescriptor: AssetFileDescriptor = context.assets.openFd(assetsName)
        val from = FileInputStream(assetFileDescriptor.fileDescriptor).channel
        val to = FileOutputStream(path).channel
        from.transferTo(assetFileDescriptor.startOffset, assetFileDescriptor.length, to)
    }
}