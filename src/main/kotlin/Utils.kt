package wtf.bitshift.aoc

import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

interface Day {
    val year: Int
    val day: Int

    fun part1(inputs: List<String>): Long

    fun part2(inputs: List<String>): Long

    fun run() {
        val inputs = readInput("${year}_$day")
        println("$year.$day Part 1: ${part1(inputs)}")
        println("$year.$day Part 2: ${part2(inputs)}")
    }
}

/**
 * Barebones implementation of collections.Counter from python
 */
class Counter<T>(
    items: Collection<T>,
) {
    private val counts: MutableList<Pair<T, Int>> = mutableListOf()

    init {
        val countMap: MutableMap<T, Int> = mutableMapOf()
        for (item in items) {
            countMap[item] = countMap.getOrDefault(item, 0) + 1
        }

        for ((key, value) in countMap.entries) {
            counts.add(Pair(key, value)) // key -> count pairs
        }
    }

    fun mostCommonKeys(num: Int): List<T> {
        val sorted = counts.sortedByDescending { p -> p.second }
        val out: MutableList<T> = mutableListOf()
        for (i in 0..<num) {
            out.add(sorted[i].first)
        }
        return out
    }

    fun leastCommonKeys(num: Int): List<T> {
        val sorted = counts.sortedBy { p -> p.second }
        val out: MutableList<T> = mutableListOf()
        for (i in 0..<num) {
            out.add(sorted[i].first)
        }
        return out
    }
}

/**
 * Reads lines from the given input file.
 */
fun readInput(name: String) = Path("inputs/$name").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() =
    BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
        .toString(16)
        .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
