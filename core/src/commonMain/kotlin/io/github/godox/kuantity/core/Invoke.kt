package io.github.godox.kuantity.core

operator fun <M : MeasureType> UnitDeclaration<M>.invoke(value: Number): Quantity<UnitDeclaration<M>> =
    Quantity(value.toDouble(), this)