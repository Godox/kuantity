package io.github.godox.kuantity.inductance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Inductance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Inductance.MeasureType>(symbol, Inductance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Inductance")
}
