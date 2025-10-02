package io.github.alingcat.customanvilrenameable;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.ArrayList;
import java.util.List;

public class Config {
    public static ForgeConfigSpec CommonConfig;
    public static ForgeConfigSpec.BooleanValue BlacklistMode;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> ItemsList;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> ModsList;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.comment("General Setting").push("general");
        BlacklistMode = builder.comment("If it's true, the custom items can't rename in anvil.").
                comment("If it's false, the custom items can rename in anvil but others can't.").define("blacklist_mode", true);
        ItemsList = builder.comment("e.g. ['minecraft:bone']")
                .defineListAllowEmpty("items_list", new ArrayList<String>(), args -> true);
        ModsList = builder.comment("e.g. ['bountifulbaubles']")
                .defineListAllowEmpty("mods_list", new ArrayList<String>(), args -> true);
        builder.pop();
        CommonConfig = builder.build();
    }
}
