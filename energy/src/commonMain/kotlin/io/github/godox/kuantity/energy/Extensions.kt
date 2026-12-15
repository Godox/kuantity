package io.github.godox.kuantity.energy

import io.github.godox.kuantity.core.Quantity

val Number.J: Quantity<Joule> get() = Quantity(toDouble(), Joule)
val Number.joules: Quantity<Joule> get() = Quantity(toDouble(), Joule)
val Number.joule: Quantity<Joule> get() = Quantity(toDouble(), Joule)
