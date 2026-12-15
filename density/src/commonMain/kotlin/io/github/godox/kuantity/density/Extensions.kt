package io.github.godox.kuantity.density

import io.github.godox.kuantity.core.Quantity

val Number.kgPerM3: Quantity<KilogramPerCubicMetre> get() = Quantity(toDouble(), KilogramPerCubicMetre)
val Number.kilogramsPerCubicMetre: Quantity<KilogramPerCubicMetre> get() = Quantity(toDouble(), KilogramPerCubicMetre)
