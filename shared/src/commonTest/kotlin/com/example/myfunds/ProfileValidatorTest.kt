package com.example.myfunds

import com.example.myfunds.Utils.ProfileValidator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProfileValidatorTest {

    @Test
    fun validProfileHasNoErrors() {
        assertTrue(ProfileValidator.validate("Alex Morgan", "").isEmpty())
        assertTrue(ProfileValidator.validate("Alex", "+1 (514) 555-0199").isEmpty())
    }

    @Test
    fun emptyNameIsRejected() {
        assertEquals(1, ProfileValidator.validate("   ", "").size)
    }

    @Test
    fun phoneIsOptionalButMustBeValidWhenGiven() {
        assertTrue(ProfileValidator.validate("Alex", "").isEmpty())
        assertFalse(ProfileValidator.isValidPhone("abc"))
        assertFalse(ProfileValidator.isValidPhone("12345"))
        assertTrue(ProfileValidator.isValidPhone("514-555-0199"))
        assertEquals(1, ProfileValidator.validate("Alex", "12ab").size)
    }

    @Test
    fun imageLinkMustBeHttps() {
        assertTrue(ProfileValidator.isValidImageUrl("https://example.com/me.jpg"))
        assertFalse(ProfileValidator.isValidImageUrl("http://example.com/me.jpg"))
        assertFalse(ProfileValidator.isValidImageUrl("example.com/me.jpg"))
        assertFalse(ProfileValidator.isValidImageUrl("https://exa mple.com/me.jpg"))
        assertFalse(ProfileValidator.isValidImageUrl(""))
    }
}