package org.polyfrost.chatting.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.render.Window;
import org.polyfrost.chatting.chat.ChatDimensions;
import org.polyfrost.chatting.chat.ChatGuiScale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class ChatScaleMinecraftMixin {
    @Shadow
    public Screen screen;

    @WrapOperation(
            method = "openScreen(Lnet/minecraft/client/gui/screens/Screen;)V",
            at = @At(value = "NEW", target = "(Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/render/Window;")
    )
    private Window chatting$scaleWindowOnOpenScreen(Minecraft mc, Operation<Window> original) {
        int prev = ChatGuiScale.pushOverride(this.screen);
        try {
            return original.call(mc);
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }

    @WrapOperation(
            method = "openScreen(Lnet/minecraft/client/gui/screens/Screen;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;init(Lnet/minecraft/client/Minecraft;II)V")
    )
    private void chatting$scaleInitOnOpenScreen(
            Screen target,
            Minecraft mc,
            int width,
            int height,
            Operation<Void> original
    ) {
        int scale = ChatGuiScale.resolveScale(target);
        if (scale != ChatGuiScale.NO_OVERRIDE) {
            ChatGuiScale.markScaled(target);
        }
        int prev = ChatGuiScale.pushScale(scale);
        try {
            original.call(target, mc, width, height);
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }

    @WrapOperation(
            method = "resize(II)V",
            at = @At(value = "NEW", target = "(Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/render/Window;")
    )
    private Window chatting$scaleWindowOnResize(Minecraft mc, Operation<Window> original) {
        int prev = ChatGuiScale.pushOverride(this.screen);
        try {
            return original.call(mc);
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }

    @WrapOperation(
            method = "resize(II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;resize(Lnet/minecraft/client/Minecraft;II)V")
    )
    private void chatting$scaleResizeOnResize(
            Screen target,
            Minecraft mc,
            int width,
            int height,
            Operation<Void> original
    ) {
        int scale = ChatGuiScale.resolveScale(target);
        if (scale != ChatGuiScale.NO_OVERRIDE) {
            ChatGuiScale.markScaled(target);
        }
        int prev = ChatGuiScale.pushScale(scale);
        try {
            original.call(target, mc, width, height);
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }

    @Inject(method = "resize(II)V", at = @At("TAIL"))
    private void chatting$refreshChatAfterResize(int width, int height, CallbackInfo ci) {
        if (ChatGuiScale.resolveScale() != ChatGuiScale.NO_OVERRIDE) {
            ChatDimensions.INSTANCE.refresh();
        }
    }

    @WrapOperation(
            method = "tick()V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;handleInputs()V")
    )
    private void chatting$scaleInputsOnTick(Screen target, Operation<Void> original) {
        int prev = ChatGuiScale.pushOverride(target);
        try {
            original.call(target);
        } finally {
            ChatGuiScale.popOverride(prev);
        }
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class ChatScaleMinecraftMixin {
}
//?}
