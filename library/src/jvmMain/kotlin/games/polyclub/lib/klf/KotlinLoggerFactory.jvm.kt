@file:JvmName("KotlinLoggerFactory")
@file:JvmMultifileClass
package games.polyclub.lib.klf

import org.slf4j.LoggerFactory
import java.lang.invoke.MethodHandles

actual fun KotlinLogger(name: String): KotlinLogger =
    KotlinLoggerSLF4J(name)


actual fun KotlinInlineLogger(name: String): KotlinInlineLogger =
    KotlinInlineLogger(LoggerFactory.getLogger(name))

@Suppress("NOTHING_TO_INLINE")
inline fun KotlinInlineLogger(): KotlinInlineLogger {
    val delegate = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())
    return KotlinInlineLogger(delegate)
}
