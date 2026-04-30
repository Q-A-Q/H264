package com.lucas.viewmodule.anima

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.util.AttributeSet
import android.view.View
import androidx.annotation.AttrRes

/**
 * @author lucas
 * @data 2024/6/2
 * @desc
 */
class ViewAnimationView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes def: Int = -1
) : View(context, attrs, def) {

    private val paint by lazy { Paint() }

    init {
        initPaint(paint, Color.BLACK, 4, Paint.Style.FILL_AND_STROKE)
    }

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas)
//        canvas?.drawColor(Color.YELLOW)
        canvas?.drawCircle(600f, 200f, 150f, paint);
    }

    private fun initPaint(p: Paint, color: Int, width: Int, type: Paint.Style) {
        p.color = color
        p.strokeWidth = width.toFloat()
        p.style = type
    }
}