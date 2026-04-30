package com.lucas.videomodule.opengl.fbo.filter

import android.content.Context
import com.lucas.videomodule.R
import com.lucas.videomodule.opengl.fbo.AbsFboFilter
import com.lucas.videomodule.opengl.filter.AbsFilterShared


/**
 * @author lucas
 * @data 2024/6/20
 * @desc
 */
class FboSplitFilter(context: Context): AbsFboFilter(context, R.raw.camera_split_vert,R.raw.camera_split_fragment){
    override fun onDrawBefore() {
    }
}