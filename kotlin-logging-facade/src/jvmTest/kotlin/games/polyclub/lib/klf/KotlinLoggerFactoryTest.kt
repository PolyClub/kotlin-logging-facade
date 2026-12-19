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
    fun nameFactoryCreatesAnSlf4jBackedLogger() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLogger(name)

        // Assert
        assertIs<KotlinLoggerSLF4J>(log)
        assertEquals(name, (log as KotlinLoggerSLF4J).native.name)
    }

    @Test
    fun inlineNameFactoryUsesTheGivenName() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinInlineLogger(name)

        // Assert
        assertEquals(name, log.parent.name)
    }

    @Test
    fun classFactoryUsesTheQualifiedName() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinLogger(kClass) as KotlinLoggerSLF4J

        // Assert
        assertEquals("games.polyclub.lib.klf.KotlinLoggerFactoryTest.Outer.Nested", log.native.name)
    }

    @Test
    fun inlineClassFactoryUsesTheQualifiedName() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinInlineLogger(kClass)

        // Assert
        assertEquals("games.polyclub.lib.klf.KotlinLoggerFactoryTest.Outer.Nested", log.parent.name)
    }

    @Test
    fun classFactoryFallsBackToAppForAnonymousClasses() {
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
    fun slf4jClassConstructorUsesTheJavaClassName() {
        // Arrange
        val kClass = Outer.Nested::class

        // Act
        val log = KotlinLoggerSLF4J(kClass)

        // Assert
        assertEquals(Outer.Nested::class.java.name, log.native.name)
    }

    @Test
    fun slf4jNameConstructorUsesTheGivenName() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLoggerSLF4J(name)

        // Assert
        assertEquals(name, log.native.name)
    }

    @Test
    fun noArgInlineLoggerIsNamedAfterTheCallingClass() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinInlineLogger()

        // Assert
        assertEquals(expected, log.parent.name)
    }

    @Test
    fun noArgSlf4jLoggerIsNamedAfterTheCallingClass() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinLoggerSLF4J()

        // Assert
        assertEquals(expected, log.native.name)
    }

    @Test
    fun noArgJavaLoggerIsNamedAfterTheCallingClass() {
        // Arrange
        val expected = KotlinLoggerFactoryTest::class.java.name

        // Act
        val log = KotlinLoggerJavaLogger()

        // Assert
        assertEquals(expected, log.parent.name)
    }

    @Test
    fun javaLoggerNameConstructorUsesTheGivenName() {
        // Arrange
        val name = loggerName

        // Act
        val log = KotlinLoggerJavaLogger(name)

        // Assert
        assertEquals(name, log.parent.name)
    }
}
