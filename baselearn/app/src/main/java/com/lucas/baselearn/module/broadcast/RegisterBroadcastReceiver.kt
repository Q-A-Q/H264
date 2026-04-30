package com.lucas.baselearn.module.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast


/**
 * @author lucas
 * @data 2024/1/8
 * @desc
 */
class RegisterBroadcastReceiver :BroadcastReceiver(){
    override fun onReceive(p0: Context?, p1: Intent?) {
        Toast.makeText(p0, "收到广播:${p1?.getStringExtra("type")}", Toast.LENGTH_SHORT).show()
    }

}