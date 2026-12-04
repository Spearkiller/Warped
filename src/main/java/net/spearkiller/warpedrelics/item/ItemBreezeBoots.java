package net.spearkiller.warpedrelics.item;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class ItemBreezeBoots extends Item implements ICurioItem {

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    public ItemBreezeBoots(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack pStack, TooltipContext context, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {

        if (Screen.hasShiftDown()){
            pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.item_breeze_boots.info").withStyle(ChatFormatting.ITALIC));
            if (pStack.is(ModItems.GOLDEN_BREEZE_BOOTS))
                pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.item_breeze_boots.info2").withStyle(ChatFormatting.ITALIC).withStyle(ChatFormatting.GOLD));
        }
        else {
            pTooltipComponents.add(Component.translatable("tooltip.warpedrelics.generic_toolip.hold_shift").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        }
        super.appendHoverText(pStack, context, pTooltipComponents, pIsAdvanced);
    }
}
