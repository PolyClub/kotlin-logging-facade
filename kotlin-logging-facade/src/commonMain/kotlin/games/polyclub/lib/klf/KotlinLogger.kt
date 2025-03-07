package games.polyclub.lib.klf

interface KotlinLogger {
    fun isEnabled(level: LogLevel): Boolean

    fun log(level: LogLevel, e: Throwable? = null, message: () -> String)

    fun finest(e: Throwable? = null, message: () -> String) =
        log(LogLevel.FINEST, e, message)

    fun finer(e: Throwable? = null, message: () -> String) =
        log(LogLevel.FINER, e, message)

    fun fine(e: Throwable? = null, message: () -> String) =
        log(LogLevel.FINE, e, message)

    fun config(e: Throwable? = null, message: () -> String) =
        log(LogLevel.CONFIG, e, message)

    fun info(e: Throwable? = null, message: () -> String) =
        log(LogLevel.INFO, e, message)

    fun warn(e: Throwable? = null, message: () -> String) =
        warning(e, message)

    fun warning(e: Throwable? = null, message: () -> String) =
        log(LogLevel.WARNING, e, message)

    fun error(e: Throwable? = null, message: () -> String) =
        severe(e, message)

    fun severe(e: Throwable? = null, message: () -> String) =
        log(LogLevel.SEVERE, e, message)

    fun critical(e: Throwable? = null, message: () -> String) =
        log(LogLevel.CRITICAL, e, message)

    fun fatal(e: Throwable? = null, message: () -> String) =
        log(LogLevel.FATAL, e, message)
}
