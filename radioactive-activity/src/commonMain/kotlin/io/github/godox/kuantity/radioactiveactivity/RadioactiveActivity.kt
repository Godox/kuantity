package io.github.godox.kuantity.radioactiveactivity

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class RadioactiveActivity(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<RadioactiveActivity.MeasureType>(symbol, RadioactiveActivity.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("RadioactiveActivity")
}
