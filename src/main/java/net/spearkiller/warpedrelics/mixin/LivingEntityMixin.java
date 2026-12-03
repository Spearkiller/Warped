package net.spearkiller.warpedrelics.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.item.ItemTotemOfAscension;
import net.spearkiller.warpedrelics.item.ModItems;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import top.theillusivec4.curios.common.capability.CurioItemHandler;

import javax.annotation.Nullable;
import java.util.List;

@Debug(export=true)
@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @ModifyVariable(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", argsOnly = true, at = @At("HEAD"))
    private MobEffectInstance changeVariable(MobEffectInstance effect) {
        if (!effect.getEffect().value().isBeneficial()) return effect;

        LivingEntity e = (LivingEntity) (Object) this;

        if (!WarpedRelics.hasCurio(e, ModItems.WITCHES_HAT.get()) && !WarpedRelics.hasCurio(e, ModItems.WITCHES_PURSE.get())) return effect;

        return modifyEffect(effect, WarpedRelics.hasCurio(e, ModItems.WITCHES_HAT.get()), WarpedRelics.hasCurio(e, ModItems.WITCHES_PURSE.get()));

    }

    //Holy recursion
    @Unique
    private static MobEffectInstance modifyEffect(
            MobEffectInstance original,
            boolean hasWitchesHat,
            boolean hasWitchesPurse
    ){
        MobEffectInstance copy = new MobEffectInstance(original);
        MobEffectInstanceAccessor ac = (MobEffectInstanceAccessor) copy;
        //Hat adds amplifier because power goes to your head i guess
        //Purse increases duration because mary poppins had that really long ladder i guess?

        if (copy.getEffect().value().isBeneficial()) {
            if (hasWitchesPurse && !copy.isInfiniteDuration()) ac.setDuration(Mth.ceil(copy.getDuration() * 1.5));
            if (hasWitchesHat) ac.setAmplifier(copy.getAmplifier() + 1);
        }
        MobEffectInstance hiddenEffect = ac.getHiddenEffect();
        if (hiddenEffect != null) {
            //I love recursion!!!
            //no but fr until doing this i didnt even know what hidden effects were.
            //Actually I still don't. But I also don't want to break anything.
            ac.setHiddenEffect( modifyEffect(hiddenEffect, hasWitchesHat, hasWitchesPurse) );
        }

        return copy;
    }
}
