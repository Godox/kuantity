package io.github.godox.kuantity.catalyticactivity

import io.github.godox.kuantity.core.Quantity

val Number.kat: Quantity<Katal> get() = Quantity(toDouble(), Katal)
val Number.katals: Quantity<Katal> get() = Quantity(toDouble(), Katal)
val Number.katal: Quantity<Katal> get() = Quantity(toDouble(), Katal)
