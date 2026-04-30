package com.lucas.ffmpeg

import android.view.Surface
import android.view.SurfaceView
import android.widget.RelativeLayout


/**
 * @author lucas
 * @data 2024/6/27
 * @desc
 */
class VideoPlayer(private val surfaceView: SurfaceView) {



    //没有问题
    external fun play(url: String?, surface: Surface?)

    //直播  rtm 协议 直播 万能
    //    获取到视频的宽高
    fun onSizeChange(width: Int, heigth: Int) {
        val ratio = width / heigth.toFloat()
        val screenWidth = surfaceView!!.context.resources.displayMetrics.widthPixels
        var videoWidth = 0
        var videoHeigth = 0
        videoWidth = screenWidth
        videoHeigth = (screenWidth / ratio).toInt()
        val lp = RelativeLayout.LayoutParams(videoWidth, videoHeigth)
        surfaceView!!.layoutParams = lp //调整surfaceview控件的大小
    }


    companion object{
        init {
            System.loadLibrary("myffmpeg")
        }

    }

}