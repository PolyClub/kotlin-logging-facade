package games.polyclub.lib.klf

@Suppress("ACTUAL_ANNOTATIONS_NOT_MATCH_EXPECT")
actual value class KotlinInlineLogger actual constructor(actual val parent: NativeLogger) {
    @PublishedApi
    internal val logger get() = parent.unsafeCast<KotlinLoggerSimple>()
    actual inline fun log(
        level: LogLevel,
        e: Throwable?,
        crossinline message: () -> String
    ) = logger.log(level, e) { message() }

    actual inline fun finest(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.FINEST, e, message)

    actual inline fun finer(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.FINER, e, message)

    actual inline fun fine(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.FINE, e, message)

    actual inline fun config(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.CONFIG, e, message)

    actual inline fun info(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.INFO, e, message)

    actual inline fun warning(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.WARNING, e, message)

    actual inline fun severe(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.SEVERE, e, message)

    actual inline fun critical(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.CRITICAL, e, message)

    actual inline fun fatal(e: Throwable?, crossinline message: () -> String) =
        log(LogLevel.FATAL, e, message)

}