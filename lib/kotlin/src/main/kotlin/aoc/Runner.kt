package aoc

import java.io.File
import kotlin.system.measureTimeMillis

fun readInput(path: String = "inputs/input.txt"): List<String> = File(path).readLines()

fun readText(path: String = "inputs/input.txt"): String = File(path).readText().trimEnd('\n')

/**
 * Runs the given parts against `inputs/input.txt`, printing each answer to
 * stdout and the runtime to stderr.
 *
 * `args[0]` optionally selects a single part ("1" or "2"); otherwise both run.
 */
fun runDay(
    args: Array<String>,
    part1: (List<String>) -> Any?,
    part2: (List<String>) -> Any?,
) = runDay(args, mapOf(DEFAULT to part1), mapOf(DEFAULT to part2))

private const val DEFAULT = "default"

/**
 * Like the two-function overload, but each part can have several named
 * approaches. Every approach is timed, and a warning is printed to stderr if
 * the approaches for a part produce different answers.
 *
 * ```
 * runDay(args,
 *     part1 = mapOf("brute" to ::part1Brute, "fast" to ::part1Fast),
 *     part2 = mapOf("default" to ::part2))
 * ```
 */
fun runDay(
    args: Array<String>,
    part1: Map<String, (List<String>) -> Any?>,
    part2: Map<String, (List<String>) -> Any?>,
) {
    val input = readInput()
    val selected = args.firstOrNull()?.toIntOrNull()

    for ((n, approaches) in listOf(1 to part1, 2 to part2)) {
        if (selected != null && selected != n) continue

        val results = approaches.map { (name, solve) ->
            var result: Any? = null
            val elapsed = measureTimeMillis { result = solve(input) }
            val label = if (approaches.size == 1 && name == DEFAULT) "" else " [$name]"
            println("Part $n$label: $result")
            System.err.println("Part $n$label runtime: ${elapsed}ms")
            name to result
        }

        if (results.map { it.second }.distinct().size > 1) {
            System.err.println("WARNING: Part $n approaches disagree: $results")
        }
    }
}
