package io.github.godox.kuantity.core

/**
 * Abstract base for declaring a measure/dimension (e.g. Velocity).
 */
abstract class MeasureType(val name: String) {
    /** Units registered for this measure. */
    val units: MutableList<UnitDeclaration<*>> = mutableListOf()

    init {
        MeasureRegistry.register(this)
    }

    override fun equals(other: Any?): Boolean = other is MeasureType && name == other.name
    override fun hashCode(): Int = name.hashCode()
    override fun toString(): String = name
}