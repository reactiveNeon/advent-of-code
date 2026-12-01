package aoc

import kotlin.test.Test
import kotlin.test.assertEquals

class ParsingTest {
    @Test
    fun ints() = assertEquals(listOf(1, -2, 30), "a 1, b -2; c30".ints())

    @Test
    fun blocks() = assertEquals(
        listOf(listOf("a", "b"), listOf("c")),
        listOf("a", "b", "", "c").blocks(),
    )

    @Test
    fun lcmWorks() = assertEquals(12L, lcm(4L, 6L))
}
