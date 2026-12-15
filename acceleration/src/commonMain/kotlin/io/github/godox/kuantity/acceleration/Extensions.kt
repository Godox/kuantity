package io.github.godox.kuantity.acceleration

import io.github.godox.kuantity.core.Quantity

val Number.mps2: Quantity<MetrePerSecondSquared> get() = Quantity(toDouble(), MetrePerSecondSquared)
val Number.metersPerSecondSquared: Quantity<MetrePerSecondSquared> get() = Quantity(toDouble(), MetrePerSecondSquared)
