@file:JvmName("KotlinLoggerFactory")
package games.polyclub.lib.klf

import kotlin.jvm.JvmName
import kotlin.reflect.KClass

expect fun KotlinLogger(name: String): KotlinLogger
expect fun KotlinInlineLogger(name: String): KotlinInlineLogger

