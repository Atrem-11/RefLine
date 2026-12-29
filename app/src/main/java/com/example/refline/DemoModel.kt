package com.example.refline

import kotlin.math.pow

enum class DemoModel(
    private val exponent: Double
) {

    MODEL_1(1.6),
    MODEL_2(2.2),
    MODEL_3(3.0);

    fun evaluate(temperature: Int): Float {

        val normalized =
            (temperature.coerceIn(-30, 60) + 30) / 90.0

        return normalized.pow(exponent).toFloat()
    }
}
