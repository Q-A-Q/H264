package com.lucas.videomodule.opengl.fbo.filter

import android.content.Context
import android.opengl.GLES20
import com.lucas.videomodule.R
import com.lucas.videomodule.opengl.fbo.AbsFboFilter


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class FboBeautyFilter(context: Context): AbsFboFilter(context, R.raw.fbo_beauty_vert,R.raw.fbo_beauty_fragment){
    private var width = 0
    private var height = 0
    init {
        width = GLES20.glGetUniformLocation(program, "width")
        height = GLES20.glGetUniformLocation(program, "height")
    }
    override fun onDrawBefore() {
        GLES20.glUniform1i(width, mWidth)
        GLES20.glUniform1i(height, mHeight)
    }

}