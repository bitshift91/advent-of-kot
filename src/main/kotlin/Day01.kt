package wtf.bitshift.aoc.year2026

import wtf.bitshift.aoc.Counter
import wtf.bitshift.aoc.readInput


fun day1() {
    val testInput = readInput("day1")

    val c = Counter(testInput)
    val part1 = c.most_common_keys(3).map { elem -> elem.toInt() }.foldRight(1, {a, b->a*b})
    val part2 = c.least_common_keys(3).map { elem -> elem.toInt() }.foldRight(1, {a, b->a*b})

    println("Part1: ${part1}")
    println("Part2: ${part2}")
    }
