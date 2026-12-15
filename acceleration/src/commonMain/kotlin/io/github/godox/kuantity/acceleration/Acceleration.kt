package io.github.godox.kuantity.acceleration

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Acceleration(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Acceleration.MeasureType>(symbol, Acceleration.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Acceleration")
}
