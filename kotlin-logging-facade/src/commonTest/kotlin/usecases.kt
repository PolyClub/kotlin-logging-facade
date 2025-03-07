import games.polyclub.lib.klf.KotlinInlineLogger

private suspend fun useCases() {
    val log = KotlinInlineLogger("useCases")
    log.info { "Calling suspend: ${someSuspendFun()}" }
}

private suspend fun someSuspendFun() = Unit