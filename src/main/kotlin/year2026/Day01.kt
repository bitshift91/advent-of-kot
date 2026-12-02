package wtf.bitshift.aoc.year2026

import wtf.bitshift.aoc.Counter
import wtf.bitshift.aoc.Day

object Day01 : Day {
    override val year = 2026
    override val day = 1

    override fun part1(inputs: List<String>): Long {
        val c = Counter(inputs)
        return c.mostCommonKeys(3).map { it.toLong() }.reduce { a, b -> a * b }
    }

    override fun part2(inputs: List<String>): Long {
        val c = Counter(inputs)
        return c.leastCommonKeys(3).map { it.toLong() }.reduce { a, b -> a * b }
    }
}
