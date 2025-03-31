package com.codesroots.doctors.ui.medicationfragments.seekbar

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatSeekBar
import androidx.core.view.isVisible

class CustomSeekBar @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : AppCompatSeekBar(context, attrs, defStyleAttr) {

    private var paint: Paint = Paint()

    init {
        paint.color = resources.getColor(android.R.color.white)
        paint.textSize = 40f
        // paint.textAlign = Paint.Align.CENTER
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Calculate the position of the progress thumb
        val thumbX = (width - paddingLeft - paddingRight) * progress / max + paddingLeft
        val thumbY = height / 2f

        if (progress == 100) paint.textAlign = Paint.Align.LEFT
        else paint.textAlign = Paint.Align.RIGHT

        // Draw the progress text
        val progressText = "$progress%"
        if (thumbX < 500)
            canvas.drawText(progressText, thumbX.toFloat() + 15, thumbY + 15, paint)
        else
            canvas.drawText(progressText, 400F, thumbY + 15, paint)

    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        // Disable manual control of the SeekBar
        return false
    }
}