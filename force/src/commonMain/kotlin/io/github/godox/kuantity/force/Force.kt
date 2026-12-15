package io.github.godox.kuantity.force

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Force(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Force.MeasureType>(symbol, Force.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Force")
}
