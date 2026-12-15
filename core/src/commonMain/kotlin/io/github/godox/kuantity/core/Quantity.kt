package io.github.godox.kuantity.core

import kotlinx.serialization.Serializable

@Serializable(with = QuantitySerializer::class)
data class Quantity<U : UnitDeclaration<*>>(
    val value: Double,
    val unit: U
) {
    fun <M : MeasureType, V : UnitDeclaration<M>> convertTo(target: V): Quantity<V>
            where U : UnitDeclaration<M> =
        Quantity(unit.fromBase(unit.toBase(value)), target)

    operator fun plus(other: Quantity<U>): Quantity<U> = Quantity(value + other.value, unit)
    operator fun minus(other: Quantity<U>): Quantity<U> = Quantity(value - other.value, unit)
    operator fun times(scalar: Double): Quantity<U> = Quantity(value * scalar, unit)
    operator fun div(scalar: Double): Quantity<U> = Quantity(value / scalar, unit)

    override fun toString(): String = "$value ${unit.symbol}"
}