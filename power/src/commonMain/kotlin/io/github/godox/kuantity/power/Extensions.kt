package io.github.godox.kuantity.power

import io.github.godox.kuantity.core.Quantity

val Number.W: Quantity<Watt> get() = Quantity(toDouble(), Watt)
val Number.watts: Quantity<Watt> get() = Quantity(toDouble(), Watt)
val Number.watt: Quantity<Watt> get() = Quantity(toDouble(), Watt)
