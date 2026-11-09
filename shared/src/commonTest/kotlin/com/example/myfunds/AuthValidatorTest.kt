package com.example.myfunds

import com.example.myfunds.Utils.AuthValidator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AuthValidatorTest {

    @Test
    fun validRegistrationHasNoErrors() {
        assertTrue(AuthValidator.validateRegistration("El", "el@school.ca", "password1").isEmpty())
    }

    @Test
    fun emptyFieldsAreRejected() {
        assertEquals(3, AuthValidator.validateRegistration("", "", "").size)
        assertEquals(3, AuthValidator.validateRegistration("  ", "   ", "").size)
    }

    @Test
    fun badEmailFormatsAreRejected() {
        listOf("plain", "a@b", "@b.com", "a b@c.com", "a@b .com").forEach {
            assertFalse(AuthValidator.isValidEmail(it), it)
        }
        assertTrue(AuthValidator.isValidEmail("name.last+tag@mail.example.ca"))
    }

    @Test
    fun passwordMustBeAtLeastEightCharacters() {
        assertEquals(1, AuthValidator.validateRegistration("El", "el@school.ca", "1234567").size)
        assertTrue(AuthValidator.validateRegistration("El", "el@school.ca", "12345678").isEmpty())
    }

    @Test
    fun loginNeedsBothFields() {
        assertTrue(AuthValidator.validateLogin("a@b.com", "x").isEmpty())
        assertEquals(1, AuthValidator.validateLogin("", "x").size)
        assertEquals(1, AuthValidator.validateLogin("a@b.com", "").size)
    }
}