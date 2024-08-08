package com.codesroots.doctors.ui.reportsfragment

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ChartDataPointView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var value: Float = 0f
    private var label: String = ""

    fun setData(value: Float, label: String) {
        this.value = value
        this.label = label
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val paint = Paint().apply {
            color = Color.BLUE
            style = Paint.Style.FILL
        }
        val textPaint = Paint().apply {
            color = Color.BLACK
            textSize = 30f
            textAlign = Paint.Align.CENTER
        }
        // Draw value bar
        canvas.drawRect(50f, height - value, 100f, height.toFloat(), paint)
        // Draw label
        canvas.drawText(label, 75f, height - value - 10f, textPaint)
    }
}

class ChartDataAdapter(private val data: List<Pair<Float, String>>) :
    RecyclerView.Adapter<ChartDataAdapter.ChartDataViewHolder>() {

    class ChartDataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val chartDataPointView: ChartDataPointView = itemView as ChartDataPointView

        fun bind(dataPoint: Pair<Float, String>) {
            chartDataPointView.setData(dataPoint.first, dataPoint.second)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChartDataViewHolder {
        val view = ChartDataPointView(parent.context)
        return ChartDataViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChartDataViewHolder, position: Int) {
        holder.bind(data[position])
    }

    override fun getItemCount() = data.size
}

