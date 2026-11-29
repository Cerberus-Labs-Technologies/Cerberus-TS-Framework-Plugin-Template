package labs.cerberus.plugins.example.listener

import labs.cerberus.ts.event.EventHandler
import labs.cerberus.ts.event.Listener
import labs.cerberus.ts.event.StateChanged
import java.util.logging.Logger

class ConnectionListener(private val logger: Logger) : Listener {
    @EventHandler
    fun onStateChanged(event: StateChanged) {
        logger.info("Bot-Status: ${event.previous} → ${event.current}")
    }
}
