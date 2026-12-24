package org.polyfrost.chatting.test

//? if = 1.8.9 {
/*import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.polyfrost.chatting.chat.ChatGuiScale

class ChatGuiScaleTest {

    @Test
    fun `scaleFromOption maps dropdown indices cleanly`() {
        assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.scaleFromOption(0))
        assertEquals(1, ChatGuiScale.scaleFromOption(1))
        assertEquals(2, ChatGuiScale.scaleFromOption(2))
        assertEquals(3, ChatGuiScale.scaleFromOption(3))
        assertEquals(4, ChatGuiScale.scaleFromOption(4))
        assertEquals(5, ChatGuiScale.scaleFromOption(5))
        assertEquals(6, ChatGuiScale.scaleFromOption(6))
        assertEquals(ChatGuiScale.AUTO_SCALE, ChatGuiScale.scaleFromOption(7))
        assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.scaleFromOption(-1))
        assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.scaleFromOption(99))
    }

    @Test
    fun `nested push and pop restores previous scale override`() {
        assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.getActiveScaleOverride())
        assertFalse(ChatGuiScale.isOverridePushed())
        val outer = ChatGuiScale.pushScale(3)
        try {
            assertEquals(3, ChatGuiScale.getActiveScaleOverride())
            assertTrue(ChatGuiScale.isOverridePushed())
            val inner = ChatGuiScale.pushScale(ChatGuiScale.NO_OVERRIDE)
            try {
                assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.getActiveScaleOverride())
                assertFalse(ChatGuiScale.isOverridePushed())
            } finally {
                ChatGuiScale.popOverride(inner)
            }
            assertEquals(3, ChatGuiScale.getActiveScaleOverride())
        } finally {
            ChatGuiScale.popOverride(outer)
        }
        assertEquals(ChatGuiScale.NO_OVERRIDE, ChatGuiScale.getActiveScaleOverride())
    }

    @Test
    fun `vanilla scale factor matches 1_8_9 Window rules`() {
        // 1920x1080 at scale 2 -> 2, scale 3 -> 3, auto (0) -> 4 (1920/5=384>=320, 1080/5=216<240)
        assertEquals(2, ChatGuiScale.computeVanillaScaleFactor(1920, 1080, 2, false))
        assertEquals(3, ChatGuiScale.computeVanillaScaleFactor(1920, 1080, 3, false))
        assertEquals(4, ChatGuiScale.computeVanillaScaleFactor(1920, 1080, 0, false))
        // Unicode drops odd scale > 1 down by 1
        assertEquals(2, ChatGuiScale.computeVanillaScaleFactor(1920, 1080, 3, true))
        // Small window clamps scale to fit >= 320x240
        assertEquals(2, ChatGuiScale.computeVanillaScaleFactor(854, 480, 4, false))
    }

    @Test
    fun `chat scale composes cleanly with vanilla chatScale slider`() {
        assertEquals(2.25f, ChatGuiScale.effectiveMessageScale(3, 0.75f), 0.0001f)
        assertEquals(3.0f, ChatGuiScale.effectiveMessageScale(3, 1.0f), 0.0001f)
        assertEquals(1.5f, ChatGuiScale.effectiveMessageScale(3, 0.5f), 0.0001f)
    }

    @Test
    fun `width and height clamp cleanly on small viewports without affecting normal ones`() {
        // 1920x1080 at scale 3 -> 640x360: vanilla 320x180 at 75% fits completely unclamped
        assertEquals(320, ChatGuiScale.clampChatWidth(320, 640))
        assertEquals(180, ChatGuiScale.clampChatHeight(180, 360, 0.75f))

        // Tiny scaled viewport 260x140 at 100% chatScale: clamps cleanly
        assertEquals(252, ChatGuiScale.clampChatWidth(320, 260))
        assertEquals(100, ChatGuiScale.clampChatHeight(180, 140, 1.0f))

        // Tiny scaled viewport 260x140 at 50% chatScale: 100 / 0.5 = 200 -> 180 still fits!
        assertEquals(180, ChatGuiScale.clampChatHeight(180, 140, 0.5f))
    }

    @Test
    fun `raw mouse coordinates and global-to-chat coord ratio map accurately`() {
        // 1920x1080 -> scale 3 gives 640x360; screen center (960, 540) maps to (320, 179)
        assertEquals(320, ChatGuiScale.mapRawMouseX(960, 1920, 640))
        assertEquals(179, ChatGuiScale.mapRawMouseY(540, 1080, 360))

        // Global scale 2 (960) to Chat scale 3 (640) -> ratio = 2/3
        assertEquals(2.0 / 3.0, ChatGuiScale.globalToChatCoordRatio(960.0, 640.0), 1e-6)
    }
}
*///?}
