package com.lucas.baselearn.module.service

import android.app.Service
import android.content.Intent
import android.os.CountDownTimer
import android.os.IBinder
import android.util.Log


/**
 * @author lucas
 * @data 2024/1/7
 * @desc
 */
class StartService : Service() {
    companion object {
        private const val TAG = "StartService"
    }

    private val countdownTime = 10
    private var timer: CountDownTimer? = null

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
        timer?.cancel()
        super.onDestroy()
    }

    override fun onBind(p0: Intent?): IBinder? {
        Log.i(TAG, "onBind")
        return null
    }

    private fun startCountdown() {
        timer = object : CountDownTimer(countdownTime * 1000L, 1000L) {

            override fun onTick(millisUntilFinished: Long) {
                val secondsLeft = millisUntilFinished / 1000
                Log.i(TAG, "${secondsLeft}秒")
            }

            override fun onFinish() {
                Log.i(TAG, "onFinish")
                timer = null
                startCountdown()
            }
        }

        timer?.start()
    }

}