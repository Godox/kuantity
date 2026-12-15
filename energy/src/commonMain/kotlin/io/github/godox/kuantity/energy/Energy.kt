package io.github.godox.kuantity.energy

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Energy(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Energy.MeasureType>(symbol, Energy.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Energy")
}

typealias Work = Energy
