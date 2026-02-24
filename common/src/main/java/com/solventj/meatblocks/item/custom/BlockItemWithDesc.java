package com.solventj.meatblocks.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class BlockItemWithDesc extends BlockItem {
    public BlockItemWithDesc(Block block, Properties properties, ChatFormatting format) {
        super(block, properties);
        this.format = format;
    }

    public ChatFormatting format;

    @Override
    public void appendHoverText(@NotNull ItemStack stack,
                                @NotNull TooltipContext context,
                                @NotNull TooltipDisplay display,
                                Consumer<Component> tooltipComponents,
                                @NotNull TooltipFlag tooltipFlag
    ) {
        tooltipComponents.accept(Component.translatable(getBlock().getDescriptionId() + ".desc").withStyle(format));
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
    }
}
