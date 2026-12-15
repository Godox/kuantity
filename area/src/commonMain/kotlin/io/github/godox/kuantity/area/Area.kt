package io.github.godox.kuantity.area

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Area(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Area.MeasureType>(symbol, Area.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Area")
}

typealias Surface = Area
