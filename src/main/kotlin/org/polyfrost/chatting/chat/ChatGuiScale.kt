package org.polyfrost.chatting.chat

//? if = 1.8.9 {
/*import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.ChatScreen
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.render.Window
import org.polyfrost.chatting.config.ChattingConfig
import java.lang.ref.WeakReference

object ChatGuiScale {
    const val NO_OVERRIDE = -1
    const val AUTO_SCALE = 0

    @Volatile
    private var activeScaleOverride: Int = NO_OVERRIDE

    private var lastScaledScreen: WeakReference<Screen>? = null

    @JvmStatic
    fun getActiveScaleOverride(): Int = activeScaleOverride

    @JvmStatic
    fun isOverridePushed(): Boolean = activeScaleOverride != NO_OVERRIDE

    @JvmStatic
    fun resolveScale(): Int {
        if (!ChattingConfig.modEnabled) return NO_OVERRIDE
        return scaleFromOption(ChattingConfig.chatGuiScale)
    }

    @JvmStatic
    fun resolveScale(screen: Screen?): Int {
        if (screen !is ChatScreen) return NO_OVERRIDE
        return resolveScale()
    }

    @JvmStatic
    fun scaleFromOption(option: Int): Int = when (option) {
        1 -> 1
        2 -> 2
        3 -> 3
        4 -> 4
        5 -> 5
        6 -> 6
        7 -> AUTO_SCALE
        else -> NO_OVERRIDE
    }

    @JvmStatic
    fun pushOverride(): Int = pushScale(resolveScale())

    @JvmStatic
    fun pushOverride(screen: Screen?): Int = pushScale(resolveScale(screen))

    @JvmStatic
    fun pushScale(scale: Int): Int {
        val previous = activeScaleOverride
        activeScaleOverride = scale
        return previous
    }

    @JvmStatic
    fun popOverride(previous: Int) {
        activeScaleOverride = previous
    }

    @JvmStatic
    fun markScaled(screen: Screen) {
        if (lastScaledScreen?.get() !== screen) {
            lastScaledScreen = WeakReference(screen)
        }
    }

    @JvmStatic
    fun consumeWasScaled(screen: Screen): Boolean {
        if (lastScaledScreen?.get() === screen) {
            lastScaledScreen = null
            return true
        }
        return false
    }

    @JvmStatic
    fun scaledWidth(mc: Minecraft): Int {
        val scale = resolveScale()
        val prev = pushScale(scale)
        return try {
            Window(mc).width
        } finally {
            popOverride(prev)
        }
    }

    @JvmStatic
    fun scaledHeight(mc: Minecraft): Int {
        val scale = resolveScale()
        val prev = pushScale(scale)
        return try {
            Window(mc).height
        } finally {
            popOverride(prev)
        }
    }

    @JvmStatic
    fun globalToChatCoordRatio(mc: Minecraft): Double {
        val chatScale = resolveScale()
        if (chatScale == NO_OVERRIDE) return 1.0
        val prev = pushScale(NO_OVERRIDE)
        val globalWidth: Double
        val chatWidth: Double
        try {
            globalWidth = Window(mc).scaledWidth
            pushScale(chatScale)
            chatWidth = Window(mc).scaledWidth
        } finally {
            popOverride(prev)
        }
        return globalToChatCoordRatio(globalWidth, chatWidth)
    }

    @JvmStatic
    fun computeVanillaScaleFactor(
        displayWidth: Int,
        displayHeight: Int,
        requestedScale: Int,
        unicode: Boolean,
    ): Int {
        val target = if (requestedScale == 0) 1000 else requestedScale
        var factor = 1
        while (factor < target && displayWidth / (factor + 1) >= 320 && displayHeight / (factor + 1) >= 240) {
            factor++
        }
        if (unicode && factor % 2 != 0 && factor != 1) {
            factor--
        }
        return factor
    }

    @JvmStatic
    fun clampChatWidth(configuredWidth: Int, chatScaledWidth: Int): Int {
        if (chatScaledWidth <= 0) return configuredWidth
        val maxWidth = (chatScaledWidth - 8).coerceAtLeast(40)
        return configuredWidth.coerceAtMost(maxWidth)
    }

    @JvmStatic
    fun clampChatHeight(configuredHeight: Int, chatScaledHeight: Int, vanillaChatScale: Float): Int {
        if (chatScaledHeight <= 0 || vanillaChatScale <= 0f) return configuredHeight
        val available = ((chatScaledHeight - 40) / vanillaChatScale).toInt().coerceAtLeast(18)
        return configuredHeight.coerceAtMost(available)
    }

    @JvmStatic
    fun mapRawMouseX(rawMouseX: Int, displayWidth: Int, scaledWidth: Int): Int =
        rawMouseX * scaledWidth / displayWidth.coerceAtLeast(1)

    @JvmStatic
    fun mapRawMouseY(rawMouseY: Int, displayHeight: Int, scaledHeight: Int): Int =
        scaledHeight - rawMouseY * scaledHeight / displayHeight.coerceAtLeast(1) - 1

    @JvmStatic
    fun effectiveMessageScale(chatGuiScaleFactor: Int, vanillaChatScale: Float): Float =
        chatGuiScaleFactor * vanillaChatScale

    @JvmStatic
    fun globalToChatCoordRatio(globalScaledWidth: Double, chatScaledWidth: Double): Double =
        if (globalScaledWidth <= 0.0 || chatScaledWidth <= 0.0) 1.0 else chatScaledWidth / globalScaledWidth
}
*///?}
