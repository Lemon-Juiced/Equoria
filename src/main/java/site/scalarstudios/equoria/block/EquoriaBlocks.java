package site.scalarstudios.equoria.block;

import net.minecraft.core.Direction;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.BaseCoralPlantBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.cauldron.EquoriaCauldronBlock;
import site.scalarstudios.equoria.block.entropic.EntropicBlock;
import site.scalarstudios.equoria.block.entropic.EntropicBloomBlock;
import site.scalarstudios.equoria.block.entropic.EntropicCactusBlock;
import site.scalarstudios.equoria.block.entropic.EntropicFallingBlock;
import site.scalarstudios.equoria.block.entropic.EntropicFungusBlock;
import site.scalarstudios.equoria.block.entropic.EntropicHugeFungusBlock;
import site.scalarstudios.equoria.block.entropic.EntropicLeavesBlock;
import site.scalarstudios.equoria.block.entropic.EntropicLogBlock;
import site.scalarstudios.equoria.block.entropic.EntropicReedsBlock;
import site.scalarstudios.equoria.block.entropic.EntropicShrubBlock;
import site.scalarstudios.equoria.block.entropic.EntropicTendrilsBlock;
import site.scalarstudios.equoria.block.entropic.RiftWeedBlock;
import site.scalarstudios.equoria.block.flower.MendbloomBlock;
import site.scalarstudios.equoria.block.flower.SunsproutBlock;
import site.scalarstudios.equoria.block.flower.PetalSproutBlock;
import site.scalarstudios.equoria.block.flower.WardbloomBlock;
import site.scalarstudios.equoria.block.stone.StoneSet;

import java.util.function.Function;
import java.util.function.Supplier;

