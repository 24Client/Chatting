package org.polyfrost.chatting.test

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.chatting.chat.ChatButtons

class ChatButtonsTest {

    @Test
    fun `default scale matches 12px chat tab height, padding, and edge alignment`() {
        val size = ChatButtons.globalButtonSize(1.0f)
        val iconSize = ChatButtons.globalButtonIconSize(1.0f)
        assertEquals(12, size)
        assertEquals(9, iconSize)
        assertEquals(2, ChatButtons.globalButtonIconOffset(size, iconSize))
        assertEquals(14, ChatButtons.globalButtonStep(size))
        assertEquals(480 - 2 - 12, ChatButtons.globalButtonRightX(480, size))
        assertEquals(270 - 14 - 12, ChatButtons.globalButtonY(270, size))
    }

    @Test
    fun `scaled global buttons clamp cleanly and grow upward and leftward from edges`() {
        assertEquals(9, ChatButtons.globalButtonSize(0.75f))
        assertEquals(9, ChatButtons.globalButtonSize(0.1f))
        assertEquals(18, ChatButtons.globalButtonSize(1.5f))
        assertEquals(24, ChatButtons.globalButtonSize(2.0f))
        assertEquals(30, ChatButtons.globalButtonSize(2.5f))
        assertEquals(30, ChatButtons.globalButtonSize(5.0f))

        val size2x = ChatButtons.globalButtonSize(2.0f)
        val icon2x = ChatButtons.globalButtonIconSize(2.0f)
        assertEquals(18, icon2x)
        assertEquals(3, ChatButtons.globalButtonIconOffset(size2x, icon2x))
        assertEquals(26, ChatButtons.globalButtonStep(size2x))
        assertEquals(480 - 2 - 24, ChatButtons.globalButtonRightX(480, size2x))
        assertEquals(270 - 14 - 24, ChatButtons.globalButtonY(270, size2x))
    }
}
