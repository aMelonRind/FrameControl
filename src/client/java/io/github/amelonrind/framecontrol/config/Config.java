package io.github.amelonrind.framecontrol.config;

import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import io.github.amelonrind.framecontrol.FrameControl;
import io.github.amelonrind.framecontrol.mixin.client.IMixinWindow;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;

import static io.github.amelonrind.framecontrol.FrameControl.LOGGER;

public class Config {
    public static final ConfigClassHandler<Config> HANDLER = ConfigClassHandler.createBuilder(Config.class)
            .id(Identifier.of(FrameControl.MOD_ID, "main"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve(FrameControl.MOD_ID + ".json"))
                    .build())
            .build();

    public static Config get() {
        return HANDLER.instance();
    }

    @SerialEntry
    public boolean enabled = true;
    @SerialEntry
    public double widthScale = 1.0;
    @SerialEntry
    public double heightScale = 1.0;

    public void apply() {
        Window window = MinecraftClient.getInstance().getWindow();
        if (window != null) {
            ((IMixinWindow) (Object) window).invokeOnFramebufferSizeChanged(
                    window.getHandle(),
                    FrameControl.realWidth,
                    FrameControl.realHeight
            );
        }
        LOGGER.info("[Frame Control] applied config");
    }

}

