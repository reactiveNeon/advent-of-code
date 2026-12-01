import org.gradle.api.plugins.JavaApplication

plugins {
    kotlin("jvm") version "2.2.21" apply false
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")

    repositories {
        mavenCentral()
    }

    dependencies {
        "testImplementation"(kotlin("test"))
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        testLogging {
            events("passed", "failed", "skipped")
            showStandardStreams = true
        }
    }

    // Every project except the shared library is a runnable day.
    if (path != ":aoc-lib") {
        apply(plugin = "application")
        dependencies {
            "implementation"(project(":aoc-lib"))
        }
        extensions.configure<JavaApplication> {
            mainClass.set("DayKt")
        }
    }
}
