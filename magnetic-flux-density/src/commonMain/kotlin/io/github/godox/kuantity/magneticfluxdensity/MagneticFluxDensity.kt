package io.github.godox.kuantity.magneticfluxdensity

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class MagneticFluxDensity(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<MagneticFluxDensity.MeasureType>(symbol, MagneticFluxDensity.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("MagneticFluxDensity")
}
