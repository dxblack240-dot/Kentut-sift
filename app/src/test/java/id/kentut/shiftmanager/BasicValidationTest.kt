package id.kentut.shiftmanager

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BasicValidationTest {
    @Test
    fun companyNameMustNotBeBlank() {
        assertFalse("   ".isNotBlank())
        assertTrue("KENTUT Company".isNotBlank())
    }
}
