package io.github.godox.kuantity

import io.github.godox.kuantity.core.Quantity
import io.github.godox.kuantity.velocity.*
import kotlin.test.Test
import kotlin.test.assertEquals

class VelocityTest {
    @Test
    fun convertKmhToMps() {
        val v = 10.0.kmh
        val inMps: Quantity<MetersPerSecond> = v.convertTo(MetersPerSecond)
        assertEquals(2.7777777777777776, inMps.value, 1e-9)
    }

    @Test
    fun invokeFactory() {
        val v = MilesPerHour(5.2)
        assertEquals(5.2, v.value)
        assertEquals("mph", v.unit.symbol)
    }

    @Test
    fun arithmetic() {
        val a = 2.0.mps
        val b = a * 3.0
        assertEquals(6.0, b.value)
    }
}