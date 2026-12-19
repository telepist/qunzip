import org.gradle.api.initialization.resolve.RepositoriesMode

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        google()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        google()
    }
}

rootProject.name = "qunzip"

// Mosaic is built from source: our fork (libs/mosaic submodule) carries the
// `nonInteractiveAnsiLevel` API that upstream doesn't have yet. Gradle substitutes
// the `com.jakewharton.mosaic:*` dependencies with the included build's projects.
check(file("libs/mosaic/settings.gradle").exists()) {
    "libs/mosaic is missing. Run: git submodule update --init --recursive"
}
includeBuild("libs/mosaic")
