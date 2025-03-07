@file:JvmName("KotlinLoggerCompatibility")
package games.polyclub.lib.klf

import kotlin.jvm.JvmName

fun KotlinLogger.warn(e: Throwable? = null, message: () -> String) = warning(e, message)
inline fun KotlinInlineLogger.warn(e: Throwable? = null, crossinline message: () -> String) = warning(e, message)

fun KotlinLogger.error(e: Throwable? = null, message: () -> String) = severe(e, message)
inline fun KotlinInlineLogger.error(e: Throwable? = null, crossinline message: () -> String) = severe(e, message)
