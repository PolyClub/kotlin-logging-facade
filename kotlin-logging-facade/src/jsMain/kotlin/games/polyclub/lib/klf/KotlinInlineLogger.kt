package games.polyclub.lib.klf

@Suppress("ACTUAL_ANNOTATIONS_NOT_MATCH_EXPECT")
actual value class KotlinInlineLogger actual constructor(actual val parent: NativeLogger) {
    @PublishedApi
    internal val logger get() = parent.unsafeCast<KotlinLoggerSimple>()
    actual inline fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        ifEnabled(level) {
            val str = message()
            logger.log(level, e) { str }
        }
    }

    actual inline fun finest(e: Throwable?, message: () -> String) =
        log(LogLevel.FINEST, e, message)

    actual inline fun finer(e: Throwable?, message: () -> String) =
        log(LogLevel.FINER, e, message)

    actual inline fun fine(e: Throwable?, message: () -> String) =
        log(LogLevel.FINE, e, message)

    actual inline fun config(e: Throwable?, message: () -> String) =
        log(LogLevel.CONFIG, e, message)

    actual inline fun info(e: Throwable?, message: () -> String) =
        log(LogLevel.INFO, e, message)

    actual inline fun warning(e: Throwable?, message: () -> String) =
        log(LogLevel.WARNING, e, message)

    actual inline fun severe(e: Throwable?, message: () -> String) =
        log(LogLevel.SEVERE, e, message)

    actual inline fun critical(e: Throwable?, message: () -> String) =
        log(LogLevel.CRITICAL, e, message)

    actual inline fun fatal(e: Throwable?, message: () -> String) =
        log(LogLevel.FATAL, e, message)

    actual fun isEnabled(level: LogLevel): Boolean {
        return true
    }

    actual inline fun ifEnabled(level: LogLevel, block: () -> Unit) {
        if (isEnabled(level)) {
            block()
        }
    }

    actual inline fun warn(e: Throwable?, message: () -> String) = warning(e, message)

    actual inline fun error(e: Throwable?, message: () -> String) = severe(e, message)

}