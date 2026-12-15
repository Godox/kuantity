package io.github.godox.kuantity.amountofsubstance

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class AmountOfSubstance(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<AmountOfSubstance.MeasureType>(symbol, AmountOfSubstance.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("AmountOfSubstance")
}
