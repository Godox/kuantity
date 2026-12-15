package io.github.godox.kuantity.resistance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Resistance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Resistance.MeasureType>(symbol, Resistance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Resistance")
}
