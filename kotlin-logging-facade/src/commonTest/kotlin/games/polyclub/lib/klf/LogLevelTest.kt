package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LogLevelTest {

    @Test
    fun levelsAreDeclaredFromLeastToMostSevere() {
        // Arrange
        val expected = listOf(
            LogLevel.FINEST,
            LogLevel.FINER,
            LogLevel.FINE,
            LogLevel.CONFIG,
            LogLevel.INFO,
            LogLevel.WARNING,
            LogLevel.SEVERE,
            LogLevel.CRITICAL,
            LogLevel.FATAL,
        )

        // Act
        val actual = LogLevel.values().toList()

        // Assert
        assertEquals(expected, actual)
    }

    @Test
    fun severityOrderingFollowsDeclarationOrder() {
        // Arrange
        val levels = LogLevel.values().toList()

        // Act
        val sorted = levels.sorted()

        // Assert
        assertEquals(levels, sorted)
        assertTrue(LogLevel.FINEST < LogLevel.FATAL)
    }

    @Test
    fun namesAreStable() {
        // Arrange
        val level = LogLevel.CRITICAL

        // Act
        val resolved = LogLevel.valueOf("CRITICAL")

        // Assert
        assertEquals(level, resolved)
        assertEquals("CRITICAL", level.name)
    }
}
