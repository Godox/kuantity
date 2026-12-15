package io.github.godox.kuantity.voltage

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Voltage(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Voltage.MeasureType>(symbol, Voltage.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Voltage")
}
