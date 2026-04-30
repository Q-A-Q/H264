package com.lucas.baselearn.java.file

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.view.recyclerview.MyRecyclerView
import java.io.File


/**
 * @author lucas
 * @data 2024/1/10
 * @desc
 */

/**
 * ****文件操作File****
 * 操作目录：文件夹
 * ①mkdir：仅限已经存在父目录情况下使用
 * ②mkdirs：如果不存在就创建，存在就在原来的基础上使用
 *
 * 操作文件：
 * ①创建文件：createNewFile
 * ②获取路径：File.getAbsoultePath
 * ③文件或文件夹的父目录：File.getParent
 * ④获得文件或文件夹的名称：File.getName()
 * ⑤判断是文件或文件夹：File.isDirectory()
 * ⑥列出文件夹下的所有文件和文件夹名：File.listFiles();
 * ⑦修改文件夹和文件名： File.renameTo(dest);
 * ⑧删除文件夹或文件： File.delete();
 */

class FilesOperateActivity : AppCompatActivity() {
    private var dirPath = ""
    private val dirNameEt by lazy { findViewById<EditText>(R.id.java_files_dir_name_et) }
    private val fileNameEt by lazy { findViewById<EditText>(R.id.java_files_file_name_et) }
    private  val showPath by lazy {   findViewById<TextView>(R.id.java_files_choose_path_tv)}
    private  val chooseFile by lazy {   findViewById<TextView>(R.id.java_files_list_choose_tv)}
    private var dirList :List<String>? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_java_files)

        findViewById<TextView>(R.id.java_files_mkdir_files_tv).setOnClickListener {
            dirPath = filesDir.absolutePath
            showPath.text = "选择路径:$dirPath"
        }
        findViewById<TextView>(R.id.java_files_mkdir_cache_tv).setOnClickListener {
            dirPath = cacheDir.absolutePath
            showPath.text = "选择路径:$dirPath"
        }
        findViewById<TextView>(R.id.java_files_mkdir_self_tv).setOnClickListener {
            dirPath = getDir("lucas", MODE_PRIVATE).absolutePath
            showPath.text = "选择路径:$dirPath"
        }

        //文件夹操作
        findViewById<TextView>(R.id.java_files_dir_create_tv).apply {
            setOnClickListener {
                val file = File("$dirPath/${dirNameEt.text}")
                val result = file.mkdirs()
                text = "创建文件夹:是否成功：$result,文件夹是否存在：${file.exists()}"
            }
        }

        findViewById<TextView>(R.id.java_files_dir_delete_tv).apply {
            setOnClickListener {
                val file = File("$dirPath/${dirNameEt.text}")
                val result = file.delete()
                text =
                    "删除文件夹:\n $dirPath/${dirNameEt.text}\n 是否删除成功：$result\n 是否存在${file.exists()}"
            }
        }

        //文件操作
        findViewById<TextView>(R.id.java_files_file_create_tv).apply {
            setOnClickListener {
                val filePath = File("$dirPath/${dirNameEt.text}")
                filePath.mkdirs()
                val file = File("$dirPath/${dirNameEt.text}/${fileNameEt.text}")
                val result = if (file.exists()) {
                    true
                } else {
                    file.createNewFile()
                }
                text = "创建文件:是否成功：$result,文件是否存在：${file.exists()}"
            }
        }

        findViewById<TextView>(R.id.java_files_file_delete_tv).apply {
            setOnClickListener {
                val file = File("$dirPath/${dirNameEt.text}/${fileNameEt.text}")
                val result = file.delete()
                text =
                    "删除文件:\n $dirPath/${dirNameEt.text}\n 是否删除成功：$result\n 是否存在${file.exists()}"
            }
        }
        //文件列表操作

        val rv = findViewById<MyRecyclerView>(R.id.java_files_rv)

        findViewById<TextView>(R.id.java_files_list_tv).apply {
            setOnClickListener {
                val dirPath = File("$dirPath/${dirNameEt.text}")
                dirList=dirPath.listFiles().toList().map { "$it" }

                dirList?.let {list->
                    rv.setOnItemClick(list) {
                        chooseFile.text = "选择文件:${list[it]}"
                    }
                }
            }
        }
    }
}