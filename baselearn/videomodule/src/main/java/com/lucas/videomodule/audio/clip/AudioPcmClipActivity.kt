package com.lucas.videomodule.audio.clip

import android.media.AudioFormat
import android.media.MediaFormat
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lucas.basemodule.BaseConst
import com.lucas.basemodule.BaseConst.SOURCE_PATH_AUDIO_MP3
import com.lucas.basemodule.BaseConst.SOURCE_PATH_AUDIO_MP4
import com.lucas.basemodule.DescribeActivity
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.videomodule.R
import com.maniu.douyinclip.PcmToWavUtil
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.nio.ByteBuffer


class AudioPcmClipActivity : AppCompatActivity() {
    private val titleTv by lazy {
        findViewById<TextView>(R.id.audio_pcm_clip_title_tv)
    }
    private val clipBt by lazy {
        findViewById<TextView>(R.id.audio_pcm_clip_bt_tv)
    }

    private val playBt by lazy {
        findViewById<TextView>(R.id.audio_pcm_clip_play_bt_tv)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_audio_clip)
        titleTv.setOnClickListener {
            JumpHelp.jumpActivity(this@AudioPcmClipActivity, DescribeActivity::class.java,
                "${titleTv.text}", BaseConst.DESCRIBE_PATH_AUDIO_PCM_CLIP) }

        clipBt.setOnClickListener {

            object : Thread() {
                override fun run() {
                    try {

                        val aacPath = File("${filesDir}/audio_source.mp3").absolutePath
                        val videoPath =  File("${filesDir}/audio_source_v.MP4").absolutePath
                        FileHelp.copyAssets(this@AudioPcmClipActivity,SOURCE_PATH_AUDIO_MP3,aacPath)
                        FileHelp.copyAssets(this@AudioPcmClipActivity,SOURCE_PATH_AUDIO_MP4,videoPath)

                        PcmHelp.clip(aacPath,"${filesDir}/audio_clip_a.pcm",3*1000*1000,6*1000*1000)
                        PcmToWavUtil(
                            44100, AudioFormat.CHANNEL_IN_STEREO,
                            2, AudioFormat.ENCODING_PCM_16BIT
                        ).pcmToWav(
                            "${filesDir}/audio_clip_a.pcm", "${filesDir}/audio_clip_a.mp3"
                        )


                        PcmHelp.clip(videoPath,"${filesDir}/audio_clip_v.pcm",3*1000*1000,6*1000*1000)
                        PcmToWavUtil(
                            44100, AudioFormat.CHANNEL_IN_STEREO,
                            2, AudioFormat.ENCODING_PCM_16BIT
                        ).pcmToWav(
                            "${filesDir}/audio_clip_v.pcm", "${filesDir}/audio_clip_v.mp3"
                        )

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }.start()


        }


        playBt.setOnClickListener {

            object : Thread() {
                override fun run() {
                    try {
                        PcmHelp.initPlay()
                        //设置解码数据容器最大
                        val maxBufferSize = 100 * 1000
                        //设置解码数据容器
                        val readPcmBuffer = ByteArray(maxBufferSize)

                        val videoPcm = File("${filesDir}/audio_clip_v.mp3").absolutePath
                        val bfi=BufferedInputStream(FileInputStream(videoPcm))
                        while(bfi.read(readPcmBuffer)!=-1){
                            PcmHelp.doPlay(readPcmBuffer)
                        }


                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }.start()


        }

    }
}