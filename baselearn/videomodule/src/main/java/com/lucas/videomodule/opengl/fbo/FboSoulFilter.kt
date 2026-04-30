package com.lucas.videomodule.opengl.fbo

import android.content.Context
import android.opengl.GLES20


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class FboSoulFilter(context: Context): AbsFboFilter(context,
    com.lucas.videomodule.R.raw.fbo_soul_vert, com.lucas.videomodule.R.raw.fbo_soul_fragment){

    private var scalePercent = 0
    var scale = 0.0f //缩放，越大就放的越大

    private var mixturePercent = 0
    var mix = 0.0f //透明度，越大越透明

    init {
        scalePercent = GLES20.glGetUniformLocation(program, "scalePercent")
        mixturePercent = GLES20.glGetUniformLocation(program, "mixturePercent")
    }


    override fun onDrawBefore() {
        GLES20.glUniform1f(scalePercent, scale + 1.0f)
        //        1  -  0     1减到 0
        GLES20.glUniform1f(mixturePercent, 1.0f - mix)
        scale += 0.08f
        mix += 0.08f
        if (scale >= 1.0) {
            scale = 0.0f
        }
        if (mix >= 1.0) {
            mix = 0.0f
        }
    }
}