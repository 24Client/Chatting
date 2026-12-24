package org.polyfrost.chatting.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GameGui;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.render.Window;
import net.minecraft.client.render.platform.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.polyfrost.chatting.chat.ChatGuiScale;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameGui.class)
public class ChatScaleGameGuiMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(
            method = "render(F)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/ChatComponent;render(I)V")
    )
    private void chatting$renderChatHistoryWithOverrideScale(ChatComponent chat, int ticks, Operation<Void> original) {
        int scaleOverride = ChatGuiScale.resolveScale();
        if (scaleOverride == ChatGuiScale.NO_OVERRIDE) {
            original.call(chat, ticks);
            return;
        }

        int prev = ChatGuiScale.pushScale(scaleOverride);
        try {
            Window window = new Window(this.minecraft);
            GlStateManager.matrixMode(GL11.GL_PROJECTION);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.ortho(0.0, window.getScaledWidth(), window.getScaledHeight(), 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(GL11.GL_MODELVIEW);
            GlStateManager.pushMatrix();
            GlStateManager.loadIdentity();
            GlStateManager.translatef(0.0f, 0.0f, -2000.0f);
            GlStateManager.translatef(0.0f, (float) (window.getHeight() - 48), 0.0f);
            try {
                original.call(chat, ticks);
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
public class ChatScaleGameGuiMixin {
}
//?}
