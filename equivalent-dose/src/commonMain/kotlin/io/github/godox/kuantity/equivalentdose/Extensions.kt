package io.github.godox.kuantity.equivalentdose

import io.github.godox.kuantity.core.Quantity

val Number.Sv: Quantity<Sievert> get() = Quantity(toDouble(), Sievert)
val Number.sieverts: Quantity<Sievert> get() = Quantity(toDouble(), Sievert)
val Number.sievert: Quantity<Sievert> get() = Quantity(toDouble(), Sievert)
