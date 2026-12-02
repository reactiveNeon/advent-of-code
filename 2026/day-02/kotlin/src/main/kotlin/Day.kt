import aoc.*

const val waypoints = "roygbv"

fun distance(program: String): Int {
    val index = Array(26) { 0 }
    for((i, c) in waypoints.withIndex()) {
        index[c - 'a'] = i
    }

    var currIdx = index['r' - 'a']
    var distance = 0
    for(c in program) {
        val displacement = index[c - 'a'] - currIdx
        currIdx = index[c - 'a']
        distance += if(displacement > 0) {
            displacement
        } else {
            waypoints.length + displacement
        }
    }

    return distance
}

fun part1(input: List<String>): Int {
    return distance(input[0])
}

fun part2(input: List<String>): Int {
    val program = input[0]
    
    val weight = Array(26) { 0 }
    for((i, c) in waypoints.withIndex()) {
        weight[c - 'a'] = waypoints.length - i
    }
    weight['r' - 'a'] = 0

    val sorted = program
        .toList()
        .sortedBy { weight[it.code - 'a'.code] }
        .joinToString("")
    
    return distance(sorted)
}

fun main(args: Array<String>) = runDay(args, ::part1, ::part2)
