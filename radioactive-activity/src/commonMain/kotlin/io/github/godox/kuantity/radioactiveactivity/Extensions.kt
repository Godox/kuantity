package io.github.godox.kuantity.radioactiveactivity

import io.github.godox.kuantity.core.Quantity

val Number.Bq: Quantity<Becquerel> get() = Quantity(toDouble(), Becquerel)
val Number.becquerels: Quantity<Becquerel> get() = Quantity(toDouble(), Becquerel)
val Number.becquerel: Quantity<Becquerel> get() = Quantity(toDouble(), Becquerel)
