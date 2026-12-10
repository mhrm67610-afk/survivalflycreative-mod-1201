package com.survivalflycreative.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {

    @Redirect(
            method = {"handleCreativeModeItemAdd", "handleCreativeModeItemDrop"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/GameType;isCreative()Z"
            )
    )
    private boolean survivalflycreative$allowCreativePacketInSurvival(GameType gameType) {
        return gameType.isCreative() || gameType == GameType.SURVIVAL;
    }
}
