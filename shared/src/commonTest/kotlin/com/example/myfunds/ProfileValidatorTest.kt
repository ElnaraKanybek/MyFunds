package com.example.myfunds

import com.example.myfunds.Utils.ProfileValidator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProfileValidatorTest {

    @Test
    fun validProfileHasNoErrors() {
        assertTrue(ProfileValidator.validate("Alex Morgan", "alex@email.com", "").isEmpty())
        assertTrue(ProfileValidator.validate("Alex", "alex@email.com", "+1 (514) 555-0199").isEmpty())
    }

    @Test
    fun emptyNameIsRejected() {
        assertEquals(1, ProfileValidator.validate("   ", "alex@email.com", "").size)
    }

    @Test
    fun invalidEmailIsRejected() {
        assertEquals(1, ProfileValidator.validate("Alex", "alex", "").size)
        assertEquals(1, ProfileValidator.validate("Alex", "", "").size)
    }

    @Test
    fun phoneIsOptionalButMustBeValidWhenGiven() {
        assertTrue(ProfileValidator.validate("Alex", "a@b.co", "").isEmpty())
        assertFalse(ProfileValidator.isValidPhone("abc"))
        assertFalse(ProfileValidator.isValidPhone("12345"))
        assertTrue(ProfileValidator.isValidPhone("514-555-0199"))
        assertEquals(1, ProfileValidator.validate("Alex", "a@b.co", "12ab").size)
    }
}