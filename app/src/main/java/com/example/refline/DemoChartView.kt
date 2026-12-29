package com.example.refline

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat

class DemoChartView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private val chartColor = ContextCompat.getColor(
        context, R.color.ref_primary
    )

    private val textColor = ContextCompat.getColor(
        context, R.color.ref_text_secondary
    )

    private val gridColor = ContextCompat.getColor(
        context, R.color.ref_border
    )

    private var temperature = 20
    private var model = DemoModel.MODEL_1

    private fun dp(value: Float): Float =
        value * resources.displayMetrics.density

    fun updateChart(
        temperature: Int,
        model: DemoModel
    ) {
        this.temperature = temperature.coerceIn(-30, 60)
        this.model = model
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val left = dp(34f)
        val top = dp(20f)
        val right = width.toFloat() - dp(22f)
        val bottom = height.toFloat() - dp(38f)

        val chartWidth = right - left
        val chartHeight = bottom - top

        if (chartWidth <= 0 || chartHeight <= 0) return

        // Coordinate grid
        paint.color = gridColor
        paint.strokeWidth = dp(1f)
        paint.style = Paint.Style.STROKE

        for (i in 0..4) {
            val y = top + chartHeight * i / 4f

            canvas.drawLine(
                left, y, right, y, paint
            )
        }

        // Coordinate axes
        paint.color = textColor
        paint.strokeWidth = dp(1.5f)

        canvas.drawLine(left, top, left, bottom, paint)
        canvas.drawLine(left, bottom, right, bottom, paint)

        // Axis labels
        paint.style = Paint.Style.FILL
        paint.textSize = dp(12f)
        paint.textAlign = Paint.Align.CENTER

        listOf(-30, 0, 30, 60).forEach { value ->

            val x = left +
                    (value + 30) / 90f * chartWidth

            canvas.drawText(
                value.toString(),
                x,
                bottom + dp(18f),
                paint
            )
        }

        paint.textAlign = Paint.Align.LEFT

        canvas.drawText(
            "P*", dp(5f), top, paint
        )

        paint.textAlign = Paint.Align.RIGHT

        canvas.drawText(
            "T, °C",
            right,
            height - dp(4f),
            paint
        )

        // Illustrative curve
        val path = Path()

        for (value in -30..60) {

            val x = left +
                    (value + 30) / 90f * chartWidth

            val y = bottom -
                    model.evaluate(value) * chartHeight

            if (value == -30) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        paint.color = chartColor
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = dp(3f)

        canvas.drawPath(path, paint)

        // Current temperature marker
        val markerX = left +
                (temperature + 30) / 90f * chartWidth

        val markerY = bottom -
                model.evaluate(temperature) * chartHeight

        paint.strokeWidth = dp(1f)

        canvas.drawLine(
            markerX, markerY,
            markerX, bottom,
            paint
        )

        paint.style = Paint.Style.FILL

        canvas.drawCircle(
            markerX,
            markerY,
            dp(5f),
            paint
        )
    }
}
