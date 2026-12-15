package io.github.godox.kuantity.absorbeddose

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class AbsorbedDose(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<AbsorbedDose.MeasureType>(symbol, AbsorbedDose.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("AbsorbedDose")
}
