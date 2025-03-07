@file:JvmName("KotlinLoggerFactory")
@file:JvmMultifileClass
package games.polyclub.lib.klf

import org.slf4j.LoggerFactory
import java.lang.invoke.MethodHandles
import java.util.logging.Logger
import kotlin.reflect.KClass

actual fun KotlinLogger(name: String): KotlinLogger =
    KotlinLoggerSLF4J(name)


actual fun KotlinInlineLogger(name: String): KotlinInlineLogger =
    KotlinInlineLogger(LoggerFactory.getLogger(name))

@Suppress("NOTHING_TO_INLINE")
inline fun KotlinInlineLogger(): KotlinInlineLogger {
    val delegate = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())
    return KotlinInlineLogger(delegate)
}


fun KotlinLogger(kClass: KClass<*>): KotlinLogger {
    return KotlinLogger(kClass.qualifiedName ?: "APP")
}

fun KotlinInlineLogger(kClass: KClass<*>): KotlinInlineLogger {
    return KotlinInlineLogger(kClass.qualifiedName ?: "APP")
}

@Suppress("NOTHING_TO_INLINE")
inline fun KotlinLoggerSLF4J(): KotlinLoggerSLF4J {
    val delegate = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())
    return KotlinLoggerSLF4J(delegate)
}

@Suppress("NOTHING_TO_INLINE")
inline fun KotlinLoggerJavaLogger(): KotlinLoggerJavaLogger {
    return KotlinLoggerJavaLogger(MethodHandles.lookup().lookupClass().name)
}
