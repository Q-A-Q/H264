package com.lucas.baselearn.java.stream

import android.content.Context
import com.lucas.baselearn.BaseAble


/**
 * @author lucas
 * @data 2024/1/14
 * @desc
 */

class OtherStream(context: Context):BaseAble(context) {
    companion object {
        private const val TAG = "OtherStream"
        private const val PATH = "java/stream/otherBaseStream.txt"
    }

    init {
        describePath = PATH
    }
}