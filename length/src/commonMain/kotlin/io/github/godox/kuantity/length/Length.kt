package io.github.godox.kuantity.length

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class Length(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<Length.MeasureType>(symbol, Length.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("Length")
}

typealias Distance = Length
