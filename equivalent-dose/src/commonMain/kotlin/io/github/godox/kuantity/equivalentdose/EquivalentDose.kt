package io.github.godox.kuantity.equivalentdose

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class EquivalentDose(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<EquivalentDose.MeasureType>(symbol, EquivalentDose.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("EquivalentDose")
}
