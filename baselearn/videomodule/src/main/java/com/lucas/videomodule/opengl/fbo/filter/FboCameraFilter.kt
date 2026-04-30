package com.lucas.videomodule.opengl.fbo.filter

import android.content.Context
import android.opengl.GLES20
import com.lucas.videomodule.R
import com.lucas.videomodule.opengl.fbo.AbsFboFilter
import com.lucas.videomodule.opengl.filter.AbsFilterShared


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class FboCameraFilter(context: Context): AbsFboFilter(context,R.raw.camera_carema_vert,R.raw.camera_camera_fragment){
    private var matrix: FloatArray?=null

    override fun onDrawBefore() {
        //变换矩阵， 需要将原本的vCoord（01,11,00,10） 与矩阵相乘
        vMatrix = GLES20.glGetUniformLocation(program, "vMatrix")
        GLES20.glUniformMatrix4fv(vMatrix, 1, false, matrix, 0)
    }

    fun setMatrix(s: FloatArray) {
        matrix = s
    }

}