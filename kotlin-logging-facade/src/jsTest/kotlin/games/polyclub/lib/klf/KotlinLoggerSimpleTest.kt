package games.polyclub.lib.klf

import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private val consoleMethods = listOf("log", "info", "warn", "error")

private fun installConsoleSpy(sink: MutableList<String>) {
    for (method in consoleMethods) {
        val record: (dynamic) -> Unit = { line -> sink += "$method|$line" }
        js("console")[method] = record
    }
}

private fun saveConsole(): dynamic {
    val saved = js("{}")
    for (method in consoleMethods) {
        saved[method] = js("console")[method]
    }
    return saved
}

private fun restoreConsole(saved: dynamic) {
    for (method in consoleMethods) {
        js("console")[method] = saved[method]
    }
}

class KotlinLoggerSimpleTest {

    private val output = mutableListOf<String>()
    private var savedConsole: dynamic = null

    @BeforeTest
    fun setUp() {
        savedConsole = saveConsole()
        installConsoleSpy(output)
    }

    @AfterTest
    fun tearDown() {
        restoreConsole(savedConsole)
    }

    private fun method(entry: String) = entry.substringBefore('|')

    private fun text(entry: String) = entry.substringAfter('|')

    @Test
    fun `message is printed`() {
        // Arrange
        val log = KotlinLoggerSimple("app")

        // Act
        log.info { "hello world" }

        // Assert
        assertTrue(text(output.single()).endsWith("INFO/app: hello world"))
    }

    @Test
    fun `empty name omits the name segment`() {
        // Arrange
        val log = KotlinLoggerSimple("")

        // Act
        log.info { "msg" }

        // Assert
        assertTrue(text(output.single()).endsWith("INFO: msg"))
    }

    @Test
    fun `named logger includes the name segment`() {
        // Arrange
        val log = KotlinLoggerSimple("named")

        // Act
        log.warning { "msg" }

        // Assert
        assertTrue(text(output.single()).endsWith("WARNING/named: msg"))
    }

    @Test
    fun `throwable is printed after the message`() {
        // Arrange
        val log = KotlinLoggerSimple("app")
        val cause = IllegalStateException("boom")

        // Act
        log.error(cause) { "failed" }

        // Assert
        val printed = text(output.single())
        assertTrue(printed.contains("SEVERE/app: failed\n"))
        assertTrue(printed.contains("boom"))
    }

    @Test
    fun `levels route to the matching console method`() {
        // Arrange
        val log = KotlinLoggerSimple("app")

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
            listOf("log", "log", "log", "log", "info", "warn", "error", "error", "error"),
            output.map(::method),
        )
    }

    @Test
    fun `aliases route like their targets`() {
        // Arrange
        val log = KotlinLoggerSimple("app")

        // Act
        log.warn { "w" }
        log.error { "e" }

        // Assert
        assertEquals(listOf("warn", "error"), output.map(::method))
    }

    @Test
    fun `timestamp is zero padded`() {
        // Arrange
        val log = KotlinLoggerSimple("app")

        // Act
        log.info { "m" }

        // Assert
        val timestampFormat = Regex("""^\d{1,2}/\d{1,2} \d{2}:\d{2}:\d{2}\.\d{3} INFO/app: m$""")
        assertTrue(timestampFormat.matches(text(output.single())), text(output.single()))
    }

    @Test
    fun `isEnabled is always true`() {
        // Arrange
        val log = KotlinLoggerSimple("app")

        // Act
        val results = LogLevel.values().map { log.isEnabled(it) }

        // Assert
        assertTrue(results.all { it })
    }
}
