package io.github.godox.kuantity.magneticflux

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class MagneticFlux(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<MagneticFlux.MeasureType>(symbol, MagneticFlux.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("MagneticFlux")
}
