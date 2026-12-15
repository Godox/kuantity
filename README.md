# measure-units

Kotlin Multiplatform library for representing measure units.

## Modules

- `:core` — abstract framework.
- `:velocity` — Velocity measure (depends on `:core`).

## Core abstractions (`io.github.godox.kuantity.core`)

- `MeasureType` — declare a dimension (e.g. Velocity).
- `UnitDeclaration<M>` — declare a unit belonging to measure `M`.
- `Quantity<U>` — a value paired with a unit (`U` is the concrete unit type).

## Velocity (`io.github.godox.kuantity.velocity`)

Only `Velocity` is implemented for now (`Speed` typealias). Units: `MetersPerSecond`, `KilometersPerHour`, `MilesPerHour`. Each measure's companion object is named `MeasureType`.

```kotlin
val v = 10.0.kmh                       // Quantity<KilometersPerHour>
val inMps: Quantity<MetersPerSecond> = v.convertTo(MetersPerSecond)
val x = MilesPerHour(5.2)               // Quantity<UnitDeclaration<...>>
```

## Serialization

`Quantity` is serializable with kotlinx.serialization via [QuantitySerializer], which writes
`value`, `unit` symbol and `measure` name, resolving the unit through [MeasureRegistry].

## Platforms

JVM, JS, Wasm, and all major Native targets.