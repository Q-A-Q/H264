package com.lucas.basemodule.tool

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat.startActivity
import com.lucas.basemodule.BaseConst

object JumpHelp {
    fun jumpActivity(context: Context, cls: Class<*>) {
        startActivity(context, Intent(context, cls), null)
    }

    fun jumpActivity(context: Context, cls: Class<*>, title: String, path: String) {
        startActivity(context, Intent(context, cls).apply {
            this.putExtra(BaseConst.TITLE, title)
            this.putExtra(BaseConst.DESCRIBE_PATH, path)
        }, null)
    }
}