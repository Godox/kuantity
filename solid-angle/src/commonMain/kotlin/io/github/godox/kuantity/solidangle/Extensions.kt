package io.github.godox.kuantity.solidangle

import io.github.godox.kuantity.core.Quantity

val Number.sr: Quantity<Steradian> get() = Quantity(toDouble(), Steradian)
val Number.steradians: Quantity<Steradian> get() = Quantity(toDouble(), Steradian)
val Number.steradian: Quantity<Steradian> get() = Quantity(toDouble(), Steradian)
