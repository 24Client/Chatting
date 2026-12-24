package org.polyfrost.chatting.chat

/**
 * Helpers for transforming copied chat message text (such as stripping the sender prefix
 * when Shift-copying a chat message).
 */
object ChatCopyText {

    private val FORMATTING_CODES = Regex("§[0-9a-zA-Z]")

    private val OPTIONAL_TIMESTAMP = "(?:\\[\\d{1,2}:\\d{2}(?::\\d{2})?\\]\\s*)?"

    /**
     * Vanilla / angle-bracket sender prefix, e.g.:
     * `<joelheath24> hello`, `[12:34] <joelheath24> hello`, `[Admin] <[VIP] joelheath24> hello`
     */
    private val ANGLE_BRACKET_PREFIX = Regex(
        "^$OPTIONAL_TIMESTAMP(?:\\[[^\\]]+\\]\\s*)*<[^>]+>\\s+",
    )

    /**
     * Channel / PM sender prefixes (Hypixel & common servers), e.g.:
     * `Guild > [MVP+] joelheath24 [OFFICER]: hello`, `Party > Steve: gg`,
     * `Co-op > Alex: hi`, `From [VIP+] joelheath24: hey`, `To Steve: hey`
     */
    private val CHANNEL_OR_PM_PREFIX = Regex(
        "^$OPTIONAL_TIMESTAMP(?:(?:Guild|Officer|Party|Co-op|SkyBlock Co-op|Shout|All|Team)\\s*>\\s*[^:]+|(?:From|To)\\s+(?:\\[[^\\]]+\\]\\s*)*[A-Za-z0-9_]{1,16}(?:\\s+\\[[^\\]]+\\])?):\\s+",
        RegexOption.IGNORE_CASE,
    )

    /**
     * Ranked / bracketed-prefix colon format (Hypixel lobby/game chat, Bukkit/Essentials), e.g.:
     * `[MVP+] joelheath24: hello`, `[123✫] [VIP] Steve [TAG]: hello`, `[RED] joelheath24: rush`
     */
    private val RANKED_COLON_PREFIX = Regex(
        "^$OPTIONAL_TIMESTAMP(?:\\[[^\\]]+\\]\\s+)+[A-Za-z0-9_]{1,16}(?:\\s+\\[[^\\]]+\\])?:\\s+",
    )

    private val TIMESTAMP_ONLY = Regex("^$OPTIONAL_TIMESTAMP")

    /**
     * Strips the leading sender/username prefix from a chat message if one is recognized,
     * preserving formatting codes attached to the message body when present.
     *
     * Messages without a recognized sender prefix (e.g. server announcements such as
     * `-- GUILD: Epic awesome guild --`) are returned unchanged.
     */
    @JvmStatic
    fun stripSenderPrefix(text: String, knownSender: String?): String {
        if (text.isEmpty()) return text
        val plain = FORMATTING_CODES.replace(text, "")
        val plainPrefixLen = findPrefixLength(plain, knownSender)
        if (plainPrefixLen <= 0 || plainPrefixLen >= plain.length) return text
        if (plain.substring(plainPrefixLen).isBlank()) return text

        val rawStart = mapPlainIndexToRaw(text, plainPrefixLen)
        return if (rawStart in 1 until text.length) text.substring(rawStart) else text
    }

    private fun findPrefixLength(plain: String, knownSender: String?): Int {
        ANGLE_BRACKET_PREFIX.find(plain)?.let { return it.range.last + 1 }
        CHANNEL_OR_PM_PREFIX.find(plain)?.let { return it.range.last + 1 }
        RANKED_COLON_PREFIX.find(plain)?.let { return it.range.last + 1 }

        if (!knownSender.isNullOrEmpty()) {
            val escaped = Regex.escape(knownSender)
            val knownPattern = Regex(
                "^${TIMESTAMP_ONLY.pattern}$escaped(?:\\s+\\[[^\\]]+\\])?:\\s+",
                RegexOption.IGNORE_CASE,
            )
            knownPattern.find(plain)?.let { return it.range.last + 1 }
        }

        return 0
    }

    /**
     * Advances through [raw] past [plainCount] non-formatting characters so formatting codes
     * immediately preceding the remaining message body are preserved.
     */
    private fun mapPlainIndexToRaw(raw: String, plainCount: Int): Int {
        var i = 0
        var seen = 0
        while (i < raw.length && seen < plainCount) {
            if (raw[i] == '§' && i + 1 < raw.length) {
                i += 2
            } else {
                seen++
                i++
            }
        }
        return i
    }
}
