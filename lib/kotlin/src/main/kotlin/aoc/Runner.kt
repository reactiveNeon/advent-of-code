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
) {
    val input = readInput()
    val parts = listOf(1 to part1, 2 to part2)
    val selected = args.firstOrNull()?.toIntOrNull()

    for ((n, part) in parts) {
        if (selected != null && selected != n) continue
        var result: Any? = null
        val elapsed = measureTimeMillis { result = part(input) }
        println("Part $n: $result")
        System.err.println("Part $n runtime: ${elapsed}ms")
    }
}
