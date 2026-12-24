package org.polyfrost.chatting.chat

import net.minecraft.client.Minecraft
import org.polyfrost.chatting.config.ChattingConfig
//? if >=26 {
import net.minecraft.client.gui.GuiGraphicsExtractor as GuiGraphics
//?} else {
/*import net.minecraft.client.gui.GuiGraphics
*///?}

object ChatTabsRenderer {

    data class View(
        val x: Int,
        val y: Int,
        val width: Int,
        val height: Int,
        val name: String,
        val backgroundColor: Int,
        val textColor: Int,
        val textX: Int,
        val textY: Int,
    )

    internal const val HEIGHT = 12
    internal const val LEFT_EDGE = 2
    internal const val BOTTOM_EDGE = 14
    internal const val TAB_GAP = 2

    fun isActive(): Boolean = ChattingConfig.chatTabs && ChatTabs.tabs.isNotEmpty()

    fun tabScale(): Float = ChattingConfig.globalButtonScale

    internal fun toLocalMouseX(mouseX: Double, scale: Double): Double = (mouseX - LEFT_EDGE) / scale

    internal fun toLocalMouseY(mouseY: Double, screenHeight: Int, scale: Double): Double =
        (mouseY - (screenHeight - BOTTOM_EDGE)) / scale

    fun views(mouseX: Int, mouseY: Int): List<View> {
        if (!isActive()) return emptyList()
        val mc = Minecraft.getInstance()
        val font = mc.font
        val scale = tabScale().toDouble()
        val localMouseX = toLocalMouseX(mouseX.toDouble(), scale)
        val localMouseY = toLocalMouseY(mouseY.toDouble(), mc.window.guiScaledHeight, scale)
        val result = ArrayList<View>(ChatTabs.tabs.size)
        var cursor = 0
        for (tab in ChatTabs.tabs) {
            val textWidth = font.width(tab.name)
            val boxX = cursor
            val boxW = textWidth + 4
            val hovered = localMouseX >= boxX && localMouseX < boxX + boxW && localMouseY >= -HEIGHT && localMouseY < 0.0
            result.add(
                View(
                    x = boxX,
                    y = -HEIGHT,
                    width = boxW,
                    height = HEIGHT,
                    name = tab.name,
                    backgroundColor = backgroundColor(hovered),
                    textColor = textColor(tab, hovered),
                    textX = boxX + (boxW - textWidth) / 2,
                    textY = -HEIGHT + (HEIGHT - 8) / 2,
                )
            )
            cursor += boxW + TAB_GAP
        }
        return result
    }

    fun shadow(): Boolean = ChattingConfig.buttonShadow

    fun draw(graphics: GuiGraphics, mouseX: Int, mouseY: Int) {
        val views = views(mouseX, mouseY)
        if (views.isEmpty()) return
        val mc = Minecraft.getInstance()
        val font = mc.font
        val shadow = shadow()
        val scale = tabScale()
        val bottomY = mc.window.guiScaledHeight - BOTTOM_EDGE

        //? if <1.21.6 {
        /*graphics.pose().pushPose()
        graphics.pose().translate(LEFT_EDGE.toFloat(), bottomY.toFloat(), 0f)
        if (scale != 1f) graphics.pose().scale(scale, scale, 1f)
        *///?} else {
        graphics.pose().pushMatrix()
        graphics.pose().translate(LEFT_EDGE.toFloat(), bottomY.toFloat())
        if (scale != 1f) graphics.pose().scale(scale, scale)
        //?}

        for (v in views) {
            if ((v.backgroundColor ushr 24) != 0) {
                graphics.fill(v.x, v.y, v.x + v.width, v.y + v.height, v.backgroundColor)
            }
            //? if >=26 {
            graphics.text(font, v.name, v.textX, v.textY, v.textColor, shadow)
            //?} else {
            /*graphics.drawString(font, v.name, v.textX, v.textY, v.textColor, shadow)
            *///?}
        }

        //? if <1.21.6 {
        /*graphics.pose().popPose()
        *///?} else {
        graphics.pose().popMatrix()
        //?}
    }

    fun click(mouseX: Double, mouseY: Double, shift: Boolean): Boolean {
        if (!isActive()) return false
        val mc = Minecraft.getInstance()
        val font = mc.font
        val scale = tabScale().toDouble()
        val localMouseX = toLocalMouseX(mouseX, scale)
        val localMouseY = toLocalMouseY(mouseY, mc.window.guiScaledHeight, scale)
        if (localMouseY < -HEIGHT || localMouseY >= 0.0) return false
        var cursor = 0
        for (tab in ChatTabs.tabs) {
            val boxW = font.width(tab.name) + 4
            if (localMouseX >= cursor && localMouseX < cursor + boxW) {
                ChatTabs.click(tab, shift)
                return true
            }
            cursor += boxW + TAB_GAP
        }
        return false
    }

    private fun backgroundColor(hovered: Boolean): Int =
        if (hovered) ChattingConfig.chatButtonHoveredBackgroundColor.argb
        else ChattingConfig.chatButtonBackgroundColor.argb

    private fun textColor(tab: ChatTab, hovered: Boolean): Int {
        val selected = ChatTabs.isSelected(tab)
        val rgb = when {
            !selected -> tab.selectedColor ?: ChatTab.SELECTED_COLOR
            hovered -> tab.hoveredColor ?: ChatTab.HOVERED_COLOR
            else -> tab.color ?: ChatTab.COLOR
        }
        // force alpha
        return if (rgb and -0x1000000 == 0) rgb or -0x1000000 else rgb
    }
}
