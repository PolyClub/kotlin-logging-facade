package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class KotlinInlineLoggerTest {

    private val expectedMethodByLevel = mapOf(
        LogLevel.FINEST to "trace",
        LogLevel.FINER to "trace",
        LogLevel.FINE to "debug",
        LogLevel.CONFIG to "debug",
        LogLevel.INFO to "info",
        LogLevel.WARNING to "warn",
        LogLevel.SEVERE to "error",
        LogLevel.CRITICAL to "error",
        LogLevel.FATAL to "error",
    )

    @Test
    fun helpersMapEveryLevelToItsSlf4jMethod() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)

        // Act
        log.finest(null) { "m" }
        log.finer(null) { "m" }
        log.fine(null) { "m" }
        log.config(null) { "m" }
        log.info(null) { "m" }
        log.warning(null) { "m" }
        log.severe(null) { "m" }
        log.critical(null) { "m" }
        log.fatal(null) { "m" }

        // Assert
        assertEquals(
            listOf("trace", "trace", "debug", "debug", "info", "warn", "error", "error", "error"),
            backend.calls.map { it.method },
        )
    }

    @Test
    fun warnAndErrorAreAliases() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)

        // Act
        log.warn(null) { "w" }
        log.error(null) { "e" }

        // Assert
        assertEquals(listOf("warn:w", "error:e"), backend.calls.map { "${it.method}:${it.message}" })
    }

    @Test
    fun logDispatchesEveryLevelToItsSlf4jMethod() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)

        // Act
        LogLevel.values().forEach { level -> log.log(level, null) { level.name } }

        // Assert
        assertEquals(
            LogLevel.values().map { expectedMethodByLevel.getValue(it) to it.name },
            backend.calls.map { it.method to it.message },
        )
    }

    @Test
    fun throwableIsForwardedForEveryLevel() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)
        val cause = IllegalStateException("boom")

        // Act
        LogLevel.values().forEach { level -> log.log(level, cause) { "m" } }

        // Assert
        assertEquals(LogLevel.values().size, backend.calls.size)
        backend.calls.forEach { assertSame(cause, it.throwable) }
    }

    @Test
    fun missingThrowableIsForwardedAsNull() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)

        // Act
        log.info(null) { "m" }

        // Assert
        assertEquals(null, backend.calls.single().throwable)
    }

    @Test
    fun isEnabledMapsEveryLevelToItsBackendCheck() {
        // Arrange
        val enabledByLevel = mapOf(
            LogLevel.FINEST to "isTraceEnabled",
            LogLevel.FINER to "isTraceEnabled",
            LogLevel.FINE to "isDebugEnabled",
            LogLevel.CONFIG to "isDebugEnabled",
            LogLevel.INFO to "isInfoEnabled",
            LogLevel.WARNING to "isWarnEnabled",
            LogLevel.SEVERE to "isErrorEnabled",
            LogLevel.CRITICAL to "isErrorEnabled",
            LogLevel.FATAL to "isErrorEnabled",
        )

        LogLevel.values().forEach { level ->
            val log = KotlinInlineLogger(RecordingSlf4j(setOf(enabledByLevel.getValue(level))).logger)

            // Act
            val enabled = LogLevel.values().filter { log.isEnabled(it) }

            // Assert
            val expected = LogLevel.values().filter { enabledByLevel.getValue(it) == enabledByLevel.getValue(level) }
            assertEquals(expected, enabled, "backend check for $level")
        }
    }

    @Test
    fun ifEnabledRunsTheBlockOnlyWhenEnabled() {
        // Arrange
        val log = KotlinInlineLogger(RecordingSlf4j(setOf("isInfoEnabled")).logger)
        var infoRuns = 0
        var fineRuns = 0

        // Act
        log.ifEnabled(LogLevel.INFO) { infoRuns++ }
        log.ifEnabled(LogLevel.FINE) { fineRuns++ }

        // Assert
        assertEquals(1, infoRuns)
        assertEquals(0, fineRuns)
    }

    @Test
    fun messageIsNotEvaluatedWhenTheLevelIsDisabled() {
        // Arrange
        val backend = RecordingSlf4j(emptySet())
        val log = KotlinInlineLogger(backend.logger)
        var evaluated = false

        // Act
        LogLevel.values().forEach { level ->
            log.log(level, null) {
                evaluated = true
                "never built"
            }
        }

        // Assert
        assertFalse(evaluated)
        assertTrue(backend.calls.isEmpty())
    }

    @Test
    fun messageIsEvaluatedExactlyOnceWhenEnabled() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinInlineLogger(backend.logger)
        var evaluations = 0

        // Act
        log.info(null) {
            evaluations++
            "m"
        }

        // Assert
        assertEquals(1, evaluations)
    }
}
