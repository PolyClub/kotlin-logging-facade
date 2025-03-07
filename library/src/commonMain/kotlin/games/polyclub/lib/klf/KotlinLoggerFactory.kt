@file:JvmName("KotlinLoggerFactory")
package games.polyclub.lib.klf

import kotlin.jvm.JvmName
import kotlin.reflect.KClass

expect fun KotlinLogger(name: String): KotlinLogger
expect fun KotlinInlineLogger(name: String): KotlinInlineLogger

fun KotlinLogger(kClass: KClass<*>): KotlinLogger {
    return KotlinLogger(kClass.qualifiedName ?: "APP")
}

fun KotlinInlineLogger(kClass: KClass<*>): KotlinInlineLogger {
    return KotlinInlineLogger(kClass.qualifiedName ?: "APP")
}
