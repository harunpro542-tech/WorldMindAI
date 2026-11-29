package dev.worldmind.ai.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.worldmind.ai.WorldMindAI;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = WorldMindAI.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    public static final KeyMapping OPEN_AI_MENU = new KeyMapping(
            "key.worldmindai.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K,
            "key.categories.worldmindai"
    );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_AI_MENU);
    }

    private ClientModEvents() {}
}