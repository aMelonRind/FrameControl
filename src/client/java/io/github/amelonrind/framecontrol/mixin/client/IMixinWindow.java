package io.github.amelonrind.framecontrol.mixin.client;

import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Window.class)
public interface IMixinWindow {

    @Invoker
    void invokeOnFramebufferSizeChanged(long window, int width, int height);
}
