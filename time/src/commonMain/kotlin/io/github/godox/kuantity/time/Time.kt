package io.github.godox.kuantity.time

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Time(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Time.MeasureType>(symbol, Time.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Time")
}
