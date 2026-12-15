package io.github.godox.kuantity.frequency

import io.github.godox.kuantity.core.Quantity

val Number.Hz: Quantity<Hertz> get() = Quantity(toDouble(), Hertz)
val Number.hertz: Quantity<Hertz> get() = Quantity(toDouble(), Hertz)
