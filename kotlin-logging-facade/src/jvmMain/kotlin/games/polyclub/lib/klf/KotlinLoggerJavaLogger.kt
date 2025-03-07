package games.polyclub.lib.klf

import java.util.logging.Level
import java.util.logging.Logger
import kotlin.reflect.KClass

@JvmInline
value class KotlinLoggerJavaLogger(val parent: Logger): KotlinLogger {
    constructor(name: String): this(Logger.getLogger(name))
    constructor(kClass: KClass<*>): this(kClass.qualifiedName ?: "APP")

    fun log(level: Level, e: Throwable?, message: () -> String) {
        parent.log(level, e, toSupplier(message))
    }

    override fun isEnabled(level: LogLevel): Boolean {
        return parent.isLoggable(level.toJavaLogging())
    }

    override fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        parent.log(level.toJavaLogging(), e, toSupplier(message))
    }

    override fun finest(e: Throwable?, message: () -> String) =
        log(Level.FINEST, e, message)

    override fun finer(e: Throwable?, message: () -> String) =
        log(Level.FINER, e, message)

    override fun fine(e: Throwable?, message: () -> String) =
        log(Level.FINE, e, message)

    override fun config(e: Throwable?, message: () -> String) =
        log(Level.CONFIG, e, message)

    override fun info(e: Throwable?, message: () -> String) =
        log(Level.INFO, e, message)

    override fun warning(e: Throwable?, message: () -> String) =
        log(Level.WARNING, e, message)

    override fun severe(e: Throwable?, message: () -> String) =
        log(Level.SEVERE, e, message)

    override fun critical(e: Throwable?, message: () -> String) =
        log(Level.SEVERE, e, message)

    override fun fatal(e: Throwable?, message: () -> String) =
        log(Level.SEVERE, e, message)

}