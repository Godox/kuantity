package io.github.godox.kuantity.voltage

import io.github.godox.kuantity.core.Quantity

val Number.V: Quantity<Volt> get() = Quantity(toDouble(), Volt)
val Number.volts: Quantity<Volt> get() = Quantity(toDouble(), Volt)
val Number.volt: Quantity<Volt> get() = Quantity(toDouble(), Volt)
