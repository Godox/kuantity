package io.github.godox.kuantity.planeangle

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class PlaneAngle(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<PlaneAngle.MeasureType>(symbol, PlaneAngle.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("PlaneAngle")
}
