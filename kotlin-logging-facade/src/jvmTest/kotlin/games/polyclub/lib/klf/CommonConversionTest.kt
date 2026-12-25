package games.polyclub.lib.klf

import java.util.logging.Level
import kotlin.test.Test
import kotlin.test.assertEquals

class CommonConversionTest {

    @Test
    fun `every level maps to its java logging level`() {
        // Arrange
        val expected = mapOf(
            LogLevel.FINEST to Level.FINEST,
            LogLevel.FINER to Level.FINER,
            LogLevel.FINE to Level.FINE,
            LogLevel.CONFIG to Level.CONFIG,
            LogLevel.INFO to Level.INFO,
            LogLevel.WARNING to Level.WARNING,
            LogLevel.SEVERE to Level.SEVERE,
            LogLevel.CRITICAL to Level.SEVERE,
            LogLevel.FATAL to Level.SEVERE,
        )

        // Act
        val actual = LogLevel.values().associateWith { it.toJavaLogging() }

        // Assert
        assertEquals(expected, actual)
    }

    @Test
    fun `supplier defers evaluation until requested`() {
        // Arrange
        var evaluations = 0
        val supplier = toSupplier {
            evaluations++
            "value"
        }

        // Act
        val beforeGet = evaluations
        val value = supplier.get()

        // Assert
        assertEquals(0, beforeGet)
        assertEquals("value", value)
        assertEquals(1, evaluations)
    }
}
