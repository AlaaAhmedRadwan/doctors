package com.codesroots.doctors.ui.medicationfragments.seekbar

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatSeekBar

class CustomSeekBar @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : AppCompatSeekBar(context, attrs, defStyleAttr) {

    private var paint: Paint = Paint()

    init {
        paint.color = resources.getColor(android.R.color.white)
        paint.textSize = 40f
        paint.textAlign = Paint.Align.LEFT
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Calculate the position of the progress thumb
        val thumbX = (width - paddingLeft - paddingRight) * progress / max + paddingLeft
        val thumbY = height / 2f

        // Draw the progress text
        val progressText = "$progress%"
        if (thumbX<500)
        canvas.drawText(progressText, thumbX.toFloat() , thumbY + 10, paint)
        else
        canvas.drawText(progressText, 500F , thumbY + 10, paint)

    }
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        // Disable manual control of the SeekBar
        return false
    }
}