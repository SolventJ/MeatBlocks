package com.solventj.meatblocks.block;

import com.solventj.meatblocks.Constants;
import com.solventj.meatblocks.item.custom.BlockItemWithDesc;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class FabricModBlocks {

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name),
                block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name),
                new BlockItem(block, new Item.Properties()));
    }


    public static void register() {
        ModBlocks.RAW_BEEF_BLOCK = registerBlock(
                ModBlocks.RAW_BEEF_BLOCK_ID, ModBlocks.createRawBeefBlock());
        ModBlocks.COOKED_BEEF_BLOCK = registerBlock(
                ModBlocks.COOKED_BEEF_BLOCK_ID, ModBlocks.createCoockedBeefBlock());
        ModBlocks.HARD_BEEF = registerBlock(
                ModBlocks.HARD_BEEF_ID, ModBlocks.createHardBeef());
        ModBlocks.HARD_BEEF_STAIRS = registerBlock(
                ModBlocks.HARD_BEEF_STAIRS_ID, ModBlocks.createHardBeefStairs());
        ModBlocks.HARD_BEEF_SLAB = registerBlock(
                ModBlocks.HARD_BEEF_SLAB_ID, ModBlocks.createHardBeefSlab());
        ModBlocks.POLISHED_HARD_BEEF = registerBlock(
                ModBlocks.POLISHED_HARD_BEEF_ID, ModBlocks.createPolishedHardBeef());
        ModBlocks.POLISHED_HARD_BEEF_STAIRS = registerBlock(
                ModBlocks.POLISHED_HARD_BEEF_STAIRS_ID, ModBlocks.createPolishedHardBeefStairs());
        ModBlocks.POLISHED_HARD_BEEF_SLAB = registerBlock(
                ModBlocks.POLISHED_HARD_BEEF_SLAB_ID, ModBlocks.createPolishedHardBeefSlab());

        ModBlocks.RAW_CHICKEN_BLOCK = registerBlock(
                ModBlocks.RAW_CHICKEN_BLOCK_ID, ModBlocks.createRawChickenBlock());
        ModBlocks.COOKED_CHICKEN_BLOCK = registerBlock(
                ModBlocks.COOKED_CHICKEN_BLOCK_ID, ModBlocks.createCookedChickenBlock());
        ModBlocks.HARD_CHICKEN = registerBlock(
                ModBlocks.HARD_CHICKEN_ID, ModBlocks.createHardChicken());
        ModBlocks.HARD_CHICKEN_STAIRS = registerBlock(
                ModBlocks.HARD_CHICKEN_STAIRS_ID, ModBlocks.createHardChickenStairs());
        ModBlocks.HARD_CHICKEN_SLAB = registerBlock(
                ModBlocks.HARD_CHICKEN_SLAB_ID, ModBlocks.createHardChickenSlab());
        ModBlocks.POLISHED_HARD_CHICKEN = registerBlock(
                ModBlocks.POLISHED_HARD_CHICKEN_ID, ModBlocks.createPolishedHardChicken());
        ModBlocks.POLISHED_HARD_CHICKEN_STAIRS = registerBlock(
                ModBlocks.POLISHED_HARD_CHICKEN_STAIRS_ID, ModBlocks.createPolishedHardChickenStairs());
        ModBlocks.POLISHED_HARD_CHICKEN_SLAB = registerBlock(
                ModBlocks.POLISHED_HARD_CHICKEN_SLAB_ID, ModBlocks.createPolishedHardChickenSlab());

        ModBlocks.RAW_MUTTON_BLOCK = registerBlock(
                ModBlocks.RAW_MUTTON_BLOCK_ID, ModBlocks.createRawMuttonBlock());
        ModBlocks.COOKED_MUTTON_BLOCK = registerBlock(
                ModBlocks.COOKED_MUTTON_BLOCK_ID, ModBlocks.createCoockedMuttonBlock());
        ModBlocks.HARD_MUTTON = registerBlock(
                ModBlocks.HARD_MUTTON_ID, ModBlocks.createHardMutton());
        ModBlocks.HARD_MUTTON_STAIRS = registerBlock(
                ModBlocks.HARD_MUTTON_STAIRS_ID, ModBlocks.createHardMuttonStairs());
        ModBlocks.HARD_MUTTON_SLAB = registerBlock(
                ModBlocks.HARD_MUTTON_SLAB_ID, ModBlocks.createHardMuttonSlab());
        ModBlocks.POLISHED_HARD_MUTTON = registerBlock(
                ModBlocks.POLISHED_HARD_MUTTON_ID, ModBlocks.createPolishedHardMutton());
        ModBlocks.POLISHED_HARD_MUTTON_STAIRS = registerBlock(
                ModBlocks.POLISHED_HARD_MUTTON_STAIRS_ID, ModBlocks.createPolishedHardMuttonStairs());
        ModBlocks.POLISHED_HARD_MUTTON_SLAB = registerBlock(
                ModBlocks.POLISHED_HARD_MUTTON_SLAB_ID, ModBlocks.createPolishedHardMuttonSlab());

        ModBlocks.RAW_PORK_BLOCK = registerBlock(
                ModBlocks.RAW_PORK_BLOCK_ID, ModBlocks.createRawPorkBlock());
        ModBlocks.COOKED_PORK_BLOCK = registerBlock(
                ModBlocks.COOKED_PORK_BLOCK_ID, ModBlocks.createCoockedPorkBlock());

        Registry.register(BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, ModBlocks.HARD_PORK_ID),
                ModBlocks.createHardPork());

        Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, ModBlocks.HARD_PORK_ID),
                new BlockItemWithDesc(ModBlocks.HARD_PORK, new Item.Properties(), ChatFormatting.GRAY));

        ModBlocks.HARD_PORK_STAIRS = registerBlock(
                ModBlocks.HARD_PORK_STAIRS_ID, ModBlocks.createHardPorkStairs());
        ModBlocks.HARD_PORK_SLAB = registerBlock(
                ModBlocks.HARD_PORK_SLAB_ID, ModBlocks.createHardPorkSlab());
        ModBlocks.POLISHED_HARD_PORK = registerBlock(
                ModBlocks.POLISHED_HARD_PORK_ID, ModBlocks.createPolishedHardPork());
        ModBlocks.POLISHED_HARD_PORK_STAIRS = registerBlock(
                ModBlocks.POLISHED_HARD_PORK_STAIRS_ID, ModBlocks.createPolishedHardPorkStairs());
        ModBlocks.POLISHED_HARD_PORK_SLAB = registerBlock(
                ModBlocks.POLISHED_HARD_PORK_SLAB_ID, ModBlocks.createPolishedHardPorkSlab());

        ModBlocks.RAW_RABBIT_BLOCK = registerBlock(
                ModBlocks.RAW_RABBIT_BLOCK_ID, ModBlocks.createRawRabbitBlock());
        ModBlocks.COOKED_RABBIT_BLOCK = registerBlock(
                ModBlocks.COOKED_RABBIT_BLOCK_ID, ModBlocks.createCoockedRabbitBlock());
        ModBlocks.HARD_RABBIT = registerBlock(
                ModBlocks.HARD_RABBIT_ID, ModBlocks.createHardRabbit());
        ModBlocks.HARD_RABBIT_STAIRS = registerBlock(
                ModBlocks.HARD_RABBIT_STAIRS_ID, ModBlocks.createHardRabbitStairs());
        ModBlocks.HARD_RABBIT_SLAB = registerBlock(
                ModBlocks.HARD_RABBIT_SLAB_ID, ModBlocks.createHardRabbitSlab());
        ModBlocks.POLISHED_HARD_RABBIT = registerBlock(
                ModBlocks.POLISHED_HARD_RABBIT_ID, ModBlocks.createPolishedHardRabbit());
        ModBlocks.POLISHED_HARD_RABBIT_STAIRS = registerBlock(
                ModBlocks.POLISHED_HARD_RABBIT_STAIRS_ID, ModBlocks.createPolishedHardRabbitStairs());
        ModBlocks.POLISHED_HARD_RABBIT_SLAB = registerBlock(
                ModBlocks.POLISHED_HARD_RABBIT_SLAB_ID, ModBlocks.createPolishedHardRabbitSlab());

        ModBlocks.ROTTEN_FLESH_BLOCK = registerBlock(
                ModBlocks.ROTTEN_FLESH_BLOCK_ID, ModBlocks.createRottenFleshBlock());
    }
}
