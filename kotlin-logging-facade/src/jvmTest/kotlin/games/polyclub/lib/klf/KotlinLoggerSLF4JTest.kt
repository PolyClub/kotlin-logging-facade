package games.polyclub.lib.klf

import org.slf4j.Logger
import java.lang.reflect.Proxy
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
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
    fun disabledLevelsDoNotCallTheBackend() {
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
    fun levelsMapToSlf4jMethods() {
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
    fun warnAndErrorAreAliases() {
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
    fun isEnabledReflectsBackendLevels() {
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
}
