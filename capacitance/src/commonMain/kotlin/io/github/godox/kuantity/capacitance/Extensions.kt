package io.github.godox.kuantity.capacitance

import io.github.godox.kuantity.core.Quantity

val Number.F: Quantity<Farad> get() = Quantity(toDouble(), Farad)
val Number.farads: Quantity<Farad> get() = Quantity(toDouble(), Farad)
val Number.farad: Quantity<Farad> get() = Quantity(toDouble(), Farad)
