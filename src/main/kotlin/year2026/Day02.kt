package wtf.bitshift.aoc.year2026

import wtf.bitshift.aoc.Day

object Day02 : Day {
    override val year = 2026
    override val day = 2

    private val WAYPOINTS = listOf("r", "o", "y", "g", "b", "v")

    private fun getDistance(
        waypoint1: String,
        waypoint2: String,
    ): Int {
        /**
         * Returns the distance between two waypoints
         */
        val curPos = WAYPOINTS.indexOf(waypoint1)
        var targetPos = WAYPOINTS.indexOf(waypoint2)

        if (curPos == targetPos) {
            return 6
        }

        if (targetPos < curPos) {
            // 5 -> 4 is 5 steps
            targetPos += 6 // carryover the list
        }
        return targetPos - curPos
    }

    fun runProgram(program: String): Long {
        var curPosition = "r"
        var totalDistance: Long = 0
        for (c in program) {
            val target = c.toString()
            val dist = getDistance(curPosition, target)
            // println("At ${curPosition} traveling to ${target}. Distance is ${dist}")
            totalDistance += dist
            curPosition = target
        }
        return totalDistance
    }

    override fun part1(inputs: List<String>): Long {
        /**
         * Idea: Just parse the commands and sum up the distance
         */
        return runProgram(inputs[0])
    }

    fun rearrange(data: String): String {
        /**
         * Rearrange the program. Optimal longest distances would be
         * r -> v -> b -> g -> y -> o
         * So just "sort" in this order
         * To not be arsed to implement a custom ordering, replace the chars with nums
         * And use kotlins sort, as that can also sort numbers in strings
         */
        var new = data.replace('r', '6')
        new = new.replace('o', '1')
        new = new.replace('y', '2')
        new = new.replace('g', '3')
        new = new.replace('b', '4')
        new = new.replace('v', '5')

        // Now sort
        var sorted = new.toList().sortedDescending().joinToString("")
        // transform back
        sorted = sorted.replace('6', 'r')
        sorted = sorted.replace('1', 'o')
        sorted = sorted.replace('2', 'y')
        sorted = sorted.replace('3', 'g')
        sorted = sorted.replace('4', 'b')
        sorted = sorted.replace('5', 'v')
        return sorted
    }

    override fun part2(inputs: List<String>): Long {
        /**
         * Idea: See rearrange function
         */
        return runProgram(rearrange(inputs[0]))
    }
}
