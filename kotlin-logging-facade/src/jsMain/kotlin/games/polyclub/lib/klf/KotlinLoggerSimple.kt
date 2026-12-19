package games.polyclub.lib.klf

import kotlin.js.Date

class KotlinLoggerSimple(val name: String): KotlinLogger {
    override fun isEnabled(level: LogLevel): Boolean {
        return true
    }

    override fun log(level: LogLevel, e: Throwable?, message: () -> String) {
        val d = Date()
        val timestamp =
            "${d.getMonth() + 1}/${d.getDate()} ${d2(d.getHours())}:${d2(d.getMinutes())}:${d2(d.getSeconds())}.${
                d3(d.getMilliseconds())
            }"
        val str = if (name.isEmpty()) "$level:" else "$level/$name:"
        val header = "$timestamp $str ${message()}"
        val line = if (e == null) header else "$header\n${e.stackTraceToString()}"
        when (level) {
            LogLevel.FINEST, LogLevel.FINER, LogLevel.FINE, LogLevel.CONFIG -> console.log(line)
            LogLevel.INFO -> console.info(line)
            LogLevel.WARNING -> console.warn(line)
            LogLevel.SEVERE, LogLevel.CRITICAL, LogLevel.FATAL -> console.error(line)
        }
    }

    private fun d2(i: Int): String {
        return i.toString().padStart(2, '0')
    }

    private fun d3(i: Int): String {
        return i.toString().padStart(3, '0')
    }
}