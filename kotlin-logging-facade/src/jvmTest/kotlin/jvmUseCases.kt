import games.polyclub.lib.klf.KotlinInlineLogger
import games.polyclub.lib.klf.KotlinLoggerJavaLogger
import games.polyclub.lib.klf.KotlinLoggerSLF4J

class Sample {
    private val log = KotlinInlineLogger()

    fun something() {
        log.info { "Doing something" }
        try {
            error("Sample error")
        } catch (e: Exception) {
            log.error(e) { "Something failed" }
        }
    }
}

class UsingJavaLogger {
    private val log = KotlinLoggerJavaLogger()
    fun example() {
        log.info { "Hello Java Logger" }
    }
}

fun usingProvidedJavaLogger(javaLogger: java.util.logging.Logger) {
    val log = KotlinLoggerJavaLogger(javaLogger)
    log.info {  "Hello Java Logger" }
}

fun usingProvidedSLF4J(slf4jLogger: org.slf4j.Logger) {
    val log = KotlinLoggerSLF4J(slf4jLogger)
    log.info {  "Hello SLF4J" }
}