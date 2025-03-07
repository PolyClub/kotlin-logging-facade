@file:JvmName("CommonConversion")
package games.polyclub.lib.klf

import java.util.function.Supplier
import java.util.logging.Level

@PublishedApi
internal inline fun toSupplier(crossinline function: () -> String): Supplier<String> = Supplier { function.invoke() }

@PublishedApi
internal fun LogLevel.toJavaLogging(): Level = when (this) {
    LogLevel.INFO -> Level.INFO
    LogLevel.FINEST -> Level.FINEST
    LogLevel.FINER -> Level.FINER
    LogLevel.FINE -> Level.FINE
    LogLevel.CONFIG -> Level.CONFIG
    LogLevel.WARNING -> Level.WARNING
    LogLevel.SEVERE -> Level.SEVERE
    LogLevel.CRITICAL -> Level.SEVERE
    LogLevel.FATAL -> Level.SEVERE
}
