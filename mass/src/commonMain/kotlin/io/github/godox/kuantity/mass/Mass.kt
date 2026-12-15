package io.github.godox.kuantity.mass

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Mass(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Mass.MeasureType>(symbol, Mass.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Mass")
}
