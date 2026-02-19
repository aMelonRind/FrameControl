package io.github.amelonrind.framecontrol.mixin.client;

import io.github.amelonrind.framecontrol.FrameControl;
import io.github.amelonrind.framecontrol.config.Config;
import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.WindowSettings;
import net.minecraft.client.util.MonitorTracker;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Window.class)
public class MixinWindow {

    @Shadow
    private int framebufferWidth;

    @Shadow
    private int framebufferHeight;

    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lorg/lwjgl/glfw/GLFW;glfwDefaultWindowHints()V"), remap = false)
    private void onDefaultWindowHints() {
        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW.GLFW_FALSE);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void onWindowInit(WindowEventHandler eventHandler, MonitorTracker monitorTracker, WindowSettings settings, String fullscreenVideoMode, String title, CallbackInfo ci) {
        record();
    }

    @Inject(method = "onFramebufferSizeChanged", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/WindowEventHandler;onResolutionChanged()V"))
    private void afterUpdate(long window, int width, int height, CallbackInfo ci) {
        scale();
    }

    @Inject(method = "updateFramebufferSize", at = @At("RETURN"))
    private void afterUpdateFramebufferSize(CallbackInfo ci) {
        scale();
    }

    @Unique
    private void scale() {
        record();
        if (Config.get().enabled) {
            framebufferWidth = (int) (framebufferWidth * Config.get().widthScale);
            framebufferHeight = (int) (framebufferHeight * Config.get().heightScale);
        }
    }

    @Unique
    private void record() {
        FrameControl.realWidth = framebufferWidth;
        FrameControl.realHeight = framebufferHeight;
    }
}
