package io.github.godox.kuantity.length

import io.github.godox.kuantity.core.Quantity

val Number.m: Quantity<Meter> get() = Quantity(toDouble(), Meter)
val Number.meters: Quantity<Meter> get() = Quantity(toDouble(), Meter)
val Number.metres: Quantity<Meter> get() = Quantity(toDouble(), Meter)
val Number.meter: Quantity<Meter> get() = Quantity(toDouble(), Meter)
val Number.metre: Quantity<Meter> get() = Quantity(toDouble(), Meter)
