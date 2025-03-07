package games.polyclub.lib.klf

import kotlin.reflect.KClass

@JvmInline
value class KotlinLoggerSLF4J(val parent: KotlinInlineLogger): KotlinLogger {
    constructor(native: NativeLogger): this(KotlinInlineLogger(native))
    constructor(name: String): this(KotlinInlineLogger(name))
    constructor(kClass: KClass<*>): this(KotlinInlineLogger(kClass))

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