package io.github.amelonrind.framecontrol.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.DoubleFieldControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class ModMenuApiImpl implements ModMenuApi {

    @Contract(value = "_ -> new", pure = true)
    private static @NotNull Text translate(String key) {
        return Text.translatable("frameControl.config.entry." + key);
    }

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return p -> {
            final Config def = Config.HANDLER.defaults();
            final Config cfg = Config.get();
            Text title = Text.translatable("frameControl.config.title");
            return YetAnotherConfigLib.createBuilder()
                    .title(title)
                    .category(ConfigCategory.createBuilder()
                            .name(title)
                            .option(Option.<Boolean>createBuilder()
                                    .name(translate("enabled"))
                                    .binding(def.enabled, () -> cfg.enabled, v -> cfg.enabled = v)
                                    .controller(TickBoxControllerBuilder::create)
                                    .build())
                            .option(Option.<Double>createBuilder()
                                    .name(translate("widthScale"))
                                    .binding(def.widthScale, () -> cfg.widthScale, v -> cfg.widthScale = v)
                                    .controller(DoubleFieldControllerBuilder::create)
                                    .build())
                            .option(Option.<Double>createBuilder()
                                    .name(translate("heightScale"))
                                    .binding(def.heightScale, () -> cfg.heightScale, v -> cfg.heightScale = v)
                                    .controller(DoubleFieldControllerBuilder::create)
                                    .build())
                            .build())
                    .save(() -> {
                        cfg.apply();
                        Config.HANDLER.save();
                    })
                    .build()
                    .generateScreen(p);
        };
    }

}
