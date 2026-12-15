package io.github.godox.kuantity.magneticfluxdensity

import io.github.godox.kuantity.core.Quantity

val Number.T: Quantity<Tesla> get() = Quantity(toDouble(), Tesla)
val Number.teslas: Quantity<Tesla> get() = Quantity(toDouble(), Tesla)
val Number.tesla: Quantity<Tesla> get() = Quantity(toDouble(), Tesla)
