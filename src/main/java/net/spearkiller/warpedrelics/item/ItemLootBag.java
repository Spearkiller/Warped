package net.spearkiller.warpedrelics.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.spearkiller.warpedrelics.WarpedRelics;
import net.spearkiller.warpedrelics.effects.ModEffects;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ItemLootBag extends Item {

    private final TagKey<Item> TAG;
    private final int USE_DURATION = 20;
    private final Item DEFAULT_ITEM;

    public ItemLootBag(Rarity rarity, TagKey<Item> tag, Item defaultItem) {
        super(new Item.Properties().rarity(rarity).stacksTo(16));
        this.TAG = tag;
        this.DEFAULT_ITEM = defaultItem;
    }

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
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {

        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public @NotNull ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!(entity instanceof ServerPlayer player)) return stack;

        addItem(player, getItemFromTag(this.TAG, player.getRandom()));

        if (player.gameMode.isCreative()) return stack;
        return stack.consumeAndReturn(stack.getCount()-1, entity);
    }

    private static void addItem(ServerPlayer player, ItemStack stack){
        if (!player.getInventory().add(stack)){
            player.drop(stack, false, true);
        }
    }

    private ItemStack getItemFromTag(TagKey<Item> tag, RandomSource random){
        List<Item> items = BuiltInRegistries.ITEM
                .getTag(tag)
                .map(t -> t.stream()
                        .map(Holder::value)
                        .toList())
                .orElse(List.of());

        if (items.isEmpty()) {
            return DEFAULT_ITEM.getDefaultInstance();
        }

        return items.get(random.nextInt(items.size())).getDefaultInstance();
    }

    /*@Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {

        //If this is running on the client, skip all this.
        if (!(entity instanceof ServerPlayer player) || !(level instanceof ServerLevel sLevel)) return;

        int elapsed = getUseDuration(stack) - remainingUseDuration;
    }*/
}
