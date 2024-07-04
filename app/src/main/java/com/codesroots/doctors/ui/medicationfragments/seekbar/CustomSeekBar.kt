package com.codesroots.doctors.ui.medicationfragments.seekbar

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatSeekBar

class CustomSeekBar @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : AppCompatSeekBar(context, attrs, defStyleAttr) {

    private var paint: Paint = Paint()

    init {
        paint.color = resources.getColor(android.R.color.black)
        paint.textSize = 40f
        paint.textAlign = Paint.Align.CENTER
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Calculate the position of the progress thumb
        val thumbX = (width - paddingLeft - paddingRight) * progress / max + paddingLeft
        val thumbY = height / 2f

        // Draw the progress text
        val progressText = "$progress%"
        canvas.drawText(progressText, thumbX.toFloat() + 100 , thumbY + 10, paint)
    }
}