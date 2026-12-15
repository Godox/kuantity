package io.github.godox.kuantity.luminousintensity

import io.github.godox.kuantity.core.Quantity

val Number.cd: Quantity<Candela> get() = Quantity(toDouble(), Candela)
val Number.candelas: Quantity<Candela> get() = Quantity(toDouble(), Candela)
val Number.candela: Quantity<Candela> get() = Quantity(toDouble(), Candela)
