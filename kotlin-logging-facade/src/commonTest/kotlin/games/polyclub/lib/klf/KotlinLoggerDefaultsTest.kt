package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals

private class RecordingLogger : KotlinLogger {
    val calls = mutableListOf<Pair<LogLevel, String>>()

    override fun isEnabled(level: LogLevel): Boolean = true

    override fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        calls += level to message()
    }
}

class KotlinLoggerDefaultsTest {

    @Test
    fun `helpers delegate to their log level`() {
        // Arrange
        val logger = RecordingLogger()

        // Act
        logger.finest { "m" }
        logger.finer { "m" }
        logger.fine { "m" }
        logger.config { "m" }
        logger.info { "m" }
        logger.warn { "m" }
        logger.warning { "m" }
        logger.error { "m" }
        logger.severe { "m" }
        logger.critical { "m" }
        logger.fatal { "m" }

        // Assert
        assertEquals(
            listOf(
                LogLevel.FINEST to "m",
                LogLevel.FINER to "m",
                LogLevel.FINE to "m",
                LogLevel.CONFIG to "m",
                LogLevel.INFO to "m",
                LogLevel.WARNING to "m",
                LogLevel.WARNING to "m",
                LogLevel.SEVERE to "m",
                LogLevel.SEVERE to "m",
                LogLevel.CRITICAL to "m",
                LogLevel.FATAL to "m",
            ),
            logger.calls,
        )
    }
}
