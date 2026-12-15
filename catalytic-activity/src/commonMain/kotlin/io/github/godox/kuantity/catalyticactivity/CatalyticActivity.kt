package io.github.godox.kuantity.catalyticactivity

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class CatalyticActivity(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<CatalyticActivity.MeasureType>(symbol, CatalyticActivity.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("CatalyticActivity")
}
