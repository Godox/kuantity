package io.github.godox.kuantity.electriccurrent

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class ElectricCurrent(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<ElectricCurrent.MeasureType>(symbol, ElectricCurrent.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("ElectricCurrent")
}
