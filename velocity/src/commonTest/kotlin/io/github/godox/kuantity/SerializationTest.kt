package io.github.godox.kuantity

import kotlinx.serialization.json.Json
import io.github.godox.kuantity.core.Quantity
import io.github.godox.kuantity.core.QuantitySerializer
import io.github.godox.kuantity.velocity.*
import kotlin.test.Test
import kotlin.test.assertEquals

class SerializationTest {
    @Test
    fun roundTrip() {
        val original = 10.0.kmh
        val text = Json.encodeToString(QuantitySerializer, original)
        val decoded = Json.decodeFromString(QuantitySerializer, text)
        assertEquals(original.value, decoded.value)
        assertEquals(original.unit.symbol, decoded.unit.symbol)
        assertEquals(original.unit.measure.name, decoded.unit.measure.name)
    }
}