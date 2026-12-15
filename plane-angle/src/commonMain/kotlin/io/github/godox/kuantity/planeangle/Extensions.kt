package io.github.godox.kuantity.planeangle

import io.github.godox.kuantity.core.Quantity

val Number.rad: Quantity<Radian> get() = Quantity(toDouble(), Radian)
val Number.radians: Quantity<Radian> get() = Quantity(toDouble(), Radian)
val Number.radian: Quantity<Radian> get() = Quantity(toDouble(), Radian)
