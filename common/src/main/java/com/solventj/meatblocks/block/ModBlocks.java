package com.solventj.meatblocks.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
    public static Block RAW_BEEF_BLOCK;
    public static final String RAW_BEEF_BLOCK_ID = "raw_beef_block";

    public static Block createRawBeefBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.HONEY_BLOCK));
        RAW_BEEF_BLOCK = block;
        return block;
    }

    public static Block COOKED_BEEF_BLOCK;
    public static final String COOKED_BEEF_BLOCK_ID = "cooked_beef_block";

    public static Block createCoockedBeefBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        COOKED_BEEF_BLOCK = block;
        return block;
    }

    public static Block HARD_BEEF;
    public static final String HARD_BEEF_ID = "hard_beef";

    public static Block createHardBeef(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));

        HARD_BEEF = block;
        return block;
    }

    public static Block HARD_BEEF_STAIRS;
    public static final String HARD_BEEF_STAIRS_ID = "hard_beef_stairs";

    public static Block createHardBeefStairs(ResourceLocation key) {
        Block block = new StairBlock(HARD_BEEF.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(HARD_BEEF)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        HARD_BEEF_STAIRS = block;
        return block;
    }

    public static Block HARD_BEEF_SLAB;
    public static final String HARD_BEEF_SLAB_ID = "hard_beef_slab";

    public static Block createHardBeefSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(HARD_BEEF)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        HARD_BEEF_SLAB = block;
        return block;
    }

    public static Block POLISHED_HARD_BEEF;
    public static final String POLISHED_HARD_BEEF_ID = "polished_hard_beef";

    public static Block createPolishedHardBeef(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        POLISHED_HARD_BEEF = block;
        return block;
    }

    public static Block POLISHED_HARD_BEEF_STAIRS;
    public static final String POLISHED_HARD_BEEF_STAIRS_ID = "polished_hard_beef_stairs";

    public static Block createPolishedHardBeefStairs(ResourceLocation key) {
        Block block = new StairBlock(POLISHED_HARD_BEEF.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_BEEF)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        POLISHED_HARD_BEEF_STAIRS = block;
        return block;
    }

    public static Block POLISHED_HARD_BEEF_SLAB;
    public static final String POLISHED_HARD_BEEF_SLAB_ID = "polished_hard_beef_slab";

    public static Block createPolishedHardBeefSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_BEEF)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        POLISHED_HARD_BEEF_SLAB = block;
        return block;
    }

    public static Block RAW_CHICKEN_BLOCK;
    public static final String RAW_CHICKEN_BLOCK_ID = "raw_chicken_block";

    public static Block createRawChickenBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.TERRACOTTA_WHITE)
                .strength(0.25F)
                .sound(SoundType.HONEY_BLOCK));
        RAW_CHICKEN_BLOCK = block;
        return block;
    }

    public static Block COOKED_CHICKEN_BLOCK;
    public static final String COOKED_CHICKEN_BLOCK_ID = "cooked_chicken_block";

    public static Block createCookedChickenBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.TERRACOTTA_WHITE)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        COOKED_CHICKEN_BLOCK = block;
        return block;
    }

    public static Block HARD_CHICKEN;
    public static final String HARD_CHICKEN_ID = "hard_chicken";

    public static Block createHardChicken(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        HARD_CHICKEN = block;
        return block;
    }

    public static Block HARD_CHICKEN_STAIRS;
    public static final String HARD_CHICKEN_STAIRS_ID = "hard_chicken_stairs";

    public static Block createHardChickenStairs(ResourceLocation key) {
        Block block = new StairBlock(HARD_CHICKEN.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(HARD_CHICKEN)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        HARD_CHICKEN_STAIRS = block;
        return block;
    }

    public static Block HARD_CHICKEN_SLAB;
    public static final String HARD_CHICKEN_SLAB_ID = "hard_chicken_slab";

    public static Block createHardChickenSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(HARD_CHICKEN)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        HARD_CHICKEN_SLAB = block;
        return block;
    }

    public static Block POLISHED_HARD_CHICKEN;
    public static final String POLISHED_HARD_CHICKEN_ID = "polished_hard_chicken";

    public static Block createPolishedHardChicken(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        POLISHED_HARD_CHICKEN = block;
        return block;
    }

    public static Block POLISHED_HARD_CHICKEN_STAIRS;
    public static final String POLISHED_HARD_CHICKEN_STAIRS_ID = "polished_hard_chicken_stairs";

    public static Block createPolishedHardChickenStairs(ResourceLocation key) {
        Block block = new StairBlock(POLISHED_HARD_CHICKEN.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_CHICKEN)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        POLISHED_HARD_CHICKEN_STAIRS = block;
        return block;
    }

    public static Block POLISHED_HARD_CHICKEN_SLAB;
    public static final String POLISHED_HARD_CHICKEN_SLAB_ID = "polished_hard_chicken_slab";

    public static Block createPolishedHardChickenSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_CHICKEN)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        POLISHED_HARD_CHICKEN_SLAB = block;
        return block;
    }


    public static Block RAW_MUTTON_BLOCK;
    public static final String RAW_MUTTON_BLOCK_ID = "raw_mutton_block";

    public static Block createRawMuttonBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.HONEY_BLOCK));
        RAW_MUTTON_BLOCK = block;
        return block;
    }

    public static Block COOKED_MUTTON_BLOCK;
    public static final String COOKED_MUTTON_BLOCK_ID = "cooked_mutton_block";

    public static Block createCoockedMuttonBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        COOKED_MUTTON_BLOCK = block;
        return block;
    }

    public static Block HARD_MUTTON;
    public static final String HARD_MUTTON_ID = "hard_mutton";

    public static Block createHardMutton(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        HARD_MUTTON = block;
        return block;
    }

    public static Block HARD_MUTTON_STAIRS;
    public static final String HARD_MUTTON_STAIRS_ID = "hard_mutton_stairs";

    public static Block createHardMuttonStairs(ResourceLocation key) {
        Block block = new StairBlock(HARD_MUTTON.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(HARD_MUTTON)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        HARD_MUTTON_STAIRS = block;
        return block;
    }

    public static Block HARD_MUTTON_SLAB;
    public static final String HARD_MUTTON_SLAB_ID = "hard_mutton_slab";

    public static Block createHardMuttonSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(HARD_MUTTON)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        HARD_MUTTON_SLAB = block;
        return block;
    }

    public static Block POLISHED_HARD_MUTTON;
    public static final String POLISHED_HARD_MUTTON_ID = "polished_hard_mutton";

    public static Block createPolishedHardMutton(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        POLISHED_HARD_MUTTON = block;
        return block;
    }

    public static Block POLISHED_HARD_MUTTON_STAIRS;
    public static final String POLISHED_HARD_MUTTON_STAIRS_ID = "polished_hard_mutton_stairs";

    public static Block createPolishedHardMuttonStairs(ResourceLocation key) {
        Block block = new StairBlock(POLISHED_HARD_MUTTON.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_MUTTON)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        POLISHED_HARD_MUTTON_STAIRS = block;
        return block;
    }

    public static Block POLISHED_HARD_MUTTON_SLAB;
    public static final String POLISHED_HARD_MUTTON_SLAB_ID = "polished_hard_mutton_slab";

    public static Block createPolishedHardMuttonSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_MUTTON)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        POLISHED_HARD_MUTTON_SLAB = block;
        return block;
    }


    public static Block RAW_PORK_BLOCK;
    public static final String RAW_PORK_BLOCK_ID = "raw_pork_block";

    public static Block createRawPorkBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_PINK)
                .strength(0.25F)
                .sound(SoundType.HONEY_BLOCK));
        RAW_PORK_BLOCK = block;
        return block;
    }

    public static Block COOKED_PORK_BLOCK;
    public static final String COOKED_PORK_BLOCK_ID = "cooked_pork_block";

    public static Block createCoockedPorkBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_PINK)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        COOKED_PORK_BLOCK = block;
        return block;
    }

    public static Block HARD_PORK;
    public static final String HARD_PORK_ID = "hard_pork";

    public static Block createHardPork(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        HARD_PORK = block;
        return block;
    }

    public static Block HARD_PORK_STAIRS;
    public static final String HARD_PORK_STAIRS_ID = "hard_pork_stairs";

    public static Block createHardPorkStairs(ResourceLocation key) {
        Block block = new StairBlock(HARD_PORK.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(HARD_PORK)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        HARD_PORK_STAIRS = block;
        return block;
    }

    public static Block HARD_PORK_SLAB;
    public static final String HARD_PORK_SLAB_ID = "hard_pork_slab";

    public static Block createHardPorkSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(HARD_PORK)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        HARD_PORK_SLAB = block;
        return block;
    }

    public static Block POLISHED_HARD_PORK;
    public static final String POLISHED_HARD_PORK_ID = "polished_hard_pork";

    public static Block createPolishedHardPork(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        POLISHED_HARD_PORK = block;
        return block;
    }

    public static Block POLISHED_HARD_PORK_STAIRS;
    public static final String POLISHED_HARD_PORK_STAIRS_ID = "polished_hard_pork_stairs";

    public static Block createPolishedHardPorkStairs(ResourceLocation key) {
        Block block = new StairBlock(POLISHED_HARD_PORK.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_PORK)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        POLISHED_HARD_PORK_STAIRS = block;
        return block;
    }

    public static Block POLISHED_HARD_PORK_SLAB;
    public static final String POLISHED_HARD_PORK_SLAB_ID = "polished_hard_pork_slab";

    public static Block createPolishedHardPorkSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_PORK)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        POLISHED_HARD_PORK_SLAB = block;
        return block;
    }


    public static Block RAW_RABBIT_BLOCK;
    public static final String RAW_RABBIT_BLOCK_ID = "raw_rabbit_block";

    public static Block createRawRabbitBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.TERRACOTTA_WHITE)
                .strength(0.25F)
                .sound(SoundType.HONEY_BLOCK));
        RAW_RABBIT_BLOCK = block;
        return block;
    }

    public static Block COOKED_RABBIT_BLOCK;
    public static final String COOKED_RABBIT_BLOCK_ID = "cooked_rabbit_block";

    public static Block createCoockedRabbitBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.TERRACOTTA_WHITE)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        COOKED_RABBIT_BLOCK = block;
        return block;
    }

    public static Block HARD_RABBIT;
    public static final String HARD_RABBIT_ID = "hard_rabbit";

    public static Block createHardRabbit(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        HARD_RABBIT = block;
        return block;
    }

    public static Block HARD_RABBIT_STAIRS;
    public static final String HARD_RABBIT_STAIRS_ID = "hard_rabbit_stairs";

    public static Block createHardRabbitStairs(ResourceLocation key) {
        Block block = new StairBlock(HARD_RABBIT.defaultBlockState(),
                BlockBehaviour.Properties.ofFullCopy(HARD_RABBIT)
                        .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        HARD_RABBIT_STAIRS = block;
        return block;
    }

    public static Block HARD_RABBIT_SLAB;
    public static final String HARD_RABBIT_SLAB_ID = "hard_rabbit_slab";

    public static Block createHardRabbitSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(HARD_RABBIT)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        HARD_RABBIT_SLAB = block;
        return block;
    }

    public static Block POLISHED_HARD_RABBIT;
    public static final String POLISHED_HARD_RABBIT_ID = "polished_hard_rabbit";

    public static Block createPolishedHardRabbit(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_RED)
                .strength(0.25F)
                .sound(SoundType.FROGLIGHT));
        POLISHED_HARD_RABBIT = block;
        return block;
    }

    public static Block POLISHED_HARD_RABBIT_STAIRS;
    public static final String POLISHED_HARD_RABBIT_STAIRS_ID = "polished_hard_rabbit_stairs";

    public static Block createPolishedHardRabbitStairs(ResourceLocation key) {
        Block block = new StairBlock(POLISHED_HARD_RABBIT.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_RABBIT)
                .setId(ResourceKey.create(Registries.BLOCK, key))) {
        };
        POLISHED_HARD_RABBIT_STAIRS = block;
        return block;
    }

    public static Block POLISHED_HARD_RABBIT_SLAB;
    public static final String POLISHED_HARD_RABBIT_SLAB_ID = "polished_hard_rabbit_slab";

    public static Block createPolishedHardRabbitSlab(ResourceLocation key) {
        Block block = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(POLISHED_HARD_RABBIT)
                .setId(ResourceKey.create(Registries.BLOCK, key)));
        POLISHED_HARD_RABBIT_SLAB = block;
        return block;
    }

    public static Block ROTTEN_FLESH_BLOCK;
    public static final String ROTTEN_FLESH_BLOCK_ID = "rotten_flesh_block";

    public static Block createRottenFleshBlock(ResourceLocation key) {
        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, key))
                .mapColor(MapColor.COLOR_ORANGE)
                .strength(0.3F)
                .sound(SoundType.HONEY_BLOCK));
        ROTTEN_FLESH_BLOCK = block;
        return block;
    }
}
