plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.0.21"
    id("org.jetbrains.intellij.platform") version "2.0.1"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.insert-koin:koin-core:3.4.1")
}

// Correct IntelliJ Platform 2.x configuration
intellij {
    // Target IntelliJ IDEA Ultimate 2025.2.3
    version.set("2025.2.3")
    type.set("IU") // Ultimate Edition

    // Include bundled plugins
    plugins.set(listOf("java"))

    // Plugin metadata
    pluginName.set("Generator Plugin")

}

tasks {
    runIde {
        // Gradle will automatically download Ultimate IDE
        jvmArgs = listOf("-Xms1g", "-Xmx4g")
    }

    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }

    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "17"
    }
}
