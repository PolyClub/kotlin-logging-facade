package games.polyclub.lib.klf

import java.util.logging.Handler
import java.util.logging.Level
import java.util.logging.LogRecord
import java.util.logging.Logger
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class KotlinLoggerJavaLoggerTest {

    private val loggerName = "klf-test-${System.nanoTime()}"
    private val julLogger: Logger = Logger.getLogger(loggerName)
    private val records = mutableListOf<LogRecord>()
    private val handler = object : Handler() {
        override fun publish(record: LogRecord) {
            records += record
        }

        override fun flush() {}

        override fun close() {}
    }

    @BeforeTest
    fun setUp() {
        julLogger.level = Level.ALL
        julLogger.useParentHandlers = false
        julLogger.addHandler(handler)
    }

    @AfterTest
    fun tearDown() {
        julLogger.removeHandler(handler)
    }

    @Test
    fun `levels map to java logging`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        log.finest { "m" }
        log.finer { "m" }
        log.fine { "m" }
        log.config { "m" }
        log.info { "m" }
        log.warning { "m" }
        log.severe { "m" }
        log.critical { "m" }
        log.fatal { "m" }

        // Assert
        assertEquals(
            listOf(
                Level.FINEST,
                Level.FINER,
                Level.FINE,
                Level.CONFIG,
                Level.INFO,
                Level.WARNING,
                Level.SEVERE,
                Level.SEVERE,
                Level.SEVERE,
            ),
            records.map { it.level },
        )
    }

    @Test
    fun `warn and error are aliases`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        log.warn { "w" }
        log.error { "e" }

        // Assert
        assertEquals(listOf(Level.WARNING, Level.SEVERE), records.map { it.level })
    }

    @Test
    fun `passes message and throwable`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)
        val cause = IllegalStateException("boom")

        // Act
        log.error(cause) { "failed to save" }

        // Assert
        val record = records.single()
        assertEquals("failed to save", record.message)
        assertSame(cause, record.thrown)
    }

    @Test
    fun `isEnabled follows the logger level`() {
        // Arrange
        julLogger.level = Level.WARNING
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        val infoEnabled = log.isEnabled(LogLevel.INFO)
        val warningEnabled = log.isEnabled(LogLevel.WARNING)
        val fatalEnabled = log.isEnabled(LogLevel.FATAL)

        // Assert
        assertFalse(infoEnabled)
        assertTrue(warningEnabled)
        assertTrue(fatalEnabled)
    }

    @Test
    fun `message is not evaluated when disabled`() {
        // Arrange
        julLogger.level = Level.WARNING
        val log = KotlinLoggerJavaLogger(loggerName)
        var evaluated = false

        // Act
        log.info {
            evaluated = true
            "never built"
        }

        // Assert
        assertFalse(evaluated)
        assertTrue(records.isEmpty())
    }

    @Test
    fun `class constructor uses qualified name`() {
        // Arrange
        val expectedName = KotlinLoggerJavaLoggerTest::class.qualifiedName

        // Act
        val log = KotlinLoggerJavaLogger(KotlinLoggerJavaLoggerTest::class)

        // Assert
        assertEquals(expectedName, log.parent.name)
    }

    @Test
    fun `log by level maps every level to java logging`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        LogLevel.values().forEach { level -> log.log(level, null) { level.name } }

        // Assert
        assertEquals(
            LogLevel.values().map { it.toJavaLogging() to it.name },
            records.map { it.level to it.message },
        )
    }

    @Test
    fun `log by level passes the throwable`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)
        val cause = IllegalStateException("boom")

        // Act
        log.log(LogLevel.FATAL, cause) { "fatal failure" }

        // Assert
        assertSame(cause, records.single().thrown)
    }

    @Test
    fun `isEnabled maps every level to java logging`() {
        // Arrange
        julLogger.level = Level.CONFIG
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        val enabled = LogLevel.values().filter { log.isEnabled(it) }

        // Assert
        assertEquals(
            listOf(
                LogLevel.CONFIG,
                LogLevel.INFO,
                LogLevel.WARNING,
                LogLevel.SEVERE,
                LogLevel.CRITICAL,
                LogLevel.FATAL,
            ),
            enabled,
        )
    }

    @Test
    fun `java level overload logs at the given level`() {
        // Arrange
        val log = KotlinLoggerJavaLogger(loggerName)

        // Act
        log.log(Level.FINER, null) { "direct" }

        // Assert
        val record = records.single()
        assertEquals(Level.FINER, record.level)
        assertEquals("direct", record.message)
    }
}
