package io.github.amelonrind.framecontrol.client;

import io.github.amelonrind.framecontrol.config.Config;
import net.fabricmc.api.ClientModInitializer;

public class FrameControlClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Config.HANDLER.load();
        Config.get().apply();
    }
}
