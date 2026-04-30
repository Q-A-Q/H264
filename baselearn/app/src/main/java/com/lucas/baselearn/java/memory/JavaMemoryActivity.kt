package com.lucas.baselearn.java.memory

import android.os.Bundle
import android.os.Environment
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp

/**
 * *********基本知识***********
 * 内部存储：
 * ①data文件夹：app的包名，存储着应用程序相关的数据，data/data/包名/(shared_prefs、database、files、cache)
 *      data目录：Environment.getDataDirectory()
 *      /data
 *
 *      files目录：context.getFilesDir()
 *      /data/user/0/packname/files
 *
 *      cache目录：context.getCacheDir()
 *      /data/user/0/packname/cache
 *
 *      自定义目录：context.getDir(“myFile”, MODE_PRIVATE)
 *      /data/user/0/packname/app_myFile
 *
 *      路径中都带有包名，说明他们是属于某个应用
 *
 * ②app文件夹：存放着所有app的apk文件夹
 *
 * 外部存储：mnt，sdcard
 * ①公有目录：有9大类，比如DCIM、Download等系统为用户创建的文件夹
 *      外部存储"根"目录：Environment.getExternalStorageDirectory()
 *      /storage/emulated/0
 *
 *      外部存储"公有"目录：Environment.getExternalStoragePublicDirectory (Environment.DIRECTORY_DCIM)
 *      /storage/emulated/0
 *
 * ②私有目录： 即Android文件夹/storage/sdcard/Android/，其中的data文件夹包含了许多包名组成的文件夹，当用户卸载掉App之后，相关的数据会一并删除
 *      外部存储私有files目录：context.getExternalFilesDir()
 *      /storage/emulated/0/Android/data/packname/files
 *
 *      外部存储私有cache目录：context.getExternalCacheDir()
 *      /storage/emulated/0/Android/data/packname/cache
 *
 *
 * ③外部存储需要添加权限：
 *
 * 注意上述最后两个API：当app被卸载后，sdCard/Android/data/PackageName/下的所有文件都会被删除，不会留下垃圾信息。
 * 两个API对应的目录分别对应着 设置->应用->应用详情里面的“清除数据”与“清除缓存”选项。
 *
 * **********注意事项************
 * 1.检查挂载状态：判断外部存储是否可用 MEDIA_MOUNTED.equals(Environment.getExternalStorageState())
 * 2.权限检查：
 * 3.检查存储路径：判断文件目录是否存在 file.exists()
 * 4.检查存储文件是否正常
 */
/**
 * @author lucas
 * @data 2024/1/10
 * @desc
 */

class JavaMemoryActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "JavaMemoryActivity"
    }

    private val tv by lazy { findViewById<TextView>(R.id.java_memory_content_tv) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_memory)
        tv.text= FileHelp.getDescribe(this,"java/memory/describe.txt")

        //内部
        findViewById<TextView>(R.id.java_memory_data_tv).apply {
            setOnClickListener {
                text = "date目录：${context.dataDir.absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_cache_tv).apply {
            setOnClickListener {
                text = "cache目录：${context.cacheDir.absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_files_tv).apply {
            setOnClickListener {
                text = "files目录：${context.filesDir.absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_self_tv).apply {
            setOnClickListener {
                text = "自定义目录：${context.getDir("", MODE_PRIVATE).absolutePath}"
            }
        }
        //外部
        findViewById<TextView>(R.id.java_memory_out_dir_tv).apply {
            setOnClickListener {
                text = "外部根目录：${Environment.getExternalStorageDirectory().absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_out_public_tv).apply {
            setOnClickListener {
                text =
                    "外部公共目录：${Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_out_internal_cache_tv).apply {
            setOnClickListener {
                text = "外部私有cache目录：${context.externalCacheDir?.absolutePath}"
            }
        }
        findViewById<TextView>(R.id.java_memory_out_internal_files_tv).apply {
            setOnClickListener {
                text = "外部私有files目录：${context.getExternalFilesDir("")?.absolutePath}"
            }
        }
    }
}