package io.github.godox.kuantity.magneticflux

import io.github.godox.kuantity.core.Quantity

val Number.Wb: Quantity<Weber> get() = Quantity(toDouble(), Weber)
val Number.webers: Quantity<Weber> get() = Quantity(toDouble(), Weber)
val Number.weber: Quantity<Weber> get() = Quantity(toDouble(), Weber)
