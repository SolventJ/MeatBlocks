package com.solventj.meatblocks.block;

import com.solventj.meatblocks.Constants;
import com.solventj.meatblocks.item.NeoModItems;
import com.solventj.meatblocks.item.custom.BlockItemWithDesc;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class NeoModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Constants.MOD_ID);


    public static final DeferredBlock<Block> RAW_BEEF_BLOCK = registerBlock(
            ModBlocks.RAW_BEEF_BLOCK_ID, ModBlocks::createRawBeefBlock);

    public static final DeferredBlock<Block> COOKED_BEEF_BLOCK = registerBlock(
            ModBlocks.COOKED_BEEF_BLOCK_ID, ModBlocks::createCoockedBeefBlock);

    public static final DeferredBlock<Block> HARD_BEEF = registerBlock(
            ModBlocks.HARD_BEEF_ID, ModBlocks::createHardBeef);

    public static final DeferredBlock<Block> HARD_BEEF_STAIRS = registerBlock(
            ModBlocks.HARD_BEEF_STAIRS_ID, ModBlocks::createHardBeefStairs);

    public static final DeferredBlock<Block> HARD_BEEF_SLAB = registerBlock(
            ModBlocks.HARD_BEEF_SLAB_ID, ModBlocks::createHardBeefSlab);

    public static final DeferredBlock<Block> POLISHED_HARD_BEEF = registerBlock(
            ModBlocks.POLISHED_HARD_BEEF_ID, ModBlocks::createPolishedHardBeef);

    public static final DeferredBlock<Block> POLISHED_HARD_BEEF_STAIRS = registerBlock(
            ModBlocks.POLISHED_HARD_BEEF_STAIRS_ID, ModBlocks::createPolishedHardBeefStairs);

    public static final DeferredBlock<Block> POLISHED_HARD_BEEF_SLAB = registerBlock(
            ModBlocks.POLISHED_HARD_BEEF_SLAB_ID, ModBlocks::createPolishedHardBeefSlab);


    public static final DeferredBlock<Block> RAW_CHICKEN_BLOCK = registerBlock(
            ModBlocks.RAW_CHICKEN_BLOCK_ID, ModBlocks::createRawChickenBlock);

    public static final DeferredBlock<Block> COOKED_CHICKEN_BLOCK = registerBlock(
            ModBlocks.COOKED_CHICKEN_BLOCK_ID, ModBlocks::createCookedChickenBlock);

    public static final DeferredBlock<Block> HARD_CHICKEN = registerBlock(
            ModBlocks.HARD_CHICKEN_ID, ModBlocks::createHardChicken);

    public static final DeferredBlock<Block> HARD_CHICKEN_STAIRS = registerBlock(
            ModBlocks.HARD_CHICKEN_STAIRS_ID, ModBlocks::createHardChickenStairs);

    public static final DeferredBlock<Block> HARD_CHICKEN_SLAB = registerBlock(
            ModBlocks.HARD_CHICKEN_SLAB_ID, ModBlocks::createHardChickenSlab);

    public static final DeferredBlock<Block> POLISHED_HARD_CHICKEN = registerBlock(
            ModBlocks.POLISHED_HARD_CHICKEN_ID, ModBlocks::createPolishedHardChicken);

    public static final DeferredBlock<Block> POLISHED_HARD_CHICKEN_STAIRS = registerBlock(

            ModBlocks.POLISHED_HARD_CHICKEN_STAIRS_ID, ModBlocks::createPolishedHardChickenStairs);

    public static final DeferredBlock<Block> POLISHED_HARD_CHICKEN_SLAB = registerBlock(
            ModBlocks.POLISHED_HARD_CHICKEN_SLAB_ID, ModBlocks::createPolishedHardChickenSlab);


    public static final DeferredBlock<Block> RAW_MUTTON_BLOCK = registerBlock(
            ModBlocks.RAW_MUTTON_BLOCK_ID, ModBlocks::createRawMuttonBlock);

    public static final DeferredBlock<Block> COOKED_MUTTON_BLOCK = registerBlock(
            ModBlocks.COOKED_MUTTON_BLOCK_ID, ModBlocks::createCoockedMuttonBlock);

    public static final DeferredBlock<Block> HARD_MUTTON = registerBlock(
            ModBlocks.HARD_MUTTON_ID, ModBlocks::createHardMutton);

    public static final DeferredBlock<Block> HARD_MUTTON_STAIRS = registerBlock(
            ModBlocks.HARD_MUTTON_STAIRS_ID, ModBlocks::createHardMuttonStairs);

    public static final DeferredBlock<Block> HARD_MUTTON_SLAB = registerBlock(
            ModBlocks.HARD_MUTTON_SLAB_ID, ModBlocks::createHardMuttonSlab);

    public static final DeferredBlock<Block> POLISHED_HARD_MUTTON = registerBlock(
            ModBlocks.POLISHED_HARD_MUTTON_ID, ModBlocks::createPolishedHardMutton);

    public static final DeferredBlock<Block> POLISHED_HARD_MUTTON_STAIRS = registerBlock(
            ModBlocks.POLISHED_HARD_MUTTON_STAIRS_ID, ModBlocks::createPolishedHardMuttonStairs);

    public static final DeferredBlock<Block> POLISHED_HARD_MUTTON_SLAB = registerBlock(
            ModBlocks.POLISHED_HARD_MUTTON_SLAB_ID, ModBlocks::createPolishedHardMuttonSlab);


    public static final DeferredBlock<Block> RAW_PORK_BLOCK = registerBlock(
            ModBlocks.RAW_PORK_BLOCK_ID, ModBlocks::createRawPorkBlock);

    public static final DeferredBlock<Block> COOKED_PORK_BLOCK = registerBlock(
            ModBlocks.COOKED_PORK_BLOCK_ID, ModBlocks::createCoockedPorkBlock);

    public static final DeferredBlock<Block> HARD_PORK =
            BLOCKS.register(ModBlocks.HARD_PORK_ID, ModBlocks::createHardPork);
    public static final DeferredItem<Item> HARD_PORK_ITEM =
            NeoModItems.ITEMS.register(ModBlocks.HARD_PORK_ID, () -> new BlockItemWithDesc(
                    HARD_PORK.get(), new Item.Properties(), ChatFormatting.GRAY));

    public static final DeferredBlock<Block> HARD_PORK_STAIRS = registerBlock(
            ModBlocks.HARD_PORK_STAIRS_ID, ModBlocks::createHardPorkStairs);

    public static final DeferredBlock<Block> HARD_PORK_SLAB = registerBlock(
            ModBlocks.HARD_PORK_SLAB_ID, ModBlocks::createHardPorkSlab);

    public static final DeferredBlock<Block> POLISHED_HARD_PORK = registerBlock(
            ModBlocks.POLISHED_HARD_PORK_ID, ModBlocks::createPolishedHardPork);

    public static final DeferredBlock<Block> POLISHED_HARD_PORK_STAIRS = registerBlock(
            ModBlocks.POLISHED_HARD_PORK_STAIRS_ID, ModBlocks::createPolishedHardPorkStairs);

    public static final DeferredBlock<Block> POLISHED_HARD_PORK_SLAB = registerBlock(
            ModBlocks.POLISHED_HARD_PORK_SLAB_ID, ModBlocks::createPolishedHardPorkSlab);


    public static final DeferredBlock<Block> RAW_RABBIT_BLOCK = registerBlock(
            ModBlocks.RAW_RABBIT_BLOCK_ID, ModBlocks::createRawRabbitBlock);

    public static final DeferredBlock<Block> COOKED_RABBIT_BLOCK = registerBlock(
            ModBlocks.COOKED_RABBIT_BLOCK_ID, ModBlocks::createCoockedRabbitBlock);

    public static final DeferredBlock<Block> HARD_RABBIT = registerBlock(
            ModBlocks.HARD_RABBIT_ID, ModBlocks::createHardRabbit);

    public static final DeferredBlock<Block> HARD_RABBIT_STAIRS = registerBlock(
            ModBlocks.HARD_RABBIT_STAIRS_ID, ModBlocks::createHardRabbitStairs);

    public static final DeferredBlock<Block> HARD_RABBIT_SLAB = registerBlock(
            ModBlocks.HARD_RABBIT_SLAB_ID, ModBlocks::createHardRabbitSlab);

    public static final DeferredBlock<Block> POLISHED_HARD_RABBIT = registerBlock(
            ModBlocks.POLISHED_HARD_RABBIT_ID, ModBlocks::createPolishedHardRabbit);

    public static final DeferredBlock<Block> POLISHED_HARD_RABBIT_STAIRS = registerBlock(
            ModBlocks.POLISHED_HARD_RABBIT_STAIRS_ID, ModBlocks::createPolishedHardRabbitStairs);

    public static final DeferredBlock<Block> POLISHED_HARD_RABBIT_SLAB = registerBlock(
            ModBlocks.POLISHED_HARD_RABBIT_SLAB_ID, ModBlocks::createPolishedHardRabbitSlab);


    public static final DeferredBlock<Block> ROTTEN_FLESH_BLOCK = registerBlock(
            ModBlocks.ROTTEN_FLESH_BLOCK_ID, ModBlocks::createRottenFleshBlock);


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        NeoModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
