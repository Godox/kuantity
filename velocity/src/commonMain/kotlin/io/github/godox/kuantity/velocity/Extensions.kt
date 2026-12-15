package io.github.godox.kuantity.velocity

import io.github.godox.kuantity.core.Quantity

val Number.mps: Quantity<MetersPerSecond> get() = Quantity(toDouble(), MetersPerSecond)
val Number.kmh: Quantity<KilometersPerHour> get() = Quantity(toDouble(), KilometersPerHour)
val Number.mph: Quantity<MilesPerHour> get() = Quantity(toDouble(), MilesPerHour)

val Number.metersPerSecond: Quantity<MetersPerSecond> get() = Quantity(toDouble(), MetersPerSecond)
val Number.kilometersPerHour: Quantity<KilometersPerHour> get() = Quantity(toDouble(), KilometersPerHour)
val Number.milesPerHour: Quantity<MilesPerHour> get() = Quantity(toDouble(), MilesPerHour)