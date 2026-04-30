package com.lucas.baselearn.module.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast


/**
 * @author lucas
 * @data 2024/1/8
 * @desc
 */
class NorBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        Log.i("NorBroadcastReceiver","NorBroadcastReceiver")
        Toast.makeText(p0, "收到广播:${p1?.getStringExtra("type")}", Toast.LENGTH_SHORT).show()
    }
}