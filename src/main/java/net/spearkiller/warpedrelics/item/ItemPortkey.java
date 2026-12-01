package net.spearkiller.warpedrelics.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.block.BlockPortstone;
import net.spearkiller.warpedrelics.block.ModBlocks;
import net.spearkiller.warpedrelics.effects.ModEffects;
import org.jetbrains.annotations.NotNull;

public class ItemPortkey extends Item {

    private final String KEY; //Used to retrive data from the player
    private final BlockPortstone PORTSTONE_TYPE;

    public static final int USE_DURATION = 60;
    public final ParticleOptions DUST_TYPE;

    public ItemPortkey(String key, BlockPortstone portstoneType, int particleColour) {
        super(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));
        this.KEY = key;
        this.PORTSTONE_TYPE = portstoneType;
        this.DUST_TYPE = new DustParticleOptions(
                Vec3.fromRGB24(particleColour).toVector3f(), 1.0f
        );
    }

    //A lot of this was pinched from AbstractMirror - I don't know why I've mentioned that given I wrote both of them
    //I guess it's a sign to me that I should find a way to share the code?

    // ------------------------------------------------------
    // Methods from Item Class
    // ------------------------------------------------------

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return USE_DURATION;
    }

    public int getUseDuration(ItemStack stack) {
        return USE_DURATION;
    }

    @Override
    public @NotNull UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) return super.useOn(context);
        if (!(context.getItemInHand().getItem() instanceof ItemPortkey)) return super.useOn(context);

        //Set it to be the correct portstone, if possible
        if (context.getLevel().getBlockState(context.getClickedPos()).is(ModBlocks.PORTSTONE_UNATTUNED)) {
            context.getLevel().setBlock(context.getClickedPos(), this.PORTSTONE_TYPE.defaultBlockState(), 11);
        }

        //Then, do the rest.
        if (context.getLevel().getBlockState(context.getClickedPos()).is(this.PORTSTONE_TYPE)){

            Vec3 pos = context.getClickedPos().getCenter();
            //TODO: Check if the player isn't already attuned to this portstone

            //This means the player has attuned to any portstone of this type
            if (context.getPlayer().getPersistentData().getAllKeys().contains(this.KEY)){
                CompoundTag data = context.getPlayer().getPersistentData().getCompound(this.KEY);

                //Player is already attuned to this
                if (
                    data.getInt("x") == context.getClickedPos().getX() &&
                    data.getInt("y") == context.getClickedPos().getY() &&
                    data.getInt("z") == context.getClickedPos().getZ()
                ){

                    context.getPlayer().displayClientMessage(Component.translatable("info.warpedrelics.portkeys.duplicate_attunement")
                            .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);
                    context.getPlayer().getCooldowns().addCooldown(context.getItemInHand().getItem(), 20);
                    return InteractionResult.SUCCESS;
                }
                else {

                    level.sendParticles(this.DUST_TYPE, pos.x(), pos.y(), pos.z(), 50, 0.5, 0.5, 0.5, 0.1);
                    level.playSound(null, context.getClickedPos(), SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.PLAYERS, 0.2f, 1.5f);

                    //context.getPlayer().getPersistentData().put
                    CompoundTag body = new CompoundTag();
                    body.putString("dimension", context.getLevel().dimension().location().toString());
                    body.putInt("x", context.getClickedPos().getX());
                    body.putInt("y", context.getClickedPos().getY());
                    body.putInt("z", context.getClickedPos().getZ());
                    context.getPlayer().getPersistentData().put(this.KEY, body);

                    WarpedRelics.LOGGER.debug(body.toString());
                }

            }
            else { //The player has not attuned to any portstone
                level.sendParticles(this.DUST_TYPE, pos.x(), pos.y(), pos.z() , 50, 0.5, 0.5, 0.5,0.1 );
                level.playSound(null, context.getClickedPos(), SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.PLAYERS, 0.2f, 1.5f);

                //context.getPlayer().getPersistentData().put
                CompoundTag body = new CompoundTag();
                body.putString("dimension", context.getLevel().dimension().location().toString());
                body.putInt("x", context.getClickedPos().getX());
                body.putInt("y", context.getClickedPos().getY());
                body.putInt("z", context.getClickedPos().getZ());
                context.getPlayer().getPersistentData().put(this.KEY, body);

                WarpedRelics.LOGGER.debug(body.toString());
            }

            context.getPlayer().getCooldowns().addCooldown(context.getItemInHand().getItem(), 20);
            return InteractionResult.SUCCESS;
        }
        //It is a portstone, but isn't the right type.
        else if (context.getLevel().getBlockState(context.getClickedPos()).getBlock() instanceof BlockPortstone){
            context.getPlayer().displayClientMessage(Component.translatable("info.warpedrelics.portkeys.wrong_attunement")
                    .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);
            context.getPlayer().getCooldowns().addCooldown(context.getItemInHand().getItem(), 20);
            return super.useOn(context);
        }

        return super.useOn(context);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {

        if (player.hasEffect(ModEffects.WARP_SICKESS)){
            player.displayClientMessage(Component.translatable("info.warpedrelics.portkeys.use_cancelled_by_warp_sickness")
                    .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC), true);
            player.getCooldowns().addCooldown(this, 20);
            return InteractionResultHolder.consume(player.getItemInHand(hand));
        }

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public @NotNull ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!(entity instanceof ServerPlayer player)) return stack;

        if (!player.getPersistentData().getAllKeys().contains(this.KEY)) return stack;
        CompoundTag data = player.getPersistentData().getCompound(this.KEY);

        ServerLevel sLevel = (ServerLevel) player.level();

        ResourceKey<Level> spawnDimension = ResourceKey.create(
                Registries.DIMENSION,
                ResourceLocation.parse(data.getString("dimension"))
        );

        //Check the player can travel cross-dimensionally
        Vec3 trueSpawnPosition = tryUse(sLevel, player);
        if (trueSpawnPosition == null) {
            return stack;
        }

        BlockPos pos = new BlockPos(
            data.getInt("x"),
            data.getInt("y"),
            data.getInt("z")
        );

        //Successful Teleport Time :>

        // Get the player's spawn dimension.
        ServerLevel targetDimension = player.getServer().getLevel(spawnDimension);

        WarpedRelics.LOGGER.debug(targetDimension.getBlockState(pos).toString());
        WarpedRelics.LOGGER.debug(pos.toString());

        if (!targetDimension.getBlockState(pos).is(this.PORTSTONE_TYPE)){
            player.displayClientMessage(Component.translatable("info.warpedrelics.portkeys.missing_portstone")
                    .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);
            return stack;
        }

        if(!(targetDimension.getBlockState(pos.above()).isAir() && targetDimension.getBlockState(pos.above().above()).isAir())){
            player.displayClientMessage(Component.translatable("info.warpedrelics.portkeys.obstructed_portstone")
                    .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);
            return stack;
        }


        //Spawn particles at old location
        trySpawnParticles(level, entity, DUST_TYPE, 60, true);
        trySpawnParticles(level, entity, ParticleTypes.END_ROD, 30, true);

        pos = pos.offset(0,1,0);

        //Play sounds and emit vibrations at new and old positions.
        level.playSound(null, player.blockPosition(), SoundEvents.PORTAL_TRAVEL, SoundSource.PLAYERS, 0.2f, 1.5f);
        sLevel.gameEvent(GameEvent.RESONATE_15, player.blockPosition(), GameEvent.Context.of(player));

        player.teleportTo(targetDimension, pos.getX() + 0.5f, pos.getY(), pos.getZ() + 0.5f, player.getYRot(), player.getXRot());

        level.playSound(null, pos, SoundEvents.PORTAL_TRAVEL, SoundSource.PLAYERS, 0.2f, 1.5f);
        sLevel.gameEvent(GameEvent.RESONATE_15, pos, GameEvent.Context.of(player));

        if (!player.gameMode.getGameModeForPlayer().equals(GameType.CREATIVE)) {
            player.addEffect(new MobEffectInstance(
                    ModEffects.WARP_SICKESS,
                    player.level().getGameRules().getRule(WarpedRelics.RECALL_POTION_WARP_SICKNESS_DURATION).get() * 20,
                    0,
                    false,
                    false)
            );
        }

        //Spawn particles at new location
        trySpawnParticles(targetDimension, entity, pos.getCenter(), DUST_TYPE, 60, true);
        trySpawnParticles(targetDimension, entity, pos.getCenter(), ParticleTypes.END_ROD, 30, true);

        player.getCooldowns().addCooldown(this, 20);
        return stack;
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {

        //If this is running on the client, skip all this.
        if (!(entity instanceof ServerPlayer player) || !(level instanceof ServerLevel sLevel)) return;

        int elapsed = getUseDuration(stack) - remainingUseDuration;
        int particleCount = Math.min(elapsed / 5, 20);

        trySpawnParticles(level, entity, DUST_TYPE, particleCount, false);

        //this could probably be changed to be client-side only. Whaddaya gonna do?
        if (elapsed % 10 == 0 && remainingUseDuration > 0) {
            sLevel.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.2f, 2.0f);
            sLevel.gameEvent(GameEvent.RESONATE_15, player.position(), GameEvent.Context.of(player));
        }
    }

    // ------------------------------------------------------
    // Methods unique to AbstractMirror
    // ------------------------------------------------------

    /**
     * Checks if the player meets all the criteria to teleport to their home spawn.
     *
     * @param sLevel
     * @param player
     * @return
     */
    protected Vec3 tryUse(ServerLevel sLevel, ServerPlayer player){

        BlockPos spawnPos = player.getRespawnPosition();
        float spawnAngle = player.getRespawnAngle();
        ResourceKey<Level> spawnDimension = player.getRespawnDimension();

        //Check that the player has set their spawnpoint at least once.
        if (spawnPos == null) {
            // Never set a spawn
            player.displayClientMessage(Component.translatable("info.warped.portkeys.missing_or_invalid_portstone")
                    .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);

            player.getCooldowns().addCooldown(this, 20);
            return null;
        }

        // If spawn is in a different dimension
        if (!spawnDimension.equals(sLevel.dimension()) && !sLevel.getGameRules().getBoolean(WarpedRelics.PORTKEY_ALLOW_CROSS_DIMENSION)){
            player.displayClientMessage(Component.translatable( "info.warped.mirrors.wrong_dimension").withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);

            player.getCooldowns().addCooldown(this, 20);
            return null;
        }

        ServerLevel targetDimension = player.getServer().getLevel(spawnDimension);

        // Check the home bed is valid and unobstructed (basically, do we have somewhere we can teleport to?) - Part II
        DimensionTransition ds = player.findRespawnPositionAndUseSpawnBlock(false, DimensionTransition.DO_NOTHING);

        if (ds.missingRespawnBlock()) {
            player.displayClientMessage(Component.translatable("info.warped.mirrors.missing_or_invalid_spawn_point").withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);

            player.getCooldowns().addCooldown(this, 20);
            return null;
        }
        Vec3 trueSpawnPosition = ds.pos();

        //This feels dirty but I cannot think of a better way. I also kinda can't be bothered (It's very late rn!)
        //The clown that is me doing all this and it doesn't actually work :clown:
        int maxCost = Math.max(player.level().getGameRules().getRule(WarpedRelics.PORTKEY_MAX_LEVEL_COST).get(), 0);

        int blocksPerLevel = Math.max(player.level().getGameRules().getRule(WarpedRelics.PORTKEY_BLOCKS_PER_LEVEL_COST).get(), 0);


        //Work out XP cost and check - Unless the player is in creative
        if (!player.gameMode.getGameModeForPlayer().equals(GameType.CREATIVE) && blocksPerLevel > 0) {
            int levelCost = 0;

            //Check for cross-dimensional travel
            if (!spawnDimension.equals(sLevel.dimension()) && player.level().getGameRules().getRule(WarpedRelics.PORTKEY_ALLOW_CROSS_DIMENSION).get()) {
                levelCost = maxCost;
            }

            else if (blocksPerLevel > 0 && maxCost > 0) {
                double distanceFromSpawn = player.position().distanceToSqr(trueSpawnPosition);
                levelCost = (int) Math.min(Math.floor(distanceFromSpawn / Math.pow(blocksPerLevel, 2)), maxCost);
                if (player.experienceLevel < levelCost) {
                    player.displayClientMessage(Component.translatable("info.warpedrelics.portkeys.insufficient_levels").withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC), true);

                    player.getCooldowns().addCooldown(this, 20);
                    return null;
                }
            }

            player.giveExperienceLevels(-levelCost);
        }

        return trueSpawnPosition;
    }

    public static void trySpawnParticles(Level level, LivingEntity entity, ParticleOptions particles, int particleCount, boolean force){
        if (!(entity instanceof ServerPlayer player) || !(level instanceof ServerLevel sLevel)) return;

        sLevel.sendParticles( player, particles, force,player.getX(), player.getY() + 1, player.getZ(),particleCount, 0.5, 0.5, 0.5,0.1 );
    }

    public static void trySpawnParticles(Level level, LivingEntity entity, Vec3 pos, ParticleOptions particles, int particleCount, boolean force){
        if (!(entity instanceof ServerPlayer player) || !(level instanceof ServerLevel sLevel)) return;

        sLevel.sendParticles( player, particles, force, pos.x(), pos.y() + 1, pos.z() ,particleCount, 0.5, 0.5, 0.5,0.1 );
    }

    /*@Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    };*/

}
