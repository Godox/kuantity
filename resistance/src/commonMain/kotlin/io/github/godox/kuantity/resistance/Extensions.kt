package io.github.godox.kuantity.resistance

import io.github.godox.kuantity.core.Quantity

val Number.ohms: Quantity<Ohm> get() = Quantity(toDouble(), Ohm)
val Number.ohm: Quantity<Ohm> get() = Quantity(toDouble(), Ohm)
