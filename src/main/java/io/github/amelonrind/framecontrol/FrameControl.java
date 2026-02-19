package io.github.amelonrind.framecontrol;

import net.fabricmc.api.ModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FrameControl implements ModInitializer {
    public static final String MOD_ID = "frame_control";
    public static final Logger LOGGER = LogManager.getLogger(FrameControl.class);

    public static int realWidth = 1280;
    public static int realHeight = 720;

    @Override
    public void onInitialize() {
    }
}
