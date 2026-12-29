package com.example.refline

import android.content.Context
import android.graphics.Canvas
import android.graphics.DashPathEffect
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

    private val curvePath = Path()
    private val fillPath = Path()

    private val markerEffect = DashPathEffect(
        floatArrayOf(dp(5f), dp(4f)),
        0f
    )

    private val chartColor = ContextCompat.getColor(
        context,
        R.color.ref_chart_line
    )

    private val textColor = ContextCompat.getColor(
        context,
        R.color.ref_chart_axis
    )

    private val gridColor = ContextCompat.getColor(
        context,
        R.color.ref_chart_grid
    )

    private val fillColor = ContextCompat.getColor(
        context,
        R.color.ref_chart_fill
    )

    private val surfaceColor = ContextCompat.getColor(
        context,
        R.color.ref_surface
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
        val top = dp(22f)
        val right = width.toFloat() - dp(22f)
        val bottom = height.toFloat() - dp(42f)

        val chartWidth = right - left
        val chartHeight = bottom - top

        if (chartWidth <= 0 || chartHeight <= 0) return

        fun xFor(value: Int): Float =
            left + (value + 30) / 90f * chartWidth

        fun yFor(value: Int): Float =
            bottom - model.evaluate(value) * chartHeight

        // Build curve

        curvePath.reset()

        for (value in -30..60) {

            val x = xFor(value)
            val y = yFor(value)

            if (value == -30) {
                curvePath.moveTo(x, y)
            } else {
                curvePath.lineTo(x, y)
            }
        }

        // Fill area under the curve

        fillPath.set(curvePath)
        fillPath.lineTo(right, bottom)
        fillPath.lineTo(left, bottom)
        fillPath.close()

        paint.pathEffect = null
        paint.style = Paint.Style.FILL
        paint.color = fillColor

        canvas.drawPath(fillPath, paint)

        // Horizontal coordinate grid

        paint.color = gridColor
        paint.strokeWidth = dp(1f)
        paint.style = Paint.Style.STROKE

        for (i in 0..4) {

            val y = top + chartHeight * i / 4f

            canvas.drawLine(
                left,
                y,
                right,
                y,
                paint
            )
        }

        // Vertical coordinate grid

        for (value in -30..60 step 30) {

            val x = xFor(value)

            canvas.drawLine(
                x,
                top,
                x,
                bottom,
                paint
            )
        }

        // Coordinate axes

        paint.color = textColor
        paint.strokeWidth = dp(1.5f)

        canvas.drawLine(
            left,
            top,
            left,
            bottom,
            paint
        )

        canvas.drawLine(
            left,
            bottom,
            right,
            bottom,
            paint
        )

        // Illustrative curve

        paint.color = chartColor
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = dp(3f)
        paint.strokeCap = Paint.Cap.ROUND
        paint.strokeJoin = Paint.Join.ROUND

        canvas.drawPath(curvePath, paint)

        // Current temperature position

        val markerX = xFor(temperature)
        val markerY = yFor(temperature)

        // Dashed guide line

        paint.strokeWidth = dp(1.5f)
        paint.pathEffect = markerEffect

        canvas.drawLine(
            markerX,
            markerY,
            markerX,
            bottom,
            paint
        )

        paint.pathEffect = null

        // Marker background

        paint.style = Paint.Style.FILL
        paint.color = surfaceColor

        canvas.drawCircle(
            markerX,
            markerY,
            dp(6f),
            paint
        )

        // Marker outline

        paint.color = chartColor
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = dp(2.5f)

        canvas.drawCircle(
            markerX,
            markerY,
            dp(6f),
            paint
        )

        // Axis labels

        paint.style = Paint.Style.FILL
        paint.color = textColor
        paint.textSize = dp(12f)
        paint.textAlign = Paint.Align.CENTER

        for (value in -30..60 step 30) {

            canvas.drawText(
                value.toString(),
                xFor(value),
                bottom + dp(18f),
                paint
            )
        }

        paint.textAlign = Paint.Align.LEFT

        canvas.drawText(
            "P*",
            dp(5f),
            top - dp(5f),
            paint
        )

        paint.textAlign = Paint.Align.RIGHT

        canvas.drawText(
            "T, °C",
            right,
            height - dp(4f),
            paint
        )
    }
}
