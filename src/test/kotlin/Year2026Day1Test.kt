import wtf.bitshift.aoc.year2026.Day01
import kotlin.test.Test
import kotlin.test.assertEquals

class Year2026Day1Test {
    val data =
        (
            "57\n" +
                "57\n" +
                "55\n" +
                "57\n" +
                "76\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "43\n" +
                "78\n" +
                "43\n" +
                "76\n" +
                "43\n" +
                "78\n" +
                "57\n" +
                "45\n" +
                "57\n" +
                "76\n" +
                "43\n" +
                "43\n" +
                "76"
        ).split("\n")

    @Test
    fun `example for day1`() {
        assertEquals(186276, Day01.part1(data))
    }
}
