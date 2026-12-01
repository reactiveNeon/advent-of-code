package aoc

data class Point(val x: Int, val y: Int) {
    operator fun plus(o: Point) = Point(x + o.x, y + o.y)
    operator fun minus(o: Point) = Point(x - o.x, y - o.y)
    operator fun times(k: Int) = Point(x * k, y * k)

    fun neighbors4(): List<Point> = Direction.CARDINAL.map { this + it.delta }
    fun neighbors8(): List<Point> = Direction.ALL.map { this + it.delta }
}

/** Screen coordinates: x grows to the right, y grows downwards. */
enum class Direction(val delta: Point) {
    N(Point(0, -1)), E(Point(1, 0)), S(Point(0, 1)), W(Point(-1, 0)),
    NE(Point(1, -1)), SE(Point(1, 1)), SW(Point(-1, 1)), NW(Point(-1, -1));

    companion object {
        val CARDINAL = listOf(N, E, S, W)
        val ALL = entries.toList()
    }
}

/** A rectangular character grid, indexed by [Point]. */
class Grid(val rows: List<String>) {
    val height = rows.size
    val width = rows.firstOrNull()?.length ?: 0

    operator fun contains(p: Point) = p.y in 0 until height && p.x in 0 until width
    operator fun get(p: Point): Char = rows[p.y][p.x]
    fun getOrNull(p: Point): Char? = if (p in this) get(p) else null

    val points: Sequence<Point>
        get() = sequence {
            for (y in 0 until height) for (x in 0 until width) yield(Point(x, y))
        }

    fun find(c: Char): Point? = points.firstOrNull { get(it) == c }
}

fun List<String>.toGrid() = Grid(this)
