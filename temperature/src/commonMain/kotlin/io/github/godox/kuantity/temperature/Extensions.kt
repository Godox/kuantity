package io.github.godox.kuantity.temperature

import io.github.godox.kuantity.core.Quantity

val Number.K: Quantity<Kelvin> get() = Quantity(toDouble(), Kelvin)
val Number.kelvin: Quantity<Kelvin> get() = Quantity(toDouble(), Kelvin)
val Number.kelvins: Quantity<Kelvin> get() = Quantity(toDouble(), Kelvin)
