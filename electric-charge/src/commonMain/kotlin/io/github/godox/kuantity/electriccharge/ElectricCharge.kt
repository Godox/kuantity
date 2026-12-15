package io.github.godox.kuantity.electriccharge

import io.github.godox.kuantity.core.FactorUnitDeclaration
import io.github.godox.kuantity.core.MeasureType

abstract class ElectricCharge(
    symbol: String,
    factorToBase: Double = 1.0
) : FactorUnitDeclaration<ElectricCharge.MeasureType>(symbol, ElectricCharge.MeasureType, factorToBase) {
    companion object MeasureType : MeasureType("ElectricCharge")
}
