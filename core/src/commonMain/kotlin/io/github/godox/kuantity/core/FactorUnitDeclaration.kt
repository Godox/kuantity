package io.github.godox.kuantity.core

abstract class FactorUnitDeclaration<M : MeasureType>(
    symbol: String,
    measure: M,
    private val factorToBase: Double
) : UnitDeclaration<M>(symbol, measure) {
    override fun toBase(value: Double): Double = value * factorToBase
    override fun fromBase(value: Double): Double = value / factorToBase
}
