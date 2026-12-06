package com.e1rm.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class OneRepMaxCalculatorTest {

    @Test
    fun singleAtRpe10_isTheMax() {
        assertEquals(200.0, OneRepMaxCalculator.calculateOneRepMax(200.0, 1, 10.0)!!, 0.01)
    }

    @Test
    fun fiveRepsAtRpe8_usesTheChart() {
        // RPE 8 x5 = 81.1% of 1RM, so 100 kg -> 123.3 kg
        assertEquals(100.0 / 0.811, OneRepMaxCalculator.calculateOneRepMax(100.0, 5, 8.0)!!, 0.01)
    }

    @Test
    fun repsOutsideTheChart_giveNoResult() {
        assertNull(OneRepMaxCalculator.calculateOneRepMax(100.0, 11, 8.0))
    }

    @Test
    fun weightForReps_isTheInverse() {
        val max = OneRepMaxCalculator.calculateOneRepMax(140.0, 3, 9.0)!!
        assertEquals(140.0, OneRepMaxCalculator.calculateWeightForReps(max, 3, 9.0)!!, 0.01)
    }
}
