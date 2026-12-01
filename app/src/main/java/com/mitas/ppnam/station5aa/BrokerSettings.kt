package com.mitas.ppnam.station5aa

/**
 * Broker configuration, mirroring Station 2's AppSettings.
 *
 * ### Default broker: the Mitas site broker
 *
 * A freshly installed handheld connects to the site broker — `mqtt://10.50.50.1:1883`, plain TCP
 * (no WebSocket, no TLS) — as `Mitas`, without being configured by hand. Every field stays
 * editable in Settings, and a value saved there wins over these defaults. Be aware of what the
 * default credential trades away: it is an APK constant shipped to every device, readable by
 * anyone who unpacks the APK, so it is only as safe as the broker ACL behind it.
 *
 * The password is never persisted in this form. [SecureCredentialStore] holds it encrypted under
 * an Android Keystore key; this field carries it in memory only, between being read out of that
 * store and being handed to the MQTT client.
 */
data class BrokerSettings(
    val host: String = "10.50.50.1",
    val port: Int = 1883,
    val useWebSocket: Boolean = false,
    val useTls: Boolean = false,
    val username: String = "Mitas",
    val password: String = "Mit@s007",
) {
    /** True once this handheld has been provisioned with its own broker credential. */
    val hasBrokerCredential: Boolean
        get() = username.isNotBlank() && password.isNotBlank()

    companion object {
        /** Parses a port field, or null when it is not a valid TCP port (1–65535). */
        fun parsePort(text: String): Int? =
            text.trim().toIntOrNull()?.takeIf { it in 1..65535 }
    }
}
