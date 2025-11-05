plugins {
    kotlin("jvm") version "1.9.10"  // ou votre version Kotlin
    id("org.jetbrains.dokka") version "1.9.0"
}
group = "dev.mobile"
version = "1.0-SNAPSHOT"
repositories {
    mavenCentral() }
dependencies {
    testImplementation(kotlin("test")) }
tasks.test {
    useJUnitPlatform() }
// Configuration du JDK compatible (Java 17)
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}
// Configuration Dokka pour générer la documentation HTML
tasks.dokkaHtml {
    outputDirectory.set(buildDir.resolve("dokka"))
    dokkaSourceSets {
        named("main") {
            includeNonPublic.set(false)
            reportUndocumented.set(true)
            skipEmptyPackages.set(true)
            includes.from("module.md") // fichier Markdown optionnel pour intro
        }
    }
}
