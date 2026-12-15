package io.github.godox.kuantity.frequency

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Frequency(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Frequency.MeasureType>(symbol, Frequency.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Frequency")
}
