package com.example.a4pdaupdatechecker

import org.junit.Test
import org.junit.Assert.*

class VersionComparisonTest {

    @Test
    fun testIsUpdateAvailable() {
        assertFalse(UpdateChecker.isUpdateAvailable("1.20.4", "1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable("1.20.4", "v1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable("v1.20.4", "1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable("0.1-8969", "0.1-8969-g611bb8fb4"))
        assertFalse(UpdateChecker.isUpdateAvailable("2.2n", "v2.2n-4248"))
        assertTrue(UpdateChecker.isUpdateAvailable("2.2o", "2.2n"))
        assertTrue(UpdateChecker.isUpdateAvailable("1.20.5", "1.20.4"))
        assertTrue(UpdateChecker.isUpdateAvailable("2.0.0", "1.9.9"))
        assertFalse(UpdateChecker.isUpdateAvailable("1.20.4", "1.20.5"))
        assertTrue(UpdateChecker.isUpdateAvailable("1.21", "1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable("1.20", "1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable("1.20.4 (stable)", "v1.20.4"))
        assertFalse(UpdateChecker.isUpdateAvailable(null, "1.0"))
        assertFalse(UpdateChecker.isUpdateAvailable("1.0", null))
    }
}