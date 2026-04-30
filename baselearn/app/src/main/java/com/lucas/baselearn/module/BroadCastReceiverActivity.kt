package com.lucas.baselearn.module

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.lucas.baselearn.R
import com.lucas.baselearn.module.broadcast.LocalBroadcastReceiver
import com.lucas.baselearn.module.broadcast.RegisterBroadcastReceiver
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2023/12/20
 * @desc
 */
class BroadCastReceiverActivity : AppCompatActivity() {

    private val broadcastReceiver = RegisterBroadcastReceiver()
    private val localBroadcastReceiver = LocalBroadcastReceiver()
    private val localManager by lazy { LocalBroadcastManager.getInstance(this@BroadCastReceiverActivity) }

    companion object {
        private const val TAG = "BroadCastReceiverActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_broadcast)

        findViewById<TextView>(R.id.module_broadcast_describe_tv).text= FileHelp.getDescribe(this,"module/broadcast/describe.txt")

        findViewById<TextView>(R.id.module_broadcast_nor_tv).setOnClickListener {
            Log.i(TAG, "正常广播")
            val intent = Intent().apply {
                action = "send_nor_broadcastReceiver"
                setPackage(packageName)
                putExtra("type", "正常的广播")
            }
            sendBroadcast(intent)
        }
        findViewById<TextView>(R.id.module_broadcast_local_tv).setOnClickListener {

            Log.i(TAG, "本地注册广播")
            localManager.sendBroadcast(Intent().apply {
                action = "send_local_broadcastReceiver"
                putExtra("type", "本地的广播")
            })
        }
        findViewById<TextView>(R.id.module_broadcast_register_tv).setOnClickListener {
            Log.i(TAG, "动态注册广播")
            sendBroadcast(Intent().apply {
                action = "send_register_broadcastReceiver"
                putExtra("type", "动态注册的广播")
            })
        }
    }

    override fun onResume() {
        super.onResume()
        registerBroadcastReceiver()
        registerLocalBroadcastReceiver()
    }

    override fun onPause() {
        super.onPause()
        unRegisterBroadcastReceiver()
        unRegisterLocalBroadcastReceiver()
    }

    /**
     * ********************************动态注册***********************************
     */
    private fun registerBroadcastReceiver() {

        val intentFilter = IntentFilter().apply {
            addAction("send_register_broadcastReceiver")
        }
        registerReceiver(broadcastReceiver, intentFilter)

    }

    private fun unRegisterBroadcastReceiver() {
        unregisterReceiver(broadcastReceiver)
    }

    /**
     * ********************************本地广播***********************************
     */

    private fun registerLocalBroadcastReceiver() {
        val intentFilter = IntentFilter().apply {
            addAction("send_local_broadcastReceiver")
        }
        localManager.registerReceiver(localBroadcastReceiver, intentFilter)
    }

    private fun unRegisterLocalBroadcastReceiver() {
        localManager.unregisterReceiver(localBroadcastReceiver)
    }
}