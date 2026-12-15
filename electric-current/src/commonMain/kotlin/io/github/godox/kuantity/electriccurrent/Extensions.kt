package io.github.godox.kuantity.electriccurrent

import io.github.godox.kuantity.core.Quantity

val Number.A: Quantity<Ampere> get() = Quantity(toDouble(), Ampere)
val Number.amperes: Quantity<Ampere> get() = Quantity(toDouble(), Ampere)
val Number.ampere: Quantity<Ampere> get() = Quantity(toDouble(), Ampere)
val Number.amps: Quantity<Ampere> get() = Quantity(toDouble(), Ampere)
