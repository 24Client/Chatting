package org.polyfrost.chatting.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Options;
import net.minecraft.client.render.Window;
import org.objectweb.asm.Opcodes;
import org.polyfrost.chatting.chat.ChatGuiScale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Window.class)
public class ChatScaleWindowMixin {
    @WrapOperation(
            method = "<init>(Lnet/minecraft/client/Minecraft;)V",
            at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;guiScale:I", opcode = Opcodes.GETFIELD)
    )
    private int chatting$overrideChatGuiScale(Options options, Operation<Integer> original) {
        int override = ChatGuiScale.getActiveScaleOverride();
        return override != ChatGuiScale.NO_OVERRIDE ? override : original.call(options);
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class ChatScaleWindowMixin {
}
//?}
