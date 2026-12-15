package io.github.godox.kuantity.absorbeddose

import io.github.godox.kuantity.core.Quantity

val Number.Gy: Quantity<Gray> get() = Quantity(toDouble(), Gray)
val Number.grays: Quantity<Gray> get() = Quantity(toDouble(), Gray)
val Number.gray: Quantity<Gray> get() = Quantity(toDouble(), Gray)
