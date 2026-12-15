package io.github.godox.kuantity.electriccharge

import io.github.godox.kuantity.core.Quantity

val Number.C: Quantity<Coulomb> get() = Quantity(toDouble(), Coulomb)
val Number.coulombs: Quantity<Coulomb> get() = Quantity(toDouble(), Coulomb)
val Number.coulomb: Quantity<Coulomb> get() = Quantity(toDouble(), Coulomb)
