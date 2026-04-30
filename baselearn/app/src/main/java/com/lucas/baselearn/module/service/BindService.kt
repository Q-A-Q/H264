package com.lucas.baselearn.module.service

import android.app.Service
import android.content.Intent
import android.content.ServiceConnection
import android.os.Binder
import android.os.CountDownTimer
import android.os.IBinder
import android.util.Log


/**
 * @author lucas
 * @data 2024/1/7
 * @desc
 */
class BindService : Service() {
    companion object {
        private const val TAG = "BindService"
    }

    private val binder by lazy {
        BindInstance()
    }

    override fun onCreate() {
        Log.i(TAG, "onCreate")
        super.onCreate()

    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.i(TAG, "onStartCommand")
        startCountdown()
        return super.onStartCommand(intent, flags, startId)
    }

    override fun onDestroy() {
        Log.i(TAG, "onDestroy")
        super.onDestroy()
    }

    override fun onBind(p0: Intent?): IBinder? {
        Log.i(TAG, "onBind")
        return binder
    }

    override fun unbindService(conn: ServiceConnection) {
        super.unbindService(conn)
        Log.i(TAG, "unbindService")
    }

    class BindInstance : Binder() {
        fun connect(){
            Log.i(TAG, "BindInstance connect is invoke")
        }
    }

    private fun startCountdown() {
          object : CountDownTimer(10 * 1000L, 1000L) {

            override fun onTick(millisUntilFinished: Long) {
                val secondsLeft = millisUntilFinished / 1000
                Log.i(TAG, "${secondsLeft}秒")
            }

            override fun onFinish() {
                Log.i(TAG, "onFinish")
                startCountdown()
            }
        }.start()

    }
}