pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "measure-units"

include(":core")
include(":velocity")
include(":length")
include(":mass")
include(":time")
include(":electric-current")
include(":temperature")
include(":amount-of-substance")
include(":luminous-intensity")
