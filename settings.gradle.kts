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
include(":frequency")
include(":electric-charge")
include(":voltage")
include(":resistance")
include(":conductance")
include(":capacitance")
include(":magnetic-flux")
include(":magnetic-flux-density")
include(":inductance")
include(":luminous-flux")
include(":illuminance")
include(":radioactive-activity")
include(":absorbed-dose")
include(":equivalent-dose")
include(":catalytic-activity")
include(":plane-angle")
include(":solid-angle")
include(":area")
include(":volume")
include(":acceleration")
include(":density")
include(":force")
include(":pressure")
include(":energy")
include(":power")
