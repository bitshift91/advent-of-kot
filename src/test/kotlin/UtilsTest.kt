import wtf.bitshift.aoc.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

class UtilsTest {
    @Test
    fun `counter three most common`() {
        val c = Counter(listOf(1, 2, 3, 4, 5, 1, 2, 1, 1, 2, 3))
        assertEquals(listOf(1, 2, 3), c.mostCommonKeys(3))
    }

    @Test
    fun `counter three least common`() {
        val c = Counter(listOf(1, 2, 3, 4, 5, 6, 1, 2, 1, 1, 2, 3))
        assertEquals(listOf(4, 5, 6), c.leastCommonKeys(3))
    }
}
