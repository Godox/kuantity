package io.github.godox.kuantity.conductance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Conductance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Conductance.MeasureType>(symbol, Conductance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Conductance")
}
