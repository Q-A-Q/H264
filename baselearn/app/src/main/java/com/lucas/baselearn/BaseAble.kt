package com.lucas.baselearn

import android.content.Context
import android.util.Log
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader


/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 */

abstract class BaseAble(val context: Context) {
    var describePath = ""
    fun getDescribe(): String {
        val sb = StringBuffer()
        var line: String = ""
        val assetsStream = context.assets.open(describePath)
        val br = BufferedReader(InputStreamReader(assetsStream))
        while (br.readLine().apply {
                line = this?:""
            } != null) {
            sb.append(line).append("\n\n")
        }
        Log.i("BaseAble", sb.toString())

        return sb.toString()
    }
}