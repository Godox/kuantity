package io.github.godox.kuantity.density

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Density(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Density.MeasureType>(symbol, Density.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Density")
}
