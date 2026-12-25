package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LogLevelTest {

    @Test
    fun `levels are declared from least to most severe`() {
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
    fun `severity ordering follows declaration order`() {
        // Arrange
        val levels = LogLevel.values().toList()

        // Act
        val sorted = levels.sorted()

        // Assert
        assertEquals(levels, sorted)
        assertTrue(LogLevel.FINEST < LogLevel.FATAL)
    }

    @Test
    fun `names are stable`() {
        // Arrange
        val level = LogLevel.CRITICAL

        // Act
        val resolved = LogLevel.valueOf("CRITICAL")

        // Assert
        assertEquals(level, resolved)
        assertEquals("CRITICAL", level.name)
    }
}
