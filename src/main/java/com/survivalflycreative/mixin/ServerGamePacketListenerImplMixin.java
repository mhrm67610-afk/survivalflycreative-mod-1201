package com.survivalflycreative.mixin;

import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerGamePacketListenerImplMixin {

    @Redirect(
            method = "handleSetCreativeModeSlot",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerPlayerGameMode;isCreative()Z"
            )
    )
    private boolean survivalflycreative$allowCreativeSlotInSurvival(ServerPlayerGameMode gameMode) {
        return gameMode.isCreative() || gameMode.getGameModeForPlayer() == GameType.SURVIVAL;
    }
}
