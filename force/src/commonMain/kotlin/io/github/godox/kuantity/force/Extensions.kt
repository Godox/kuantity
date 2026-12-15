package io.github.godox.kuantity.force

import io.github.godox.kuantity.core.Quantity

val Number.N: Quantity<Newton> get() = Quantity(toDouble(), Newton)
val Number.newtons: Quantity<Newton> get() = Quantity(toDouble(), Newton)
val Number.newton: Quantity<Newton> get() = Quantity(toDouble(), Newton)
