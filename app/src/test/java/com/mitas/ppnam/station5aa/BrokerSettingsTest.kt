package com.mitas.ppnam.station5aa

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Broker configuration mirrors Station 2's AppSettings: out of the box every handheld points at
 * the Mitas site broker (mqtt://10.50.50.1:1883, no TLS) with the site's default credential.
 */
class BrokerSettingsTest {

    @Test
    fun `defaults point at the Mitas site broker over plain mqtt with its credential`() {
        val settings = BrokerSettings()
        assertEquals("10.50.50.1", settings.host)
        assertEquals(1883, settings.port)
        assertFalse(settings.useWebSocket)
        assertFalse(settings.useTls)
        assertEquals("Mitas", settings.username)
        assertEquals("Mit@s007", settings.password)
    }

    @Test
    fun `a fresh install has the default broker credential`() {
        assertTrue(BrokerSettings().hasBrokerCredential)
    }

    @Test
    fun `a username without a password is not a credential`() {
        assertFalse(BrokerSettings(username = "scanner_7", password = "").hasBrokerCredential)
    }

    @Test
    fun `a password without a username is not a credential`() {
        assertFalse(BrokerSettings(username = "", password = "s3cret").hasBrokerCredential)
    }

    @Test
    fun `both username and password make a credential`() {
        assertTrue(BrokerSettings(username = "scanner_7", password = "s3cret").hasBrokerCredential)
    }

    @Test
    fun `blank whitespace credentials do not count`() {
        assertFalse(BrokerSettings(username = "  ", password = "  ").hasBrokerCredential)
    }

    @Test
    fun `parsePort accepts a valid port`() {
        assertEquals(443, BrokerSettings.parsePort("443"))
    }

    @Test
    fun `parsePort trims surrounding whitespace`() {
        assertEquals(1883, BrokerSettings.parsePort(" 1883 "))
    }

    @Test
    fun `parsePort rejects zero`() {
        assertNull(BrokerSettings.parsePort("0"))
    }

    @Test
    fun `parsePort rejects ports above 65535`() {
        assertNull(BrokerSettings.parsePort("65536"))
    }

    @Test
    fun `parsePort rejects non-numeric input`() {
        assertNull(BrokerSettings.parsePort("abc"))
    }

    @Test
    fun `parsePort rejects empty input`() {
        assertNull(BrokerSettings.parsePort(""))
    }
}
