package games.polyclub.lib.klf

import kotlin.jvm.JvmInline

@JvmInline
expect value class KotlinInlineLogger(val parent: NativeLogger) {
    fun isEnabled(level: LogLevel): Boolean

    inline fun ifEnabled(level: LogLevel, block: () -> Unit)

    inline fun log(level: LogLevel, e: Throwable? = null, message: () -> String)

    inline fun finest(e: Throwable? = null, message: () -> String)

    inline fun finer(e: Throwable? = null, message: () -> String)

    inline fun fine(e: Throwable? = null, message: () -> String)

    inline fun config(e: Throwable? = null, message: () -> String)

    inline fun info(e: Throwable? = null, message: () -> String)

    inline fun warn(e: Throwable? = null, message: () -> String)

    inline fun warning(e: Throwable? = null, message: () -> String)

    inline fun error(e: Throwable? = null, message: () -> String)

    inline fun severe(e: Throwable? = null, message: () -> String)

    inline fun critical(e: Throwable? = null, message: () -> String)

    inline fun fatal(e: Throwable? = null, message: () -> String)
}