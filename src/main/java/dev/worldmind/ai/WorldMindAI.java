package dev.worldmind.ai;

import dev.worldmind.ai.config.AiConfig;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(WorldMindAI.MOD_ID)
public final class WorldMindAI {
    public static final String MOD_ID = "worldmindai";

    public WorldMindAI() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, AiConfig.SERVER_SPEC);
    }
}