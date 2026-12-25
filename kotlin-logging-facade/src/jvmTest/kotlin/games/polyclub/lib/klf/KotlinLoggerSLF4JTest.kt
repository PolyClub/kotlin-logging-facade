package games.polyclub.lib.klf

import org.slf4j.Logger
import java.lang.reflect.Proxy
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

/**
 * Builds an SLF4J [Logger] whose `isXxxEnabled` answers come from [enabled],
 * and that records every call to a level method as "methodName:message".
 */
private fun fakeSlf4j(enabled: Set<String>): Pair<Logger, List<String>> {
    val calls = mutableListOf<String>()
    val logger = Proxy.newProxyInstance(
        Logger::class.java.classLoader,
        arrayOf(Logger::class.java),
    ) { _, method, args ->
        when (method.name) {
            "isTraceEnabled", "isDebugEnabled", "isInfoEnabled", "isWarnEnabled", "isErrorEnabled" ->
                method.name in enabled
            else -> {
                calls += "${method.name}:${args?.firstOrNull()}"
                null
            }
        }
    } as Logger
    return logger to calls
}

class KotlinLoggerSLF4JTest {

    @Test
    fun `disabled levels do not call the backend`() {
        // Arrange
        val (native, calls) = fakeSlf4j(enabled = emptySet())
        val log = KotlinLoggerSLF4J(native)

        // Act
        log.info { "hidden" }
        log.error { "hidden" }

        // Assert
        assertTrue(calls.isEmpty())
    }

    @Test
    fun `levels map to SLF4J methods`() {
        // Arrange
        val (native, calls) = fakeSlf4j(
            enabled = setOf("isTraceEnabled", "isDebugEnabled", "isInfoEnabled", "isWarnEnabled", "isErrorEnabled"),
        )
        val log = KotlinLoggerSLF4J(native)

        // Act
        log.finest { "a" }
        log.fine { "b" }
        log.info { "c" }
        log.warning { "d" }
        log.severe { "e" }
        log.critical { "f" }
        log.fatal { "g" }

        // Assert
        assertEquals(
            listOf(
                "trace:a",
                "debug:b",
                "info:c",
                "warn:d",
                "error:e",
                "error:f",
                "error:g",
            ),
            calls,
        )
    }

    @Test
    fun `warn and error are aliases`() {
        // Arrange
        val (native, calls) = fakeSlf4j(enabled = setOf("isWarnEnabled", "isErrorEnabled"))
        val log = KotlinLoggerSLF4J(native)

        // Act
        log.warn { "w" }
        log.error { "e" }

        // Assert
        assertEquals(listOf("warn:w", "error:e"), calls)
    }

    @Test
    fun `isEnabled reflects backend levels`() {
        // Arrange
        val (native, _) = fakeSlf4j(enabled = setOf("isInfoEnabled"))
        val log = KotlinLoggerSLF4J(native)

        // Act
        val infoEnabled = log.isEnabled(LogLevel.INFO)
        val fineEnabled = log.isEnabled(LogLevel.FINE)
        val severeEnabled = log.isEnabled(LogLevel.SEVERE)

        // Assert
        assertTrue(infoEnabled)
        assertFalse(fineEnabled)
        assertFalse(severeEnabled)
    }

    @Test
    fun `finer and config map to trace and debug`() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinLoggerSLF4J(backend.logger)

        // Act
        log.finer { "a" }
        log.config { "b" }

        // Assert
        assertEquals(listOf("trace:a", "debug:b"), backend.calls.map { "${it.method}:${it.message}" })
    }

    @Test
    fun `log by level delegates every level`() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinLoggerSLF4J(backend.logger)

        // Act
        LogLevel.values().forEach { level -> log.log(level) { level.name } }

        // Assert
        assertEquals(
            listOf("trace", "trace", "debug", "debug", "info", "warn", "error", "error", "error"),
            backend.calls.map { it.method },
        )
        assertEquals(LogLevel.values().map { it.name }, backend.calls.map { it.message })
    }

    @Test
    fun `throwable reaches the backend`() {
        // Arrange
        val backend = RecordingSlf4j(RecordingSlf4j.ALL_ENABLED)
        val log = KotlinLoggerSLF4J(backend.logger)
        val cause = IllegalStateException("boom")

        // Act
        log.finest(cause) { "t" }
        log.finer(cause) { "t" }
        log.fine(cause) { "t" }
        log.config(cause) { "t" }
        log.info(cause) { "t" }
        log.warning(cause) { "t" }
        log.severe(cause) { "t" }
        log.critical(cause) { "t" }
        log.fatal(cause) { "t" }

        // Assert
        assertEquals(9, backend.calls.size)
        backend.calls.forEach { assertSame(cause, it.throwable) }
    }

    @Test
    fun `isEnabled maps every level`() {
        // Arrange
        val backend = RecordingSlf4j(setOf("isTraceEnabled", "isErrorEnabled"))
        val log = KotlinLoggerSLF4J(backend.logger)

        // Act
        val enabled = LogLevel.values().filter { log.isEnabled(it) }

        // Assert
        assertEquals(
            listOf(LogLevel.FINEST, LogLevel.FINER, LogLevel.SEVERE, LogLevel.CRITICAL, LogLevel.FATAL),
            enabled,
        )
    }
}
