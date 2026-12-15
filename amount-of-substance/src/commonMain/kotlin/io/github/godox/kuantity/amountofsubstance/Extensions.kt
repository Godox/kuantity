package io.github.godox.kuantity.amountofsubstance

import io.github.godox.kuantity.core.Quantity

val Number.mol: Quantity<Mole> get() = Quantity(toDouble(), Mole)
val Number.moles: Quantity<Mole> get() = Quantity(toDouble(), Mole)
val Number.mole: Quantity<Mole> get() = Quantity(toDouble(), Mole)
