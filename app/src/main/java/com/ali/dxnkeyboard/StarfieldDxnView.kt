package com.ali.dxnkeyboard

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import kotlin.random.Random

class StarfieldDxnView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private data class Star(
        var x: Float,
        var y: Float,
        var radius: Float,
        var speed: Float,
        var alpha: Int
    )

    private val stars = mutableListOf<Star>()
    private val starPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFD700")
        style = Paint.Style.FILL
    }

    private val dxnPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#28FFD700")
        textSize = 95f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        textAlign = Paint.Align.CENTER
        letterSpacing = 0.25f
    }

    private val devPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#45FFE600")
        textSize = 32f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        textAlign = Paint.Align.CENTER
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        stars.clear()
        for (i in 0 until 60) {
            stars.add(
                Star(
                    x = Random.nextFloat() * w,
                    y = Random.nextFloat() * h,
                    radius = Random.nextFloat() * 3.5f + 1.2f,
                    speed = Random.nextFloat() * 4.2f + 1.4f,
                    alpha = Random.nextInt(90, 250)
                )
            )
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.parseColor("#08080A"))

        val cx = width / 2f
        val cy = height * 0.48f
        canvas.drawText("DXN", cx, cy, dxnPaint)
        canvas.drawText("المطور علي", cx, cy + 44f, devPaint)

        for (s in stars) {
            starPaint.alpha = s.alpha
            canvas.drawCircle(s.x, s.y, s.radius, starPaint)
            s.y += s.speed
            if (s.y > height) {
                s.y = -8f
                s.x = Random.nextFloat() * width
            }
        }
        postInvalidateOnAnimation()
    }
}

