package com.survivalflycreative.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryScreenMixin {

    @Redirect(
            method = {"init", "containerTick"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;hasInfiniteItems()Z"
            )
    )
    private boolean survivalflycreative$allowCreativeScreenInSurvival(MultiPlayerGameMode gameMode) {
        if (gameMode.hasInfiniteItems()) {
            return true;
        }
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && !mc.player.isSpectator();
    }
}
