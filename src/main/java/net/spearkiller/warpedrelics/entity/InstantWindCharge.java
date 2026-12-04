package net.spearkiller.warpedrelics.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.windcharge.WindCharge;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.spearkiller.warpedrelics.util.DynamicExplosionDamageCalculator;

import java.util.Optional;
import java.util.function.Function;

//Used for the breeze boots just to make them explode instantly.
//I ain't having none of that 'spawn a falling projectile' nonsense
public class InstantWindCharge extends WindCharge {

    public final Player SPAWNER;
    private static final DynamicExplosionDamageCalculator EXPLOSION_DAMAGE_CALCULATOR;

    private float knockbackMult;

    public InstantWindCharge(Player spawner, Level level, float fallDist) {
        super(spawner, level, spawner.getX(), spawner.getY(), spawner.getZ());
        this.SPAWNER = spawner;
        this.knockbackMult = (float)Math.log(fallDist)/1.75f;
    }

    public void burst(){
        if (this.level().isClientSide()) return;
        if (this.knockbackMult < 0.25f) {
            this.discard();
            return;
        }
        EXPLOSION_DAMAGE_CALCULATOR.setKnockbackMult(knockbackMult);
        this.level().explode(this, (DamageSource)null, EXPLOSION_DAMAGE_CALCULATOR, this.position().x(), this.position().y(), this.position().z(), knockbackMult, false, Level.ExplosionInteraction.TRIGGER, ParticleTypes.GUST_EMITTER_SMALL, ParticleTypes.GUST_EMITTER_LARGE, SoundEvents.WIND_CHARGE_BURST);
        this.discard();
    }

    static {
        EXPLOSION_DAMAGE_CALCULATOR = new DynamicExplosionDamageCalculator(true, false, Optional.of(1f), BuiltInRegistries.BLOCK.getTag(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
    }
}