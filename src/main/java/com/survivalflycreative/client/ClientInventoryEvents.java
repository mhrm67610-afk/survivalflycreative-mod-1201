package com.survivalflycreative.client;

import com.survivalflycreative.SurvivalFlyCreativeMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.level.GameType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SurvivalFlyCreativeMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientInventoryEvents {

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        if (event.getScreen() instanceof InventoryScreen && !(event.getScreen() instanceof CreativeModeInventoryScreen)) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && mc.gameMode != null
                    && mc.gameMode.getPlayerMode() == GameType.SURVIVAL) {
                event.setNewScreen(new CreativeModeInventoryScreen(
                        mc.player,
                        mc.player.connection.enabledFeatures(),
                        mc.options.operatorItemsTab().get()
                ));
            }
        }
    }
}
