@file:JvmName("KotlinLoggerFactory")
package games.polyclub.lib.klf

import org.slf4j.LoggerFactory

actual fun KotlinLogger(name: String): KotlinLogger =
    KotlinLoggerSLF4J(name)


actual fun KotlinInlineLogger(name: String): KotlinInlineLogger =
    KotlinInlineLogger(LoggerFactory.getLogger(name))
