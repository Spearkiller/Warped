package net.spearkiller.warpedrelics.item;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.component.ModDataComponents;
import net.spearkiller.warpedrelics.effects.ModEffects;

import java.util.List;

public class ItemWarpShard extends Item {

    public static final int USE_DURATION = 60;

    public ItemWarpShard() {
        super(new Properties()
                .stacksTo(1));
    }

    // ------------------------------------------------------
    // Methods from Item Class
    // ------------------------------------------------------

    @Override
    public boolean isFoil(ItemStack stack) {

        return stack.has(ModDataComponents.COORDINATES) && stack.has(ModDataComponents.DIMENSION);

    }

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return USE_DURATION;
    }

    public int getUseDuration(ItemStack stack) {
        return USE_DURATION;
    }


    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {


        ItemStack stack = player.getItemInHand(hand);
        //Item is not attuned to any position
        if ((!stack.getItem().isFoil(player.getItemInHand(hand)))){
            if (!player.isCrouching()) {
                stack.set(ModDataComponents.COORDINATES, player.getOnPos().above());
                stack.set(ModDataComponents.DIMENSION, level.dimension().location());

                player.getCooldowns().addCooldown(this, 20);
                level.playSound(player, player.blockPosition().above(), SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.PLAYERS, 1f, 1f);
                return InteractionResultHolder.consume(player.getItemInHand(hand));
            }
            else {
                return InteractionResultHolder.pass(stack);
            }
        }
        //Item is attuned
        else{
            if (player.isCrouching()){
                stack.remove(ModDataComponents.COORDINATES);
                stack.remove(ModDataComponents.DIMENSION);
                level.playSound(player, player.blockPosition().above(), SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.PLAYERS, 1f, 0.5f);
                return InteractionResultHolder.consume(player.getItemInHand(hand));
            }
        }

        if (player.hasEffect(ModEffects.WARP_SICKESS)){
            player.displayClientMessage(Component.translatable("info.warpedrelics.warp_shard.use_cancelled_by_warp_sickness")
                    .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC), true);
            player.getCooldowns().addCooldown(this, 20);
            return InteractionResultHolder.consume(player.getItemInHand(hand));
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {

        if (!(entity instanceof ServerPlayer player)) return stack;
        if (!this.isFoil(stack)){
            player.displayClientMessage(Component.translatable("info.warpedrelics.warp_shard.malformed_data")
                    .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC), true);
            player.getCooldowns().addCooldown(this, 20);
            return stack;
        }

        if (!tryUse((ServerLevel) level, player, stack)) {
            player.getCooldowns().addCooldown(this, 20);
            return stack;
        }

        ResourceKey<Level> spawnDimension = ResourceKey.create(
                Registries.DIMENSION,
                ResourceLocation.parse(stack.get(ModDataComponents.DIMENSION).toString())
        );
        Vec3 pos = stack.get(ModDataComponents.COORDINATES).getCenter();
        ServerLevel sLevel = (ServerLevel) player.level();
        ServerLevel targetDimension = player.getServer().getLevel(spawnDimension);

        AbstractMirror.trySpawnParticles(level, entity, ParticleTypes.END_ROD, 30, true);

        //BlockPos oldCoords = new BlockPos((int)homeCoords.x, (int)homeCoords.y, (int)homeCoords.z);
        level.playSound(null, player.blockPosition(), SoundEvents.PORTAL_TRAVEL, SoundSource.PLAYERS, 0.2f, 1.5f);
        sLevel.gameEvent(GameEvent.RESONATE_15, player.blockPosition(), GameEvent.Context.of(player));

        player.teleportTo(targetDimension, pos.x(), pos.y(), pos.z(), player.getYRot(), player.getXRot());

        level.playSound(null, stack.get(ModDataComponents.COORDINATES), SoundEvents.PORTAL_TRAVEL, SoundSource.PLAYERS, 0.2f, 1.5f);
        sLevel.gameEvent(GameEvent.RESONATE_15, pos, GameEvent.Context.of(player));
        AbstractMirror.trySpawnParticles(level, entity, pos, ParticleTypes.END_ROD, 30, true);

        if (!player.gameMode.getGameModeForPlayer().equals(GameType.CREATIVE)) {
            player.addEffect(new MobEffectInstance(
                ModEffects.WARP_SICKESS,
                player.level().getGameRules().getRule(WarpedRelics.WARP_SHARD_WARP_SICKNESS_DURATION).get() * 20,
                0,
                false,
                false)
            );
            player.getCooldowns().addCooldown(this, 20);
            return stack.copyWithCount(stack.getCount()-1);
        }

        player.getCooldowns().addCooldown(this, 20);
        return stack;
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext context, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {

        if (context.level() == null) {
            super.appendHoverText(pStack, context, pTooltipComponents, pIsAdvanced);
            return;
        }

        int duration = context.level().getGameRules().getRule(WarpedRelics.RECALL_POTION_WARP_SICKNESS_DURATION).get() * 20;
        if (duration > 0) PotionContents.addPotionTooltip(
                List.of(new MobEffectInstance(ModEffects.WARP_SICKESS, duration, 0)),
                pTooltipComponents::add,
                1.0f, 20.0f
        );

        if (Screen.hasShiftDown()){
            pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.warp_shard.tooltip_info"));
            if (this.isFoil(pStack)) {
                if (!context.level().getGameRules().getBoolean(WarpedRelics.WARP_SHARD_ALLOW_CROSS_DIMENSION))
                    pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.generic_toolip.no_interdimensional_travel").withStyle(ChatFormatting.YELLOW, ChatFormatting.ITALIC));
                pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.warp_shard.how_to_cancel").withStyle(ChatFormatting.YELLOW, ChatFormatting.ITALIC));
            }
        }
        else {
            pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.generic_toolip.hold_shift").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        }
        super.appendHoverText(pStack, context, pTooltipComponents, pIsAdvanced);

    }

    // ------------------------------------------------------
    // Custom methods
    // ------------------------------------------------------

    /**
     * Checks if the player meets all the criteria to teleport.
     *
     * @param sLevel
     * @param player
     * @return
     */
    protected boolean tryUse(ServerLevel sLevel, ServerPlayer player, ItemStack item){

        ResourceKey<Level> curLevel = sLevel.dimension();

        ResourceKey<Level> spawnDimension = ResourceKey.create(
                Registries.DIMENSION,
                ResourceLocation.parse(item.get(ModDataComponents.DIMENSION).toString())
        );


        // If spawn is in a different dimension
        if ((!sLevel.getGameRules().getBoolean(WarpedRelics.WARP_SHARD_ALLOW_CROSS_DIMENSION)) && !spawnDimension.equals(curLevel)){
            player.displayClientMessage(Component.translatable("info.warpedrelics.potion_recall.wrong_dimension").withStyle(ChatFormatting.DARK_AQUA, ChatFormatting.ITALIC), true);
            player.getCooldowns().addCooldown(this, 20);
            return false;
        }

        return true;
    }


}
