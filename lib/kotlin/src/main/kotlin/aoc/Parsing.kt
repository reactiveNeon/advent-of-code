package aoc

private val intRegex = Regex("-?\\d+")

/** All (possibly negative) integers found in the string. */
fun String.ints(): List<Int> = intRegex.findAll(this).map { it.value.toInt() }.toList()

/** All (possibly negative) longs found in the string. */
fun String.longs(): List<Long> = intRegex.findAll(this).map { it.value.toLong() }.toList()

/** Splits lines into groups separated by blank lines. */
fun List<String>.blocks(): List<List<String>> {
    val result = mutableListOf<MutableList<String>>()
    var current = mutableListOf<String>()
    for (line in this) {
        if (line.isBlank()) {
            if (current.isNotEmpty()) result += current
            current = mutableListOf()
        } else {
            current += line
        }
    }
    if (current.isNotEmpty()) result += current
    return result
}

fun <T> List<List<T>>.transpose(): List<List<T>> =
    if (isEmpty()) this else first().indices.map { c -> map { it[c] } }

fun gcd(a: Long, b: Long): Long = if (b == 0L) a else gcd(b, a % b)

fun lcm(a: Long, b: Long): Long = a / gcd(a, b) * b
