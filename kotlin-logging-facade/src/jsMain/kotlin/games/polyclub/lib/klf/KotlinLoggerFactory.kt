package games.polyclub.lib.klf

actual fun KotlinLogger(name: String): KotlinLogger = KotlinLoggerSimple(name)
actual fun KotlinInlineLogger(name: String): KotlinInlineLogger = KotlinInlineLogger(KotlinLogger(name))
