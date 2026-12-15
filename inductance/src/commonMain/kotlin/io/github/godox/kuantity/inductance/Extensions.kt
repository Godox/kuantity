package io.github.godox.kuantity.inductance

import io.github.godox.kuantity.core.Quantity

val Number.H: Quantity<Henry> get() = Quantity(toDouble(), Henry)
val Number.henries: Quantity<Henry> get() = Quantity(toDouble(), Henry)
val Number.henry: Quantity<Henry> get() = Quantity(toDouble(), Henry)
