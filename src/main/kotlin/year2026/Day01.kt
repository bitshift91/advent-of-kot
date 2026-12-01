package wtf.bitshift.aoc.year2026

import wtf.bitshift.aoc.Counter
import wtf.bitshift.aoc.readInput

private fun part1(inputs: List<String>): Long{
    val c = Counter(inputs)
    return c.mostCommonKeys(3).map{it.toLong()}.reduce{a,b->a*b}
}

private fun part2(inputs: List<String>): Long{
    val c = Counter(inputs)
    return c.leastCommonKeys(3).map{it.toLong()}.reduce{a,b->a*b}
}

fun day1() {
    val inputs = readInput("day1")

    val p1 = part1(inputs)
    val p2 = part2(inputs)

    println("Part1: ${p1}")
    println("Part2: ${p2}")
}
