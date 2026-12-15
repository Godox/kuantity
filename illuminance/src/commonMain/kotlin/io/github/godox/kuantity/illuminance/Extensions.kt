package io.github.godox.kuantity.illuminance

import io.github.godox.kuantity.core.Quantity

val Number.lx: Quantity<Lux> get() = Quantity(toDouble(), Lux)
val Number.lux: Quantity<Lux> get() = Quantity(toDouble(), Lux)
