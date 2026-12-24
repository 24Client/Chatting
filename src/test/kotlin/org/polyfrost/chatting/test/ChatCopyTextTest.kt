package org.polyfrost.chatting.test

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.chatting.chat.ChatCopyText

class ChatCopyTextTest {

    @Test
    fun `strips vanilla angle-bracket username prefix`() {
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("<joelheath24> hello world!", null))
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("[12:34] <joelheath24> hello world!", null))
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("[Admin] <joelheath24> hello world!", null))
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("<[MVP+] joelheath24> hello world!", null))
    }

    @Test
    fun `strips Hypixel ranked, channel, and private message prefixes`() {
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("[MVP+] joelheath24: hello world!", null))
        assertEquals("glhf", ChatCopyText.stripSenderPrefix("[123✫] [SHOUT] [MVP+] joelheath24: glhf", null))
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("Guild > [MVP+] joelheath24 [OFFICER]: hello world!", null))
        assertEquals("gg", ChatCopyText.stripSenderPrefix("Party > Steve: gg", null))
        assertEquals("come hub", ChatCopyText.stripSenderPrefix("Co-op > [MVP++] Alex: come hub", null))
        assertEquals("hey there", ChatCopyText.stripSenderPrefix("From [VIP+] joelheath24: hey there", null))
        assertEquals("hey back", ChatCopyText.stripSenderPrefix("To joelheath24: hey back", null))
    }

    @Test
    fun `strips bare colon username when sender is known`() {
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("joelheath24: hello world!", "joelheath24"))
        assertEquals("hello world!", ChatCopyText.stripSenderPrefix("[23:14] joelheath24 [GM]: hello world!", "joelheath24"))
    }

    @Test
    fun `leaves server and non-player messages untouched`() {
        assertEquals(
            "-- GUILD: Epic awesome guild --",
            ChatCopyText.stripSenderPrefix("-- GUILD: Epic awesome guild --", null),
        )
        assertEquals(
            "Online Players (42): Alice, Bob",
            ChatCopyText.stripSenderPrefix("Online Players (42): Alice, Bob", null),
        )
        assertEquals(
            "Tip: Use /hub to return to the lobby.",
            ChatCopyText.stripSenderPrefix("Tip: Use /hub to return to the lobby.", null),
        )
        assertEquals(
            "Hello <world> test",
            ChatCopyText.stripSenderPrefix("Hello <world> test", null),
        )
        assertEquals("", ChatCopyText.stripSenderPrefix("", null))
        assertEquals("<joelheath24> ", ChatCopyText.stripSenderPrefix("<joelheath24> ", null))
    }

    @Test
    fun `preserves formatting codes attached to the message body`() {
        assertEquals(
            "§fhello world!",
            ChatCopyText.stripSenderPrefix("§r<§ajoelheath24§r> §fhello world!", null),
        )
        assertEquals(
            "§ehello world!§r",
            ChatCopyText.stripSenderPrefix("§7[§aVIP§7] §ajoelheath24§f: §ehello world!§r", null),
        )
    }
}
