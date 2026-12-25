package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame
import kotlin.test.assertTrue

private class CapturingLogger : KotlinLogger {
    val calls = mutableListOf<Triple<LogLevel, Throwable?, String>>()

    override fun isEnabled(level: LogLevel): Boolean = true

    override fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        calls += Triple(level, e, message())
    }
}

class KotlinInlineLoggerJsTest {

    @Test
    fun `isEnabled is always true`() {
        // Arrange
        val log = KotlinInlineLogger(CapturingLogger())

        // Act
        val results = LogLevel.values().map { log.isEnabled(it) }

        // Assert
        assertTrue(results.all { it })
    }

    @Test
    fun `ifEnabled always runs the block`() {
        // Arrange
        val log = KotlinInlineLogger(CapturingLogger())
        var runs = 0

        // Act
        LogLevel.values().forEach { log.ifEnabled(it) { runs++ } }

        // Assert
        assertEquals(LogLevel.values().size, runs)
    }

    @Test
    fun `helpers delegate to their log level`() {
        // Arrange
        val delegate = CapturingLogger()
        val log = KotlinInlineLogger(delegate)

        // Act
        log.finest(null) { "m" }
        log.finer(null) { "m" }
        log.fine(null) { "m" }
        log.config(null) { "m" }
        log.info(null) { "m" }
        log.warn(null) { "m" }
        log.warning(null) { "m" }
        log.error(null) { "m" }
        log.severe(null) { "m" }
        log.critical(null) { "m" }
        log.fatal(null) { "m" }

        // Assert
        assertEquals(
            listOf(
                LogLevel.FINEST, LogLevel.FINER, LogLevel.FINE, LogLevel.CONFIG, LogLevel.INFO,
                LogLevel.WARNING, LogLevel.WARNING, LogLevel.SEVERE, LogLevel.SEVERE,
                LogLevel.CRITICAL, LogLevel.FATAL,
            ),
            delegate.calls.map { it.first },
        )
    }

    @Test
    fun `throwable and message reach the delegate`() {
        // Arrange
        val delegate = CapturingLogger()
        val log = KotlinInlineLogger(delegate)
        val cause = IllegalStateException("boom")

        // Act
        log.error(cause) { "failed" }

        // Assert
        val call = delegate.calls.single()
        assertSame(cause, call.second)
        assertEquals("failed", call.third)
    }

    @Test
    fun `message is evaluated exactly once`() {
        // Arrange
        val log = KotlinInlineLogger(CapturingLogger())
        var evaluations = 0

        // Act
        log.info(null) {
            evaluations++
            "m"
        }

        // Assert
        assertEquals(1, evaluations)
    }

    @Test
    fun `factory creates a logger with the given name`() {
        // Arrange
        val name = "factory-js"

        // Act
        val log = KotlinInlineLogger(name)
        val simple = log.parent as KotlinLoggerSimple

        // Assert
        assertEquals(name, simple.name)
    }

    @Test
    fun `logger factory creates a simple logger`() {
        // Arrange
        val name = "factory-js-logger"

        // Act
        val log = KotlinLogger(name)

        // Assert
        assertEquals(name, (log as KotlinLoggerSimple).name)
    }
}
