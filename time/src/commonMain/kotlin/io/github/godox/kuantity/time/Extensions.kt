package io.github.godox.kuantity.time

import io.github.godox.kuantity.core.Quantity

val Number.s: Quantity<Second> get() = Quantity(toDouble(), Second)
val Number.seconds: Quantity<Second> get() = Quantity(toDouble(), Second)
val Number.second: Quantity<Second> get() = Quantity(toDouble(), Second)
