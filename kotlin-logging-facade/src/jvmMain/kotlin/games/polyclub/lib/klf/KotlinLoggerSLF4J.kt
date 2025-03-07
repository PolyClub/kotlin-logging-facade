package games.polyclub.lib.klf

import org.slf4j.LoggerFactory
import kotlin.reflect.KClass

@JvmInline
value class KotlinLoggerSLF4J(val native: NativeLogger): KotlinLogger {
    constructor(name: String): this(LoggerFactory.getLogger(name))
    constructor(kClass: KClass<*>): this(LoggerFactory.getLogger(kClass.java))

    val parent get() = KotlinInlineLogger(native)
    override fun isEnabled(level: LogLevel): Boolean {
        return parent.isEnabled(level)
    }

    override fun log(level: LogLevel, e: Throwable?, message: () -> String) =
        parent.log(level, e, message)

    override fun finest(e: Throwable?, message: () -> String) =
        parent.finest(e, message)

    override fun finer(e: Throwable?, message: () -> String) =
        parent.finer(e, message)

    override fun fine(e: Throwable?, message: () -> String) =
        parent.fine(e, message)

    override fun config(e: Throwable?, message: () -> String) =
        parent.config(e, message)

    override fun info(e: Throwable?, message: () -> String) =
        parent.info(e, message)

    override fun warning(e: Throwable?, message: () -> String) =
        parent.warning(e, message)

    override fun severe(e: Throwable?, message: () -> String) =
        parent.severe(e, message)

    override fun critical(e: Throwable?, message: () -> String) =
        parent.critical(e, message)

    override fun fatal(e: Throwable?, message: () -> String) =
        parent.fatal(e, message)
}