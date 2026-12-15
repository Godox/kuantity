package io.github.godox.kuantity.temperature

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Temperature(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Temperature.MeasureType>(symbol, Temperature.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Temperature")
}
