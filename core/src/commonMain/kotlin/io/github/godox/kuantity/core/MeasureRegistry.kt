package io.github.godox.kuantity.core

/**
 * Global registry of declared measures, used for deserialization of [Quantity].
 */
object MeasureRegistry {
    private val measures = mutableMapOf<String, MeasureType>()

    fun register(measure: MeasureType) {
        measures[measure.name] = measure
    }

    fun get(name: String): MeasureType? = measures[name]

    fun all(): Map<String, MeasureType> = measures.toMap()
}