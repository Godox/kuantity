package io.github.godox.kuantity.luminousintensity

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class LuminousIntensity(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<LuminousIntensity.MeasureType>(symbol, LuminousIntensity.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("LuminousIntensity")
}
