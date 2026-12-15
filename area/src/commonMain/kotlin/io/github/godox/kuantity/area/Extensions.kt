package io.github.godox.kuantity.area

import io.github.godox.kuantity.core.Quantity

val Number.squareMetres: Quantity<SquareMetre> get() = Quantity(toDouble(), SquareMetre)
val Number.squareMetre: Quantity<SquareMetre> get() = Quantity(toDouble(), SquareMetre)
val Number.squareMeters: Quantity<SquareMetre> get() = Quantity(toDouble(), SquareMetre)
val Number.squareMeter: Quantity<SquareMetre> get() = Quantity(toDouble(), SquareMetre)
