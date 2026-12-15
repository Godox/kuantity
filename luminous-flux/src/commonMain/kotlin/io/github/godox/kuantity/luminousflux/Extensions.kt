package io.github.godox.kuantity.luminousflux

import io.github.godox.kuantity.core.Quantity

val Number.lm: Quantity<Lumen> get() = Quantity(toDouble(), Lumen)
val Number.lumens: Quantity<Lumen> get() = Quantity(toDouble(), Lumen)
val Number.lumen: Quantity<Lumen> get() = Quantity(toDouble(), Lumen)
