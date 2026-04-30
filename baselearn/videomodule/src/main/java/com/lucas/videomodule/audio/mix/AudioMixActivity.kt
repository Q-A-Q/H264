package com.lucas.videomodule.audio.mix

import android.media.AudioFormat
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.view.MotionEvent
import android.widget.TextView
import com.lucas.basemodule.BaseConst
import com.lucas.basemodule.DescribeActivity
import com.lucas.basemodule.tool.FileHelp
import com.lucas.basemodule.tool.JumpHelp
import com.lucas.videomodule.R
import com.lucas.videomodule.audio.clip.PcmHelp
import com.maniu.douyinclip.PcmToWavUtil
import java.io.File

class AudioMixActivity : AppCompatActivity() {

    private val titleTv by lazy {
        findViewById<TextView>(R.id.audio_mix_title_tv)
    }
    private val clipBt by lazy {
        findViewById<TextView>(R.id.audio_mix_bt_tv)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_audio_mix)

        titleTv.setOnClickListener {
            JumpHelp.jumpActivity(this@AudioMixActivity, DescribeActivity::class.java,
                "${titleTv.text}", BaseConst.DESCRIBE_PATH_AUDIO_MIX) }

        clipBt.setOnClickListener {
            val aacPath = File("${filesDir}/audio_source.mp3").absolutePath
            val videoPath =  File("${filesDir}/audio_source_v.MP4").absolutePath
            FileHelp.copyAssets(this@AudioMixActivity, BaseConst.SOURCE_PATH_AUDIO_MP3,aacPath)
            FileHelp.copyAssets(this@AudioMixActivity, BaseConst.SOURCE_PATH_AUDIO_MP4,videoPath)


            PcmHelp.clip(aacPath,"${filesDir}/audio_clip_a.pcm",3*1000*1000,6*1000*1000)
            PcmHelp.clip(videoPath,"${filesDir}/audio_clip_v.pcm",3*1000*1000,6*1000*1000)

            PcmHelp.mixPcm("${filesDir}/audio_clip_a.pcm","${filesDir}/audio_clip_v.pcm","${filesDir}/audio_mix.pcm",60,30)

            PcmToWavUtil(
                44100, AudioFormat.CHANNEL_IN_STEREO,
                2, AudioFormat.ENCODING_PCM_16BIT
            ).pcmToWav(
                "${filesDir}/audio_mix.pcm", "${filesDir}/audio_mix.mp3"
            )

        }
    }
}