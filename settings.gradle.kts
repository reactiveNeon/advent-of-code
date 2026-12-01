rootProject.name = "advent-of-code"

// Shared Kotlin helpers used by every day.
include(":aoc-lib")
project(":aoc-lib").projectDir = file("lib/kotlin")

// Auto-discover every <year>/<day>/kotlin directory that has a build.gradle.kts,
// e.g. 2026/day-01/kotlin -> project ":y2026-day-01".
rootDir.listFiles { f -> f.isDirectory && f.name.matches(Regex("\\d{4}")) }
    .orEmpty()
    .sortedBy { it.name }
    .forEach { year ->
        year.listFiles { f -> f.isDirectory && f.name.startsWith("day-") }
            .orEmpty()
            .sortedBy { it.name }
            .forEach { day ->
                val dir = File(day, "kotlin")
                if (File(dir, "build.gradle.kts").exists()) {
                    val name = "y${year.name}-${day.name}"
                    include(":$name")
                    project(":$name").projectDir = dir
                }
            }
    }
