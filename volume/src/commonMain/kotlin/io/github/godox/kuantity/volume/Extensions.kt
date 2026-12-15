package io.github.godox.kuantity.volume

import io.github.godox.kuantity.core.Quantity

val Number.cubicMetres: Quantity<CubicMetre> get() = Quantity(toDouble(), CubicMetre)
val Number.cubicMetre: Quantity<CubicMetre> get() = Quantity(toDouble(), CubicMetre)
val Number.cubicMeters: Quantity<CubicMetre> get() = Quantity(toDouble(), CubicMetre)
val Number.cubicMeter: Quantity<CubicMetre> get() = Quantity(toDouble(), CubicMetre)
