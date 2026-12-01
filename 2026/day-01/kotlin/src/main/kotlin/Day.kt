import aoc.*

fun part1Naive(nums: List<Int>) = nums
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedByDescending { it.value }
    .take(3)
    .map { it.key }
    .fold(1) { acc, num -> acc * num }

fun part2Naive(nums: List<Int>) = nums
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedByDescending { it.value }
    .takeLast(3)
    .map { it.key }
    .fold(1) { acc, num -> acc * num }

fun part1(input: List<String>): Any = part1Naive(input.map { it.toInt() })

fun part2(input: List<String>): Any = part2Naive(input.map { it.toInt() })

fun main(args: Array<String>) = runDay(args, ::part1, ::part2)
