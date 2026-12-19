package games.polyclub.lib.klf

import org.slf4j.Logger
import java.lang.reflect.Proxy

internal data class Slf4jCall(val method: String, val message: String?, val throwable: Throwable?)

internal class RecordingSlf4j(enabled: Set<String>) {
    val calls = mutableListOf<Slf4jCall>()

    val logger: Logger = Proxy.newProxyInstance(
        Logger::class.java.classLoader,
        arrayOf(Logger::class.java),
    ) { _, method, args ->
        when (method.name) {
            "isTraceEnabled", "isDebugEnabled", "isInfoEnabled", "isWarnEnabled", "isErrorEnabled" ->
                method.name in enabled
            "trace", "debug", "info", "warn", "error" -> {
                calls += Slf4jCall(method.name, args?.getOrNull(0) as? String, args?.getOrNull(1) as? Throwable)
                null
            }
            else -> null
        }
    } as Logger

    companion object {
        val ALL_ENABLED = setOf(
            "isTraceEnabled", "isDebugEnabled", "isInfoEnabled", "isWarnEnabled", "isErrorEnabled",
        )
    }
}
