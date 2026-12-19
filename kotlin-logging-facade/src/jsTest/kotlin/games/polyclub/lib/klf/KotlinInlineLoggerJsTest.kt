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
    fun isEnabledIsAlwaysTrue() {
        // Arrange
        val log = KotlinInlineLogger(CapturingLogger())

        // Act
        val results = LogLevel.values().map { log.isEnabled(it) }

        // Assert
        assertTrue(results.all { it })
    }

    @Test
    fun ifEnabledAlwaysRunsTheBlock() {
        // Arrange
        val log = KotlinInlineLogger(CapturingLogger())
        var runs = 0

        // Act
        LogLevel.values().forEach { log.ifEnabled(it) { runs++ } }

        // Assert
        assertEquals(LogLevel.values().size, runs)
    }

    @Test
    fun helpersDelegateToTheirLogLevel() {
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
    fun throwableAndMessageReachTheDelegate() {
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
    fun messageIsEvaluatedExactlyOnce() {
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
    fun factoryCreatesALoggerWithTheGivenName() {
        // Arrange
        val name = "factory-js"

        // Act
        val log = KotlinInlineLogger(name)
        val simple = log.parent as KotlinLoggerSimple

        // Assert
        assertEquals(name, simple.name)
    }

    @Test
    fun loggerFactoryCreatesASimpleLogger() {
        // Arrange
        val name = "factory-js-logger"

        // Act
        val log = KotlinLogger(name)

        // Assert
        assertEquals(name, (log as KotlinLoggerSimple).name)
    }
}
