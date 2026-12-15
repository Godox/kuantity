package io.github.godox.kuantity.luminousflux

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class LuminousFlux(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<LuminousFlux.MeasureType>(symbol, LuminousFlux.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("LuminousFlux")
}
