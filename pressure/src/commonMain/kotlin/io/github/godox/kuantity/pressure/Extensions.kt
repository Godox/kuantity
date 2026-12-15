package io.github.godox.kuantity.pressure

import io.github.godox.kuantity.core.Quantity

val Number.Pa: Quantity<Pascal> get() = Quantity(toDouble(), Pascal)
val Number.pascals: Quantity<Pascal> get() = Quantity(toDouble(), Pascal)
val Number.pascal: Quantity<Pascal> get() = Quantity(toDouble(), Pascal)
