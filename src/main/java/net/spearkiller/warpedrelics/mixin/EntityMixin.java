package net.spearkiller.warpedrelics.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.entity.InstantWindCharge;
import net.spearkiller.warpedrelics.item.ModItems;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export=true)
@Mixin(Entity.class)
public class EntityMixin {

    /*@Inject(method = "ignoreExplosion", at = @At("HEAD"), cancellable = true)
    public void ignoreExplosion(Explosion explosion, CallbackInfoReturnable<Boolean> ci) {
        if ((Object) this instanceof Player player) {
            if (WarpedRelics.hasCurio(player, ModItems.BREEZE_BOOTS.get())) {
                if (explosion.getDirectSourceEntity() instanceof InstantWindCharge) {
                    ci.setReturnValue(true);
                }
            }
        }
    }*/


    @Inject(method = "checkFallDamage", at = @At("HEAD"))
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos, CallbackInfo ci) {
        if (onGround) {

            Entity e = (Entity) (Object) this;
            if (!(e instanceof ServerPlayer player)) return;

            if (player.fallDistance < 3) return;
            if (player.isCrouching()) return;

            float knockbackMult = player.fallDistance;//(float)Math.log(player.fallDistance);

            if (player.level().isClientSide()) return;
            if (!WarpedRelics.hasCurio(player, ModItems.BREEZE_BOOTS.get()) && !WarpedRelics.hasCurio(player, ModItems.GOLDEN_BREEZE_BOOTS.get())) return;

            InstantWindCharge wind = new InstantWindCharge(player, player.level(), knockbackMult);
            wind.burst();


        }
    }


}
