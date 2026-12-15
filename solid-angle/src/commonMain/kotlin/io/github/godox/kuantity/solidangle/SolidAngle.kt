package io.github.godox.kuantity.solidangle

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class SolidAngle(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<SolidAngle.MeasureType>(symbol, SolidAngle.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("SolidAngle")
}
