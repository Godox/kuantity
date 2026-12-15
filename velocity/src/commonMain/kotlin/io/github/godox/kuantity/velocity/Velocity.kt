package io.github.godox.kuantity.velocity

import io.github.godox.kuantity.core.MeasureType
import io.github.godox.kuantity.core.UnitDeclaration

abstract class Velocity(
    symbol: String,
    private val factorToBase: Double = 1.0
) : UnitDeclaration<Velocity.MeasureType>(symbol, Velocity.MeasureType) {
    override fun toBase(value: Double): Double = value * factorToBase
    override fun fromBase(value: Double): Double = value / factorToBase

    companion object MeasureType : MeasureType("Velocity")
}

typealias Speed = Velocity