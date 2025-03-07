package games.polyclub.lib.klf

import kotlin.jvm.JvmInline

@JvmInline
expect value class KotlinInlineLogger(val parent: NativeLogger) {
    inline fun log(level: LogLevel, e: Throwable? = null, crossinline message: () -> String)

    inline fun finest(e: Throwable? = null, crossinline message: () -> String)

    inline fun finer(e: Throwable? = null, crossinline message: () -> String)

    inline fun fine(e: Throwable? = null, crossinline message: () -> String)

    inline fun config(e: Throwable? = null, crossinline message: () -> String)

    inline fun info(e: Throwable? = null, crossinline message: () -> String)

    inline fun warning(e: Throwable? = null, crossinline message: () -> String)

    inline fun severe(e: Throwable? = null, crossinline message: () -> String)

    inline fun critical(e: Throwable? = null, crossinline message: () -> String)

    inline fun fatal(e: Throwable? = null, crossinline message: () -> String)
}