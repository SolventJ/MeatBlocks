package com.solventj.meatblocks.block;

import com.solventj.meatblocks.Constants;
import com.solventj.meatblocks.item.custom.BlockItemWithDesc;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class FabricModBlocks {

    private static void registerBlock(String name, Function<ResourceLocation, Block> func) {
        ResourceLocation key = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name);
        Block block = func.apply(key);
        registerBlockItem(name, block);
        Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static void registerBlockItem(String name, Block block) {
        ResourceLocation key = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name);
        Item.Properties properties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, key))
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, properties));
    }


    public static void register() {
        registerBlock(ModBlocks.RAW_BEEF_BLOCK_ID, ModBlocks::createRawBeefBlock);
        registerBlock(ModBlocks.COOKED_BEEF_BLOCK_ID, ModBlocks::createCoockedBeefBlock);
        registerBlock(ModBlocks.HARD_BEEF_ID, ModBlocks::createHardBeef);
        registerBlock(ModBlocks.HARD_BEEF_STAIRS_ID, ModBlocks::createHardBeefStairs);
        registerBlock(ModBlocks.HARD_BEEF_SLAB_ID, ModBlocks::createHardBeefSlab);
        registerBlock(ModBlocks.POLISHED_HARD_BEEF_ID, ModBlocks::createPolishedHardBeef);
        registerBlock(ModBlocks.POLISHED_HARD_BEEF_STAIRS_ID, ModBlocks::createPolishedHardBeefStairs);
        registerBlock(ModBlocks.POLISHED_HARD_BEEF_SLAB_ID, ModBlocks::createPolishedHardBeefSlab);

        registerBlock(ModBlocks.RAW_CHICKEN_BLOCK_ID, ModBlocks::createRawChickenBlock);
        registerBlock(ModBlocks.COOKED_CHICKEN_BLOCK_ID, ModBlocks::createCookedChickenBlock);
        registerBlock(ModBlocks.HARD_CHICKEN_ID, ModBlocks::createHardChicken);
        registerBlock(ModBlocks.HARD_CHICKEN_STAIRS_ID, ModBlocks::createHardChickenStairs);
        registerBlock(ModBlocks.HARD_CHICKEN_SLAB_ID, ModBlocks::createHardChickenSlab);
        registerBlock(ModBlocks.POLISHED_HARD_CHICKEN_ID, ModBlocks::createPolishedHardChicken);
        registerBlock(ModBlocks.POLISHED_HARD_CHICKEN_STAIRS_ID, ModBlocks::createPolishedHardChickenStairs);
        registerBlock(ModBlocks.POLISHED_HARD_CHICKEN_SLAB_ID, ModBlocks::createPolishedHardChickenSlab);

        registerBlock(ModBlocks.RAW_MUTTON_BLOCK_ID, ModBlocks::createRawMuttonBlock);
        registerBlock(ModBlocks.COOKED_MUTTON_BLOCK_ID, ModBlocks::createCoockedMuttonBlock);
        registerBlock(ModBlocks.HARD_MUTTON_ID, ModBlocks::createHardMutton);
        registerBlock(ModBlocks.HARD_MUTTON_STAIRS_ID, ModBlocks::createHardMuttonStairs);
        registerBlock(ModBlocks.HARD_MUTTON_SLAB_ID, ModBlocks::createHardMuttonSlab);
        registerBlock(ModBlocks.POLISHED_HARD_MUTTON_ID, ModBlocks::createPolishedHardMutton);
        registerBlock(ModBlocks.POLISHED_HARD_MUTTON_STAIRS_ID, ModBlocks::createPolishedHardMuttonStairs);
        registerBlock(ModBlocks.POLISHED_HARD_MUTTON_SLAB_ID, ModBlocks::createPolishedHardMuttonSlab);

        registerBlock(ModBlocks.RAW_PORK_BLOCK_ID, ModBlocks::createRawPorkBlock);
        registerBlock(ModBlocks.COOKED_PORK_BLOCK_ID, ModBlocks::createCoockedPorkBlock);

        var hardPorkKey = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, ModBlocks.HARD_PORK_ID);
        Registry.register(BuiltInRegistries.BLOCK, hardPorkKey, ModBlocks.createHardPork(hardPorkKey));
        var hardPorkProperties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, hardPorkKey)).useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, hardPorkKey,
                new BlockItemWithDesc(ModBlocks.HARD_PORK, hardPorkProperties, ChatFormatting.GRAY));

        registerBlock(ModBlocks.HARD_PORK_STAIRS_ID, ModBlocks::createHardPorkStairs);
        registerBlock(ModBlocks.HARD_PORK_SLAB_ID, ModBlocks::createHardPorkSlab);
        registerBlock(ModBlocks.POLISHED_HARD_PORK_ID, ModBlocks::createPolishedHardPork);
        registerBlock(ModBlocks.POLISHED_HARD_PORK_STAIRS_ID, ModBlocks::createPolishedHardPorkStairs);
        registerBlock(ModBlocks.POLISHED_HARD_PORK_SLAB_ID, ModBlocks::createPolishedHardPorkSlab);

        registerBlock(ModBlocks.RAW_RABBIT_BLOCK_ID, ModBlocks::createRawRabbitBlock);
        registerBlock(ModBlocks.COOKED_RABBIT_BLOCK_ID, ModBlocks::createCoockedRabbitBlock);
        registerBlock(ModBlocks.HARD_RABBIT_ID, ModBlocks::createHardRabbit);
        registerBlock(ModBlocks.HARD_RABBIT_STAIRS_ID, ModBlocks::createHardRabbitStairs);
        registerBlock(ModBlocks.HARD_RABBIT_SLAB_ID, ModBlocks::createHardRabbitSlab);
        registerBlock(ModBlocks.POLISHED_HARD_RABBIT_ID, ModBlocks::createPolishedHardRabbit);
        registerBlock(ModBlocks.POLISHED_HARD_RABBIT_STAIRS_ID, ModBlocks::createPolishedHardRabbitStairs);
        registerBlock(ModBlocks.POLISHED_HARD_RABBIT_SLAB_ID, ModBlocks::createPolishedHardRabbitSlab);

        registerBlock(ModBlocks.ROTTEN_FLESH_BLOCK_ID, ModBlocks::createRottenFleshBlock);
    }
}
