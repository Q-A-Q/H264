package com.lucas.viewmodule.anima

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationSet
import android.view.animation.AnimationUtils
import android.widget.TextView
import android.widget.Toast
import com.lucas.viewmodule.R

class ViewAnimaViewActivity : AppCompatActivity() {
    private  val view by lazy { findViewById<ViewAnimationView>(R.id.view_anima_demo) }
    private  val tv by lazy { findViewById<TextView>(R.id.view_anima_tv) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_activity_view_anima)


        val anima=AnimationUtils.loadAnimation(this,R.anim.anima_scale)
        anima.duration=700
        anima.repeatCount= Animation.INFINITE
        anima.repeatMode=Animation.REVERSE 
        anima.fillBefore=true
        view.startAnimation(anima)

//        val sanima=AnimationUtils.loadAnimation(this,R.anim.anima_scale)
//        sanima.duration=700
//        sanima.repeatCount= Animation.INFINITE
//        sanima.repeatMode=Animation.REVERSE
//        sanima.fillAfter=true
//        tv.startAnimation(sanima)
//
//        tv.setOnClickListener {
//            Toast.makeText(this,"点击",Toast.LENGTH_SHORT).show()
//        }


    }
}