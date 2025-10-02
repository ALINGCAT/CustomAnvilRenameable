package io.github.alingcat.customanvilrenameable;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(CustomAnvilRenameableMod.MODID)
public class CustomAnvilRenameableMod {
    public static final String MODID = "customanvilrenameable";

    public CustomAnvilRenameableMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.CommonConfig);
    }
}