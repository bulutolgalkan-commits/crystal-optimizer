package dev.cpvp.crystaloptimizer.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Crystal optimizer: after the attack packet has been sent, remove the end crystal
 * on the client immediately instead of waiting for the server's entity-removal packet.
 * It never attacks or places anything by itself; it only reacts to YOUR hit.
 */
@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {

    @Inject(method = "attackEntity", at = @At("TAIL"))
    private void crystaloptimizer$predictBreak(PlayerEntity player, Entity target, CallbackInfo ci) {
        if (!(target instanceof EndCrystalEntity crystal)) return;
        if (crystal.isRemoved()) return;
        if (player.isSpectator()) return;

        // Weakness can make your hit do 0 damage, in which case the server won't break
        // the crystal. Don't remove it locally in that case (would cause a ghost-break).
        if (player.getAttributeValue(EntityAttributes.ATTACK_DAMAGE) <= 0.0) return;

        crystal.setRemoved(Entity.RemovalReason.KILLED);
        crystal.onRemoved();
    }
}
