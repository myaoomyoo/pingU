package com.pingu.common

import org.junit.Test
import org.junit.Assert.assertEquals

class UserTest {

    @Test
    fun testUserProperties() {
        val user = User(id = "123", username = "testuser")
        assertEquals("123", user.id)
        assertEquals("testuser", user.username)
    }
}
