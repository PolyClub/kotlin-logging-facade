package games.polyclub.lib.klf

@JvmInline
actual value class KotlinInlineLogger(val parent: NativeLogger) {
    actual inline fun log(level: LogLevel, e: Throwable?, crossinline message: () -> String) {
        when (level) {
            LogLevel.INFO -> info(e, message)
            LogLevel.FINEST -> finest(e, message)
            LogLevel.FINER -> finer(e, message)
            LogLevel.FINE -> fine(e, message)
            LogLevel.CONFIG -> config(e, message)
            LogLevel.WARNING -> warning(e, message)
            LogLevel.SEVERE -> severe(e, message)
            LogLevel.CRITICAL -> critical(e, message)
            LogLevel.FATAL -> fatal(e, message)
        }
    }

    actual inline fun finest(e: Throwable?, crossinline message: () -> String) {
        if (parent.isTraceEnabled) {
            parent.trace(message(), e)
        }
    }

    actual inline fun finer(e: Throwable?, crossinline message: () -> String) {
        if (parent.isTraceEnabled) {
            parent.trace(message(), e)
        }
    }

    actual inline fun fine(e: Throwable?, crossinline message: () -> String) {
        if (parent.isDebugEnabled) {
            parent.debug(message(), e)
        }
    }

    actual inline fun config(e: Throwable?, crossinline message: () -> String) {
        if (parent.isDebugEnabled) {
            parent.debug(message(), e)
        }
    }

    actual inline fun info(e: Throwable?, crossinline message: () -> String) {
        if (parent.isInfoEnabled) {
            parent.info(message(), e)
        }
    }

    actual inline fun warning(e: Throwable?, crossinline message: () -> String) {
        if (parent.isWarnEnabled) {
            parent.warn(message(), e)
        }
    }

    actual inline fun severe(e: Throwable?, crossinline message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }

    actual inline fun critical(e: Throwable?, crossinline message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }

    actual inline fun fatal(e: Throwable?, crossinline message: () -> String) {
        if (parent.isErrorEnabled) {
            parent.error(message(), e)
        }
    }
}