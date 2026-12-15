package io.github.godox.kuantity.pressure

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Pressure(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Pressure.MeasureType>(symbol, Pressure.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Pressure")
}
