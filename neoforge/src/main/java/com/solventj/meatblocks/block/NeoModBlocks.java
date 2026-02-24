package com.solventj.meatblocks.block;

import com.solventj.meatblocks.Constants;
import com.solventj.meatblocks.item.NeoModItems;
import com.solventj.meatblocks.item.custom.BlockItemWithDesc;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class NeoModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID);

    private static <T extends Block> void registerBlock(String name, Function<ResourceLocation, T> func) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, func);
        registerBlockItem(name, toReturn);
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        NeoModItems.ITEMS.registerSimpleBlockItem(name, block);
    }

    public static void register(IEventBus eventBus) {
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

        BLOCKS.register(ModBlocks.HARD_PORK_ID, ModBlocks::createHardPork);
        NeoModItems.ITEMS.register(ModBlocks.HARD_PORK_ID,key -> new BlockItemWithDesc(
                ModBlocks.HARD_PORK,
                new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, key))
                        .useBlockDescriptionPrefix(),
                ChatFormatting.GRAY));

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

        BLOCKS.register(eventBus);
    }
}
