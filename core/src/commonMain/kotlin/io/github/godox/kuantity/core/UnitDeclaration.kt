package io.github.godox.kuantity.core

abstract class UnitDeclaration<M : MeasureType>(
    val symbol: String,
    val measure: M
) {
    init {
        measure.units += this
    }

    abstract fun toBase(value: Double): Double
    abstract fun fromBase(value: Double): Double

    override fun equals(other: Any?): Boolean =
        other is UnitDeclaration<*> && symbol == other.symbol && measure == other.measure
    override fun hashCode(): Int = 31 * symbol.hashCode() + measure.hashCode()
    override fun toString(): String = symbol
}