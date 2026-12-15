package io.github.godox.kuantity.conductance

import io.github.godox.kuantity.core.Quantity

val Number.S: Quantity<Siemens> get() = Quantity(toDouble(), Siemens)
val Number.siemens: Quantity<Siemens> get() = Quantity(toDouble(), Siemens)
