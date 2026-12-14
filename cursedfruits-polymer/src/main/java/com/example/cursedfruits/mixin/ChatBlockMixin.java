package com.example.cursedfruits.mixin;

import com.example.cursedfruits.FreezeManager;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Пока игрок "заморожен" помидором, молча отбрасываем его чат и команды (/ и T).
 */
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ChatBlockMixin {
    @Shadow
    public ServerPlayer player;

    @Inject(method = "handleChat", at = @At("HEAD"), cancellable = true)
    private void cursedfruits$blockChat(ServerboundChatPacket packet, CallbackInfo ci) {
        if (FreezeManager.isFrozen(this.player.getUUID())) {
            ci.cancel();
        }
    }

    @Inject(method = "handleChatCommand", at = @At("HEAD"), cancellable = true)
    private void cursedfruits$blockCommand(ServerboundChatCommandPacket packet, CallbackInfo ci) {
        if (FreezeManager.isFrozen(this.player.getUUID())) {
            ci.cancel();
        }
    }

    @Inject(method = "handleSignedChatCommand", at = @At("HEAD"), cancellable = true)
    private void cursedfruits$blockSignedCommand(ServerboundChatCommandSignedPacket packet, CallbackInfo ci) {
        if (FreezeManager.isFrozen(this.player.getUUID())) {
            ci.cancel();
        }
    }
}
