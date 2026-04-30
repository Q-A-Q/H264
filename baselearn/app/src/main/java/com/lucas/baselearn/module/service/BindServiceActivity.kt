package com.lucas.baselearn.module.service

import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.baselearn.R
import com.lucas.basemodule.tool.FileHelp


/**
 * @author lucas
 * @data 2023/12/26
 * @desc
 */
class BindServiceActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "BindServiceActivity"
    }

    private var binder: BindService.BindInstance? = null

    private var connection: ServiceConnection? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_module_service_bind)
        findViewById<TextView>(R.id.module_service_bind_content_tv).text=
            FileHelp.getDescribe(this,"module/service/bindService.txt")

        findViewById<TextView>(R.id.module_service_bind_bind_tv).setOnClickListener {
            Log.i(TAG, "bind service")

            startService(Intent(this@BindServiceActivity,BindService::class.java))
            connection = object : ServiceConnection {
                override fun onServiceConnected(p0: ComponentName?, p1: IBinder?) {
                    binder = p1 as? BindService.BindInstance
                    binder?.connect()
                }

                override fun onServiceDisconnected(p0: ComponentName?) {
                }
            }

            bindService(
                Intent(this@BindServiceActivity, BindService::class.java), connection!!,
                BIND_AUTO_CREATE
            )
        }
        findViewById<TextView>(R.id.module_service_bind_unbind_tv).setOnClickListener {
            Log.i(TAG, "unbind service")
            connection?.let {
                unbindService(it)
                connection = null
            } ?: let {
                Log.i(TAG, "connection is null")
            }
        }
    }
}