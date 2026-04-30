package com.lucas.viewmodule.base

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
class BaseSelfView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes def: Int = -1
) : View(context, attrs, def) {

    private val paint by lazy { Paint() }
    private val linePaint by lazy { Paint() }
    private val pathPaint by lazy { Paint() }
    private val translatePaint by lazy { Paint() }

    init {
        initPaint(paint, Color.BLACK, 2, Paint.Style.STROKE)
        initPaint(linePaint, Color.BLUE, 10, Paint.Style.STROKE)
        initPaint(pathPaint, Color.RED, 15, Paint.Style.STROKE)

    }

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas)
        canvas?.drawColor(Color.YELLOW)
        canvas?.drawCircle(190f, 200f, 150f, paint);
        canvas?.drawLine(300f,300f,400f,400f,linePaint)
        canvas?.drawPoint(410f,410f,linePaint)
        val rect= Rect(420,420,500,500)
        canvas?.drawRect(rect,linePaint)

        canvas?.translate(100f,100f)

        val path= Path()
        path.moveTo(510f,510f)
        path.lineTo(650f,650f)
        path.lineTo(550f,650f)
        path.close()
        canvas?.drawPath(path,pathPaint)


    }

    private fun initPaint(p: Paint, color: Int, width: Int, type: Paint.Style) {
        p.color = color
        p.strokeWidth = width.toFloat()
        p.style = type
    }
}