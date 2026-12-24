package org.polyfrost.chatting.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Window;
import net.minecraft.client.render.platform.GlStateManager;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import org.polyfrost.chatting.chat.ChatGuiScale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public class ChatScaleGameRendererMixin {
    @Shadow
    private Minecraft minecraft;

    @WrapOperation(
            method = "render(FJ)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;render(IIF)V")
    )
    private void chatting$renderChatScreenWithOverrideScale(
            Screen screen,
            int mouseX,
            int mouseY,
            float tickDelta,
            Operation<Void> original
    ) {
        int scaleOverride = ChatGuiScale.resolveScale(screen);
        if (scaleOverride == ChatGuiScale.NO_OVERRIDE) {
            if (ChatGuiScale.consumeWasScaled(screen)) {
                Window vanillaWindow = new Window(this.minecraft);
                int vanillaWidth = vanillaWindow.getWidth();
                int vanillaHeight = vanillaWindow.getHeight();
                if (screen.width != vanillaWidth || screen.height != vanillaHeight) {
                    screen.resize(this.minecraft, vanillaWidth, vanillaHeight);
                }
            }
            original.call(screen, mouseX, mouseY, tickDelta);
            return;
        }

        ChatGuiScale.markScaled(screen);
        int prev = ChatGuiScale.pushScale(scaleOverride);
        try {
            Window window = new Window(this.minecraft);
            int scaledWidth = window.getWidth();
            int scaledHeight = window.getHeight();
            if (screen.width != scaledWidth || screen.height != scaledHeight) {
                screen.resize(this.minecraft, scaledWidth, scaledHeight);
            }

            int scaledMouseX = ChatGuiScale.mapRawMouseX(Mouse.getX(), this.minecraft.width, scaledWidth);
            int scaledMouseY = ChatGuiScale.mapRawMouseY(Mouse.getY(), this.minecraft.height, scaledHeight);

            GlStateManager.matrixMode(GL11.GL_PROJECTION);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.ortho(0.0, window.getScaledWidth(), window.getScaledHeight(), 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(GL11.GL_MODELVIEW);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.translatef(0.0f, 0.0f, -2000.0f);

            try {
                original.call(screen, scaledMouseX, scaledMouseY, tickDelta);
            } finally {
                GlStateManager.matrixMode(GL11.GL_PROJECTION);
                GlStateManager.popMatrix();
                GlStateManager.matrixMode(GL11.GL_MODELVIEW);
                GlStateManager.popMatrix();
            }
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class ChatScaleGameRendererMixin {
}
//?}
