pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ismagi-kotlin-tp"

// TP04 à TP14 : application Android (Kotlin + vues XML)
include(":app")
// TP01 à TP03 : programmes console Kotlin/JVM
include(":console")
