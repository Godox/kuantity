package io.github.godox.kuantity.core

import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object QuantitySerializer : KSerializer<Quantity<*>> {
    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("io.github.godox.kuantity.core.Quantity") {
        element("value", Double.serializer().descriptor)
        element("unit", String.serializer().descriptor)
        element("measure", String.serializer().descriptor)
    }

    override fun serialize(encoder: Encoder, value: Quantity<*>) {
        val composite = encoder.beginStructure(descriptor)
        composite.encodeDoubleElement(descriptor, 0, value.value)
        composite.encodeStringElement(descriptor, 1, value.unit.symbol)
        composite.encodeStringElement(descriptor, 2, value.unit.measure.name)
        composite.endStructure(descriptor)
    }

    override fun deserialize(decoder: Decoder): Quantity<*> {
        val composite = decoder.beginStructure(descriptor)
        var value = 0.0
        var symbol = ""
        var measureName = ""
        loop@ while (true) {
            when (val index = composite.decodeElementIndex(descriptor)) {
                0 -> value = composite.decodeDoubleElement(descriptor, 0)
                1 -> symbol = composite.decodeStringElement(descriptor, 1)
                2 -> measureName = composite.decodeStringElement(descriptor, 2)
                CompositeDecoder.DECODE_DONE -> break@loop
                else -> error("Unknown index $index")
            }
        }
        composite.endStructure(descriptor)
        val measure = MeasureRegistry.get(measureName)
            ?: error("Unknown measure: $measureName")
        val unit = measure.units.firstOrNull { it.symbol == symbol }
            ?: error("Unknown unit: $symbol in $measureName")
        return Quantity(value, unit)
    }
}