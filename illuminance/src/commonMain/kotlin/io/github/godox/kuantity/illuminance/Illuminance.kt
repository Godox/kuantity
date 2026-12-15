package io.github.godox.kuantity.illuminance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Illuminance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Illuminance.MeasureType>(symbol, Illuminance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Illuminance")
}
