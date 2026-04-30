package com.lucas.baselearn.java.stream

import android.content.Context
import com.lucas.baselearn.BaseAble
import com.lucas.baselearn.R


/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 */

class DealStream(context: Context):BaseAble(context) {
    companion object {
        private const val TAG = "DealStream"
        private const val PATH = "java/stream/dealBaseStream.txt"
    }

    init {
        describePath = PATH
    }
}