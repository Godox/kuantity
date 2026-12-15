package io.github.godox.kuantity.volume

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Volume(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Volume.MeasureType>(symbol, Volume.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Volume")
}
