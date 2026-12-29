package com.example.refline

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DemoModelTest {

    private val delta = 0.0001f

    @Test
    fun minimumTemperatureReturnsZero() {
        DemoModel.entries.forEach { model ->
            assertEquals(
                0f,
                model.evaluate(-30),
                delta
            )
        }
    }

    @Test
    fun maximumTemperatureReturnsOne() {
        DemoModel.entries.forEach { model ->
            assertEquals(
                1f,
                model.evaluate(60),
                delta
            )
        }
    }

    @Test
    fun valuesBelowMinimumAreClamped() {
        DemoModel.entries.forEach { model ->
            assertEquals(
                0f,
                model.evaluate(-100),
                delta
            )
        }
    }

    @Test
    fun valuesAboveMaximumAreClamped() {
        DemoModel.entries.forEach { model ->
            assertEquals(
                1f,
                model.evaluate(100),
                delta
            )
        }
    }

    @Test
    fun intermediateValuesAreWithinRange() {
        DemoModel.entries.forEach { model ->
            for (temperature in -30..60) {
                val result = model.evaluate(temperature)

                assertTrue(result in 0f..1f)
            }
        }
    }

    @Test
    fun modelsAreMonotonicallyIncreasing() {
        DemoModel.entries.forEach { model ->
            for (temperature in -30 until 60) {
                assertTrue(
                    model.evaluate(temperature + 1) >
                            model.evaluate(temperature)
                )
            }
        }
    }

    @Test
    fun modelsProduceDifferentResults() {
        val temperature = 20

        val first =
            DemoModel.MODEL_1.evaluate(temperature)

        val second =
            DemoModel.MODEL_2.evaluate(temperature)

        val third =
            DemoModel.MODEL_3.evaluate(temperature)

        assertTrue(first > second)
        assertTrue(second > third)
    }

    @Test
    fun middleTemperatureHasExpectedValues() {
        assertEquals(
            0.329877f,
            DemoModel.MODEL_1.evaluate(15),
            delta
        )

        assertEquals(
            0.217638f,
            DemoModel.MODEL_2.evaluate(15),
            delta
        )

        assertEquals(
            0.125f,
            DemoModel.MODEL_3.evaluate(15),
            delta
        )
    }
}
