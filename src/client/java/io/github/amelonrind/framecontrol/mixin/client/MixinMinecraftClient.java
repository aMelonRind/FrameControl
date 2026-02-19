package io.github.amelonrind.framecontrol.mixin.client;

import io.github.amelonrind.framecontrol.FrameControl;
import io.github.amelonrind.framecontrol.config.Config;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(MinecraftClient.class)
public class MixinMinecraftClient {

    @ModifyArgs(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/Framebuffer;draw(II)V"))
    private void scaleToWindow(Args args) {
        if (Config.get().enabled) {
            args.set(0, FrameControl.realWidth);
            args.set(1, FrameControl.realHeight);
        }
    }
}
