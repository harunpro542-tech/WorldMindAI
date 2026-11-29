package dev.worldmind.ai.client;

import dev.worldmind.ai.WorldMindAI;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = WorldMindAI.MOD_ID, value = Dist.CLIENT)
public final class ClientForgeEvents {
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) return;
        while (ClientModEvents.OPEN_AI_MENU.consumeClick()) {
            minecraft.setScreen(new AiCallScreen());
        }
    }

    private ClientForgeEvents() {}
}