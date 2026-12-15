package io.github.godox.kuantity.mass

import io.github.godox.kuantity.core.Quantity

val Number.kg: Quantity<Kilogram> get() = Quantity(toDouble(), Kilogram)
val Number.kilograms: Quantity<Kilogram> get() = Quantity(toDouble(), Kilogram)
val Number.kilogram: Quantity<Kilogram> get() = Quantity(toDouble(), Kilogram)