public class EquoriaBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Equoria.MODID);
    // The items for these blocks. They're kept here rather than in EquoriaItems so each block and its item are made
    // together, and so loading this class never has to load EquoriaItems (which uses these blocks) first.
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(Equoria.MODID);

    // Pale Orchid, the color of falling Entropic leaves and Entropic Sand dust
    private static final int PALE_ORCHID = 0xFFA66B9B;
    // Muted Amethyst, the color of Entropic Gravel dust
    private static final int MUTED_AMETHYST = 0xFF552448;

    // Entropic Bloom (a starting point for Entropy)
    public static final DeferredBlock<EntropicBloomBlock> ENTROPIC_BLOOM = registerBlock(
            "entropic_bloom",
            properties -> new EntropicBloomBlock(MobEffects.NAUSEA, 12.0F, properties),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .noCollision()
                    .instabreak()
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .lightLevel(state -> 10)
                    .emissiveRendering(state -> true)
    );

    // Entropic Grass Block (grass blocks Entropy has taken over)
    public static final DeferredBlock<EntropicBlock> ENTROPIC_GRASS_BLOCK = registerBlock(
            "entropic_grass_block",
            EntropicBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.6F)
                    .randomTicks()
                    .sound(SoundType.GRASS)
    );

    // Entropic Dirt
    public static final DeferredBlock<EntropicBlock> ENTROPIC_DIRT = registerBlock(
            "entropic_dirt",
            EntropicBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(0.5F)
                    .randomTicks()
                    .sound(SoundType.GRAVEL)
    );

    // Entropic Stone (every kind of overworld stone becomes this)
    public static final DeferredBlock<EntropicBlock> ENTROPIC_STONE = registerBlock(
            "entropic_stone",
            EntropicBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .randomTicks()
    );

    // Entropic Sand (sand and red sand become this)
    public static final DeferredBlock<EntropicFallingBlock> ENTROPIC_SAND = registerBlock(
            "entropic_sand",
            properties -> new EntropicFallingBlock(new ColorRGBA(PALE_ORCHID), properties),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PINK)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.5F)
                    .randomTicks()
                    .sound(SoundType.SAND)
    );

    // Entropic Gravel
    public static final DeferredBlock<EntropicFallingBlock> ENTROPIC_GRAVEL = registerBlock(
            "entropic_gravel",
            properties -> new EntropicFallingBlock(new ColorRGBA(MUTED_AMETHYST), properties),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .instrument(NoteBlockInstrument.SNARE)
                    .strength(0.6F)
                    .randomTicks()
                    .sound(SoundType.GRAVEL)
    );

    // Entropic Log
    public static final DeferredBlock<EntropicLogBlock> ENTROPIC_LOG = registerBlock(
            "entropic_log",
            EntropicLogBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.COLOR_MAGENTA : MapColor.TERRACOTTA_PURPLE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .randomTicks()
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
    );

    // Entropic Leaves
    public static final DeferredBlock<EntropicLeavesBlock> ENTROPIC_LEAVES = registerBlock(
            "entropic_leaves",
            properties -> new EntropicLeavesBlock(0.02F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, PALE_ORCHID), properties),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.2F)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, entity) -> false)
                    .isSuffocating((state, level, pos) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
                    .isRedstoneConductor((state, level, pos) -> false)
    );

    // Entropic Shrub (what bushes, saplings and other small plants become)
    public static final DeferredBlock<EntropicShrubBlock> ENTROPIC_SHRUB = registerBlock(
            "entropic_shrub",
            EntropicShrubBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
    );

    // Entropic Flower (what flowers become)
    public static final DeferredBlock<FlowerBlock> ENTROPIC_FLOWER = registerBlock(
            "entropic_flower",
            properties -> new FlowerBlock(MobEffects.NAUSEA, 7.0F, properties),
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .lightLevel(state -> 7)
                    .emissiveRendering(state -> true)
    );

    // Entropic Tendrils (how Entropy reaches over water and blocks it can't corrupt)
    public static final DeferredBlock<EntropicTendrilsBlock> ENTROPIC_TENDRILS = registerBlock(
            "entropic_tendrils",
            EntropicTendrilsBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .replaceable()
                    .noCollision()
                    .strength(0.2F)
                    .randomTicks()
                    .sound(SoundType.GLOW_LICHEN)
                    .emissiveRendering(state -> true)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
    );

    // Twisted Ooze (what clay becomes)
    public static final DeferredBlock<EntropicBlock> TWISTED_OOZE = registerBlock(
            "twisted_ooze",
            EntropicBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.6F)
                    .randomTicks()
                    .sound(SoundType.GRAVEL)
    );

    // Entropic Reeds (what sugar cane becomes)
    public static final DeferredBlock<EntropicReedsBlock> ENTROPIC_REEDS = registerBlock(
            "entropic_reeds",
            EntropicReedsBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED)
    );

    // Entropic Cactus (what cactus becomes)
    public static final DeferredBlock<EntropicCactusBlock> ENTROPIC_CACTUS = registerBlock(
            "entropic_cactus",
            EntropicCactusBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.4F)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.POPPED)
    );

    // Entropic Fungus (what small mushrooms become)
    public static final DeferredBlock<EntropicFungusBlock> ENTROPIC_FUNGUS = registerBlock(
            "entropic_fungus",
            EntropicFungusBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED)
                    .emissiveRendering(state -> true)
    );

    // Entropic Fungus Block and Stem (what the blocks of huge mushrooms become)
    public static final DeferredBlock<EntropicHugeFungusBlock> ENTROPIC_FUNGUS_BLOCK = registerBlock(
            "entropic_fungus_block",
            EntropicHugeFungusBlock::new,
            () -> hugeFungusProperties().mapColor(MapColor.COLOR_LIGHT_BLUE)
    );
    public static final DeferredBlock<EntropicHugeFungusBlock> ENTROPIC_FUNGUS_STEM = registerBlock(
            "entropic_fungus_stem",
            EntropicHugeFungusBlock::new,
            () -> hugeFungusProperties().mapColor(MapColor.COLOR_PURPLE)
    );

    // Rift Weed (what seagrass and kelp become)
    public static final DeferredBlock<RiftWeedBlock> RIFT_WEED = registerBlock(
            "rift_weed",
            RiftWeedBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.POPPED)
                    .emissiveRendering(state -> true)
    );

    // Entropic Coral (what coral plants and fans become)
    public static final DeferredBlock<BaseCoralPlantBlock> ENTROPIC_CORAL = registerBlock(
            "entropic_coral",
            BaseCoralPlantBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.POPPED)
                    .emissiveRendering(state -> true)
    );

    // Entropic Coral Block (what coral blocks become)
    public static final DeferredBlock<EntropicBlock> ENTROPIC_CORAL_BLOCK = registerBlock(
            "entropic_coral_block",
            EntropicBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .randomTicks()
                    .sound(SoundType.CORAL_BLOCK)
    );

    // Block of Entropic Gem and Block of Entropic Ingot (what Blocks of Diamond and Gold become; they glow but don't spread)
    public static final DeferredBlock<Block> ENTROPIC_GEM_BLOCK = registerSimpleBlock(
            "entropic_gem_block",
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 6)
    );
    public static final DeferredBlock<Block> RADIANT_GEM_BLOCK = registerSimpleBlock(
            "radiant_gem_block",
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SNOW)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 6)
    );
    public static final DeferredBlock<Block> RADIANT_INGOT_BLOCK = registerSimpleBlock(
            "radiant_ingot_block",
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .instrument(NoteBlockInstrument.BELL)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 6)
    );
    public static final DeferredBlock<Block> ENTROPIC_INGOT_BLOCK = registerSimpleBlock(
            "entropic_ingot_block",
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .instrument(NoteBlockInstrument.BELL)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 6)
    );

    // Twisted Bricks (made from Twisted Ooze)
    public static final DeferredBlock<Block> TWISTED_BRICKS = registerSimpleBlock("twisted_bricks", EquoriaBlocks::twistedBrickProperties);
    public static final DeferredBlock<StairBlock> TWISTED_BRICK_STAIRS = registerBlock(
            "twisted_brick_stairs",
            properties -> new StairBlock(TWISTED_BRICKS.get().defaultBlockState(), properties),
            EquoriaBlocks::twistedBrickProperties
    );
    public static final DeferredBlock<SlabBlock> TWISTED_BRICK_SLAB = registerBlock("twisted_brick_slab", SlabBlock::new, EquoriaBlocks::twistedBrickProperties);
    public static final DeferredBlock<WallBlock> TWISTED_BRICK_WALL = registerBlock("twisted_brick_wall", WallBlock::new, () -> twistedBrickProperties().forceSolidOn());

    // Dawnbell (a white flower, crafted into Pure Petal)
    public static final DeferredBlock<FlowerBlock> DAWNBELL = registerBlock(
            "dawnbell",
            properties -> new FlowerBlock(MobEffects.REGENERATION, 8.0F, properties),
            EquoriaBlocks::flowerProperties
    );

    // Duskbell (a dark blue flower)
    public static final DeferredBlock<FlowerBlock> DUSKBELL = registerBlock(
            "duskbell",
            properties -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, properties),
            EquoriaBlocks::flowerProperties
    );

    // Wardbloom (stops Entropy spreading into or within its chunk) and Mendbloom (cures its chunk)
    public static final DeferredBlock<WardbloomBlock> WARDBLOOM = registerBlock(
            "wardbloom",
            WardbloomBlock::new,
            () -> flowerProperties().lightLevel(state -> 4)
    );
    public static final DeferredBlock<MendbloomBlock> MENDBLOOM = registerBlock(
            "mendbloom",
            MendbloomBlock::new,
            () -> flowerProperties().lightLevel(state -> 4)
    );
    // A full block flower that purifies Blocks of Diamond and Gold placed on top of it
    public static final DeferredBlock<SunsproutBlock> SUNSPROUT = registerBlock(
            "sunsprout",
            SunsproutBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(0.5F)
                    .sound(SoundType.MOSS)
                    .lightLevel(state -> 7)
    );

    // Petal Sprouts (planted from petals, they grow into copies of their flower, so they have no item of their own)
    public static final DeferredBlock<PetalSproutBlock> DAWNBELL_SPROUT = BLOCKS.registerBlock(
            "dawnbell_sprout",
            properties -> new PetalSproutBlock(DAWNBELL, properties),
            EquoriaBlocks::sproutProperties
    );
    public static final DeferredBlock<PetalSproutBlock> DUSKBELL_SPROUT = BLOCKS.registerBlock(
            "duskbell_sprout",
            properties -> new PetalSproutBlock(DUSKBELL, properties),
            EquoriaBlocks::sproutProperties
    );
    public static final DeferredBlock<PetalSproutBlock> ENTROPIC_FLOWER_SPROUT = BLOCKS.registerBlock(
            "entropic_flower_sprout",
            properties -> new PetalSproutBlock(ENTROPIC_FLOWER, properties),
            () -> sproutProperties().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(state -> 3)
    );

    // Potted Flowers (no items, like vanilla's)
    public static final DeferredBlock<FlowerPotBlock> POTTED_ENTROPIC_FLOWER = BLOCKS.registerBlock(
            "potted_entropic_flower",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ENTROPIC_FLOWER, properties),
            () -> flowerPotProperties().lightLevel(state -> 7).emissiveRendering(state -> true)
    );
    public static final DeferredBlock<FlowerPotBlock> POTTED_WARDBLOOM = BLOCKS.registerBlock(
            "potted_wardbloom",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, WARDBLOOM, properties),
            () -> flowerPotProperties().lightLevel(state -> 4)
    );
    public static final DeferredBlock<FlowerPotBlock> POTTED_MENDBLOOM = BLOCKS.registerBlock(
            "potted_mendbloom",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, MENDBLOOM, properties),
            () -> flowerPotProperties().lightLevel(state -> 4)
    );
    public static final DeferredBlock<FlowerPotBlock> POTTED_DAWNBELL = BLOCKS.registerBlock(
            "potted_dawnbell",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, DAWNBELL, properties),
            EquoriaBlocks::flowerPotProperties
    );
    public static final DeferredBlock<FlowerPotBlock> POTTED_DUSKBELL = BLOCKS.registerBlock(
            "potted_duskbell",
            properties -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, DUSKBELL, properties),
            EquoriaBlocks::flowerPotProperties
    );

    // Purestone (stone made pure with Pure Petal)
    public static final StoneSet PURESTONE = registerStoneSet(new StoneSet(BLOCKS, "purestone", MapColor.QUARTZ));

    // Umbralstone (stone darkened with Umbral Petal)
    public static final StoneSet UMBRALSTONE = registerStoneSet(new StoneSet(BLOCKS, "umbralstone", MapColor.TERRACOTTA_BLUE));

    // Cauldrons (craft cauldron recipes; Purestone and Umbralstone are a higher tier than copper)
    public static final DeferredBlock<EquoriaCauldronBlock> COPPER_CAULDRON = registerBlock(
            "copper_cauldron",
            properties -> new EquoriaCauldronBlock(1, properties),
            () -> cauldronProperties().mapColor(MapColor.COLOR_ORANGE).sound(SoundType.COPPER)
    );
    public static final DeferredBlock<EquoriaCauldronBlock> PURESTONE_CAULDRON = registerBlock(
            "purestone_cauldron",
            properties -> new EquoriaCauldronBlock(2, properties),
            () -> cauldronProperties().mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)
    );
    public static final DeferredBlock<EquoriaCauldronBlock> UMBRALSTONE_CAULDRON = registerBlock(
            "umbralstone_cauldron",
            properties -> new EquoriaCauldronBlock(2, properties),
            () -> cauldronProperties().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM)
    );

    /**
     * Registers a block along with a plain item for it
     *
     * @param name the block's registry name
     * @param factory makes the block from its properties
     * @param properties the block's properties
     * @return the registered block
     */
    private static <B extends Block> DeferredBlock<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory, Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<B> block = BLOCKS.registerBlock(name, factory, properties);
        BLOCK_ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    /**
     * Registers a plain block along with a plain item for it
     *
     * @param name the block's registry name
     * @param properties the block's properties
     * @return the registered block
     */
    private static DeferredBlock<Block> registerSimpleBlock(String name, Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<Block> block = BLOCKS.registerSimpleBlock(name, properties);
        BLOCK_ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    /**
     * Registers a plain item for every block in a stone set
     *
     * @param set the stone set
     * @return the stone set
     */
    private static StoneSet registerStoneSet(StoneSet set) {
        set.all().forEach(BLOCK_ITEMS::registerSimpleBlockItem);
        return set;
    }

    /**
     * Block properties for a cauldron, matching the vanilla cauldron
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties cauldronProperties() {
        return BlockBehaviour.Properties.of()
                .requiresCorrectToolForDrops()
                .strength(2.0F)
                .noOcclusion();
    }

    /**
     * Block properties for the blocks of a huge Entropic fungus, matching vanilla mushroom blocks
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties hugeFungusProperties() {
        return BlockBehaviour.Properties.of()
                .instrument(NoteBlockInstrument.BASS)
                .strength(0.2F)
                .randomTicks()
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }

    /**
     * Block properties for the Twisted Brick blocks, matching vanilla bricks
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties twistedBrickProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_PURPLE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(2.0F, 6.0F);
    }

    /**
     * Block properties for a small flower, matching vanilla flowers
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties flowerProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .instabreak()
                .sound(SoundType.GRASS)
                .offsetType(BlockBehaviour.OffsetType.XZ)
                .pushReaction(PushReaction.POPPED);
    }

    /**
     * Block properties for a sprout planted from petals
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties sproutProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollision()
                .instabreak()
                .randomTicks()
                .sound(SoundType.CROP)
                .pushReaction(PushReaction.POPPED);
    }

    /**
     * Block properties for a potted plant, matching vanilla flower pots
     *
     * @return the properties
     */
    private static BlockBehaviour.Properties flowerPotProperties() {
        return BlockBehaviour.Properties.of()
                .instabreak()
                .noOcclusion()
                .pushReaction(PushReaction.POPPED);
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        BLOCK_ITEMS.register(eventBus);
    }
}
