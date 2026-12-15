package io.github.godox.kuantity.power

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Power(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Power.MeasureType>(symbol, Power.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Power")
}
