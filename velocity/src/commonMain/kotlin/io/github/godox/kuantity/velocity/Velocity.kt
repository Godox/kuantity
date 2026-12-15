package io.github.godox.kuantity.velocity

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Velocity(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Velocity.MeasureType>(symbol, Velocity.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Velocity")
}

typealias Speed = Velocity