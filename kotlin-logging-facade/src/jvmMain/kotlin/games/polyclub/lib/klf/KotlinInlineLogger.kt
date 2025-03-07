package games.polyclub.lib.klf

@JvmInline
actual value class KotlinInlineLogger(val parent: NativeLogger) {
    actual fun isEnabled(level: LogLevel): Boolean {
        return when (level) {
            LogLevel.FINEST -> parent.isTraceEnabled
            LogLevel.FINER -> parent.isTraceEnabled
            LogLevel.FINE -> parent.isDebugEnabled
            LogLevel.CONFIG -> parent.isDebugEnabled
            LogLevel.INFO -> parent.isInfoEnabled
            LogLevel.WARNING -> parent.isWarnEnabled
            LogLevel.SEVERE -> parent.isErrorEnabled
            LogLevel.CRITICAL -> parent.isErrorEnabled
            LogLevel.FATAL -> parent.isErrorEnabled
        }
    }

    actual inline fun ifEnabled(level: LogLevel, block: () -> Unit) {
        if (isEnabled(level)) {
            block()
        }
    }

    actual inline fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        when (level) {
            LogLevel.FINEST -> finest(e, message)
            LogLevel.FINER -> finer(e, message)
            LogLevel.FINE -> fine(e, message)
            LogLevel.CONFIG -> config(e, message)
            LogLevel.INFO -> info(e, message)
            LogLevel.WARNING -> warning(e, message)
            LogLevel.SEVERE -> severe(e, message)
            LogLevel.CRITICAL -> critical(e, message)
            LogLevel.FATAL -> fatal(e, message)
        }
    }

    actual inline fun finest(e: Throwable?, message: () -> String) {
        if (parent.isTraceEnabled) {
            parent.trace(message(), e)
        }
    }

    actual inline fun finer(e: Throwable?, message: () -> String) {
        if (parent.isTraceEnabled) {
            parent.trace(message(), e)
        }
    }

    actual inline fun fine(e: Throwable?, message: () -> String) {
        if (parent.isDebugEnabled) {
            parent.debug(message(), e)
        }
    }

    actual inline fun config(e: Throwable?, message: () -> String) {
        if (parent.isDebugEnabled) {
            parent.debug(message(), e)
        }
    }

    actual inline fun info(e: Throwable?, message: () -> String) {
        if (parent.isInfoEnabled) {
            parent.info(message(), e)
        }
    }

    actual inline fun warn(e: Throwable?, message: () -> String) = warning(e, message)

    actual inline fun warning(e: Throwable?, message: () -> String) {
        if (parent.isWarnEnabled) {
            parent.warn(message(), e)
        }
    }

    actual inline fun error(e: Throwable?, message: () -> String) = severe(e, message)

    actual inline fun severe(e: Throwable?, message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }

    actual inline fun critical(e: Throwable?, message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }

    actual inline fun fatal(e: Throwable?, message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }
}