import wtf.bitshift.aoc.year2026.Day02
import kotlin.test.Test
import kotlin.test.assertEquals

class Year2026Day2Part1Test {
    @Test
    fun `example 1 distance`() {
        val dist = Day02.part1(listOf("obbvb"))
        assertEquals(16, dist)
    }

    @Test
    fun `example 2 distance`() {
        val dist = Day02.part1(listOf("roygbv"))
        assertEquals(11, dist)
    }

    @Test
    fun `example 3 distance`() {
        val dist = Day02.part1(listOf("vbgyor"))
        assertEquals(30, dist)
    }

    @Test
    fun `example 4 distance`() {
        val dist = Day02.part1(listOf("vvvvvv"))
        assertEquals(35, dist)
    }
}

class Year2026Day2Part2Test {
    @Test
    fun `example 1 distance`() {
        val dist = Day02.part2(listOf("rybryb"))
        assertEquals(32, dist)
    }

    @Test
    fun `example 2 distance`() {
        val dist = Day02.part2(listOf("vrvbvg"))
        assertEquals(33, dist)
    }

    @Test
    fun `example 3 distance`() {
        val dist = Day02.part2(listOf("groovyyoyo"))
        assertEquals(55, dist)
    }

    @Test
    fun `example 4 distance`() {
        val dist = Day02.part2(listOf("roygbvroygbvroygbv"))
        assertEquals(103, dist)
    }
}
