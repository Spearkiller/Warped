package net.spearkiller.warpedrelics.mixin;

import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MobEffectInstance.class)
public interface MobEffectInstanceAccessor {

    @Accessor("duration")
    void setDuration(int duration);

    @Accessor("amplifier")
    void setAmplifier(int amplifier);

    @Accessor("hiddenEffect")
    MobEffectInstance getHiddenEffect();

    @Accessor("hiddenEffect")
    void setHiddenEffect(MobEffectInstance effect);

}
