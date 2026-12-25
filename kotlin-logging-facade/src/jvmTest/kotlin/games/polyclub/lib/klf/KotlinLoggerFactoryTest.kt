package games.polyclub.lib.klf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class KotlinLoggerFactoryTest {

    class Outer {
        class Nested
    }

    private val loggerName = "factory-test"

    @Test
    fun `name factory creates an SLF4J backed logger`() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLogger(name)

        // Assert
        assertIs<KotlinLoggerSLF4J>(log)
        assertEquals(name, (log as KotlinLoggerSLF4J).native.name)
    }

    @Test
    fun `inline name factory uses the given name`() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinInlineLogger(name)

        // Assert
        assertEquals(name, log.parent.name)
    }

    @Test
    fun `class factory uses the qualified name`() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinLogger(kClass) as KotlinLoggerSLF4J

        // Assert
        assertEquals("games.polyclub.lib.klf.KotlinLoggerFactoryTest.Outer.Nested", log.native.name)
    }

    @Test
    fun `inline class factory uses the qualified name`() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinInlineLogger(kClass)

        // Assert
        assertEquals("games.polyclub.lib.klf.KotlinLoggerFactoryTest.Outer.Nested", log.parent.name)
    }

    @Test
    fun `class factory falls back to app for anonymous classes`() {
        // Arrange
        val kClass = object {}::class

        // Act
        val log = KotlinLogger(kClass) as KotlinLoggerSLF4J
        val inlineLog = KotlinInlineLogger(kClass)

        // Assert
        assertEquals("APP", log.native.name)
        assertEquals("APP", inlineLog.parent.name)
    }

    @Test
    fun `SLF4J class constructor uses the java class name`() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinLoggerSLF4J(kClass)

        // Assert
        assertEquals(Outer.Nested::class.java.name, log.native.name)
    }

    @Test
    fun `SLF4J name constructor uses the given name`() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLoggerSLF4J(name)

        // Assert
        assertEquals(name, log.native.name)
    }

    @Test
    fun `no arg inline logger is named after the calling class`() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinInlineLogger()

        // Assert
        assertEquals(expected, log.parent.name)
    }

    @Test
    fun `no arg SLF4J logger is named after the calling class`() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinLoggerSLF4J()

        // Assert
        assertEquals(expected, log.native.name)
    }

    @Test
    fun `no arg java logger is named after the calling class`() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinLoggerJavaLogger()

        // Assert
        assertEquals(expected, log.parent.name)
    }

    @Test
    fun `java logger name constructor uses the given name`() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLoggerJavaLogger(name)

        // Assert
        assertEquals(name, log.parent.name)
    }
}
