package io.github.godox.kuantity.capacitance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Capacitance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Capacitance.MeasureType>(symbol, Capacitance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Capacitance")
}
