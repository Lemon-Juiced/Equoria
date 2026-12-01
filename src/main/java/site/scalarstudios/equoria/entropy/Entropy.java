package site.scalarstudios.equoria.entropy;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import site.scalarstudios.equoria.EquoriaConfig;
import site.scalarstudios.equoria.block.entropic.EntropicTendrilsBlock;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.block.flower.MendbloomBlockEntity;
import site.scalarstudios.equoria.block.flower.WardbloomBlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * How Entropy corrupts and spreads. Which vanilla blocks become which Entropic block is set by the
 * equoria:corrupts_to block tags, so it can be changed with a datapack.
 */
public class Entropy {
    private static final List<Map.Entry<TagKey<Block>, Supplier<? extends Block>>> CONVERSIONS = List.of(
            Map.entry(EquoriaTags.CORRUPTS_TO_GRASS, EquoriaBlocks.ENTROPIC_GRASS_BLOCK),
            Map.entry(EquoriaTags.CORRUPTS_TO_DIRT, EquoriaBlocks.ENTROPIC_DIRT),
            Map.entry(EquoriaTags.CORRUPTS_TO_STONE, EquoriaBlocks.ENTROPIC_STONE),
            Map.entry(EquoriaTags.CORRUPTS_TO_SAND, EquoriaBlocks.ENTROPIC_SAND),
            Map.entry(EquoriaTags.CORRUPTS_TO_GRAVEL, EquoriaBlocks.ENTROPIC_GRAVEL),
            Map.entry(EquoriaTags.CORRUPTS_TO_LOG, EquoriaBlocks.ENTROPIC_LOG),
            Map.entry(EquoriaTags.CORRUPTS_TO_LEAVES, EquoriaBlocks.ENTROPIC_LEAVES),
            Map.entry(EquoriaTags.CORRUPTS_TO_SHRUB, EquoriaBlocks.ENTROPIC_SHRUB),
            Map.entry(EquoriaTags.CORRUPTS_TO_FLOWER, EquoriaBlocks.ENTROPIC_FLOWER),
            Map.entry(EquoriaTags.CORRUPTS_TO_TENDRILS, EquoriaBlocks.ENTROPIC_TENDRILS),
            Map.entry(EquoriaTags.CORRUPTS_TO_TWISTED_OOZE, EquoriaBlocks.TWISTED_OOZE),
            Map.entry(EquoriaTags.CORRUPTS_TO_REEDS, EquoriaBlocks.ENTROPIC_REEDS),
            Map.entry(EquoriaTags.CORRUPTS_TO_CACTUS, EquoriaBlocks.ENTROPIC_CACTUS),
            Map.entry(EquoriaTags.CORRUPTS_TO_FUNGUS, EquoriaBlocks.ENTROPIC_FUNGUS),
            Map.entry(EquoriaTags.CORRUPTS_TO_FUNGUS_BLOCK, EquoriaBlocks.ENTROPIC_FUNGUS_BLOCK),
            Map.entry(EquoriaTags.CORRUPTS_TO_FUNGUS_STEM, EquoriaBlocks.ENTROPIC_FUNGUS_STEM),
            Map.entry(EquoriaTags.CORRUPTS_TO_RIFT_WEED, EquoriaBlocks.RIFT_WEED),
            Map.entry(EquoriaTags.CORRUPTS_TO_CORAL, EquoriaBlocks.ENTROPIC_CORAL),
            Map.entry(EquoriaTags.CORRUPTS_TO_CORAL_BLOCK, EquoriaBlocks.ENTROPIC_CORAL_BLOCK),
            Map.entry(EquoriaTags.CORRUPTS_TO_GEM_BLOCK, EquoriaBlocks.ENTROPIC_GEM_BLOCK),
            Map.entry(EquoriaTags.CORRUPTS_TO_INGOT_BLOCK, EquoriaBlocks.ENTROPIC_INGOT_BLOCK)
    );

    // What each Entropic block turns back into when cured, if it doesn't remember what it was (see EntropyMemory). A
    // block mapped to null (like the Tendrils) is removed instead. Blocks of Entropic Gem and Ingot aren't cured.
    private static final Map<Supplier<? extends Block>, Supplier<Block>> CURES = Map.ofEntries(
            Map.entry(EquoriaBlocks.ENTROPIC_BLOOM, () -> null),
            Map.entry(EquoriaBlocks.ENTROPIC_GRASS_BLOCK, () -> Blocks.GRASS_BLOCK),
            Map.entry(EquoriaBlocks.ENTROPIC_DIRT, () -> Blocks.DIRT),
            Map.entry(EquoriaBlocks.ENTROPIC_STONE, () -> Blocks.STONE),
            Map.entry(EquoriaBlocks.ENTROPIC_SAND, () -> Blocks.SAND),
            Map.entry(EquoriaBlocks.ENTROPIC_GRAVEL, () -> Blocks.GRAVEL),
            Map.entry(EquoriaBlocks.ENTROPIC_LOG, () -> Blocks.OAK_LOG),
            Map.entry(EquoriaBlocks.ENTROPIC_LEAVES, () -> Blocks.OAK_LEAVES),
            Map.entry(EquoriaBlocks.ENTROPIC_SHRUB, () -> Blocks.SHORT_GRASS),
            Map.entry(EquoriaBlocks.ENTROPIC_FLOWER, () -> Blocks.POPPY),
            Map.entry(EquoriaBlocks.ENTROPIC_TENDRILS, () -> null),
            Map.entry(EquoriaBlocks.TWISTED_OOZE, () -> Blocks.CLAY),
            Map.entry(EquoriaBlocks.ENTROPIC_REEDS, () -> Blocks.SUGAR_CANE),
            Map.entry(EquoriaBlocks.ENTROPIC_CACTUS, () -> Blocks.CACTUS),
            Map.entry(EquoriaBlocks.ENTROPIC_FUNGUS, () -> Blocks.BROWN_MUSHROOM),
            Map.entry(EquoriaBlocks.ENTROPIC_FUNGUS_BLOCK, () -> Blocks.RED_MUSHROOM_BLOCK),
            Map.entry(EquoriaBlocks.ENTROPIC_FUNGUS_STEM, () -> Blocks.MUSHROOM_STEM),
            Map.entry(EquoriaBlocks.RIFT_WEED, () -> Blocks.SEAGRASS),
            Map.entry(EquoriaBlocks.ENTROPIC_CORAL, () -> Blocks.TUBE_CORAL),
            Map.entry(EquoriaBlocks.ENTROPIC_CORAL_BLOCK, () -> Blocks.TUBE_CORAL_BLOCK)
    );

    /**
     * Gets the Entropic version of a block, keeping any block state properties both blocks share (a log's axis, a
     * leaf's distance, waterlogging and so on)
     *
     * @param state the block to corrupt
     * @return the corrupted block, or empty if Entropy can't corrupt it
     */
    public static Optional<BlockState> corrupt(BlockState state) {
        if (state.is(EquoriaTags.ENTROPIC) || state.is(EquoriaTags.ENTROPY_IMMUNE)) {
            return Optional.empty();
        }
        for (Map.Entry<TagKey<Block>, Supplier<? extends Block>> conversion : CONVERSIONS) {
            if (state.is(conversion.getKey())) {
                BlockState corrupted = conversion.getValue().get().defaultBlockState();
                for (Property<?> property : state.getProperties()) {
                    corrupted = copyProperty(state, corrupted, property);
                }
                return Optional.of(corrupted);
            }
        }
        return Optional.empty();
    }

    /**
     * Checks whether Entropy can corrupt a block
     *
     * @param state the block
     * @return true if the block has an Entropic version
     */
    public static boolean canCorrupt(BlockState state) {
        return corrupt(state).isPresent();
    }

    /**
     * Rolls whether an Entropic block spreads on this random tick, using the spreadChance config value
     *
     * @param random the random source
     * @return true if the block should spread
     */
    public static boolean shouldSpread(RandomSource random) {
        return random.nextInt(EquoriaConfig.SPREAD_CHANCE.get()) == 0;
    }

    /**
     * Spreads Entropy from a block to one random block next to it (including diagonally). If that block can be
     * corrupted it is, and if it's air or water that Entropy can't reach any other way (none of the blocks touching it
     * can be corrupted), Entropic Tendrils grow there instead. Nothing spreads into or within a chunk with a Wardbloom.
     *
     * @param level  the level
     * @param pos    the position of the block spreading Entropy
     * @param random the random source
     */
    public static void spread(ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos target = pos.offset(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
        if (target.equals(pos) || !level.isLoaded(target) || isWarded(level, pos) || isWarded(level, target)) {
            return;
        }
        if (tryCorrupt(level, target)) {
            return;
        }
        if (!isTouchingCorruptible(level, target)) {
            EntropicTendrilsBlock.grow(level, target, 1, random);
        }
    }

    /**
     * Corrupts a block if Entropy can. Tall plants (tall grass, tall flowers, sugar cane, cactus, kelp and so on) are
     * corrupted as a whole stack at once. If the Entropic version can't survive where the block is, such as a coral fan
     * on a wall or the top half of tall grass, the block withers away instead.
     *
     * @param level the level
     * @param pos   the block's position
     * @return true if the block was corrupted
     */
    public static boolean tryCorrupt(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!canCorrupt(state) || isWarded(level, pos)) {
            return false;
        }
        if (!state.is(EquoriaTags.CORRUPTS_AS_COLUMN)) {
            corruptAt(level, pos, state);
            return true;
        }
        BlockPos bottom = pos;
        while (isColumnPart(level.getBlockState(bottom.below()))) {
            bottom = bottom.below();
        }
        List<BlockPos> parts = new ArrayList<>();
        for (BlockPos part = bottom; isColumnPart(level.getBlockState(part)); part = part.above()) {
            parts.add(part);
        }
        // The whole stack changes before any neighbor is told, otherwise the top half of a two block plant (like tall
        // grass) breaks itself as soon as its bottom half changes
        for (BlockPos part : parts) {
            corruptAt(level, part, level.getBlockState(part), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
        for (BlockPos part : parts) {
            BlockState changed = level.getBlockState(part);
            changed.updateNeighbourShapes(level, part, Block.UPDATE_ALL);
            level.updateNeighborsAt(part, changed.getBlock(), null);
        }
        return true;
    }

    /**
     * Replaces a block with its Entropic version, or removes it if the Entropic version can't survive there
     *
     * @param level the level
     * @param pos   the block's position
     * @param state the block, which must be one Entropy can corrupt
     */
    private static void corruptAt(ServerLevel level, BlockPos pos, BlockState state) {
        corruptAt(level, pos, state, Block.UPDATE_ALL);
    }

    /**
     * Replaces a block with its Entropic version, or removes it if the Entropic version can't survive there
     *
     * @param level the level
     * @param pos   the block's position
     * @param state the block, which must be one Entropy can corrupt
     * @param flags the block update flags to use
     */
    private static void corruptAt(ServerLevel level, BlockPos pos, BlockState state, int flags) {
        BlockState corrupted = corrupt(state).orElseThrow();
        if (corrupted.canSurvive(level, pos)) {
            EntropyMemory.remember(level, pos, state, corrupted.getBlock());
            level.setBlock(pos, corrupted, flags);
        } else {
            level.setBlock(pos, level.getFluidState(pos).createLegacyBlock(), flags);
        }
    }

    /**
     * Checks whether a block is part of a tall plant that Entropy corrupts as a whole stack
     *
     * @param state the block
     * @return true if the block is a tall plant Entropy can corrupt
     */
    private static boolean isColumnPart(BlockState state) {
        return state.is(EquoriaTags.CORRUPTS_AS_COLUMN) && canCorrupt(state);
    }

    /**
     * Checks whether a block is in a chunk with a Wardbloom or Mendbloom, which Entropy can't spread into or within
     *
     * @param level the level
     * @param pos   the block's position
     * @return true if the block's chunk has a Wardbloom or Mendbloom
     */
    public static boolean isWarded(Level level, BlockPos pos) {
        return level.isLoaded(pos) && level.getChunkAt(pos).getBlockEntities().values().stream()
                .anyMatch(blockEntity -> blockEntity instanceof WardbloomBlockEntity || blockEntity instanceof MendbloomBlockEntity);
    }

    /**
     * Cures an Entropic block. It turns back into what it was before Entropy corrupted it if it remembers (it was never
     * broken), or otherwise into a default block, such as stone for Entropic Stone and oak logs for Entropic Logs.
     *
     * @param level the level
     * @param pos   the block's position
     * @return true if the block was cured
     */
    public static boolean cure(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!state.is(EquoriaTags.ENTROPIC)) {
            return false;
        }
        Map.Entry<Supplier<? extends Block>, Supplier<Block>> cure = CURES.entrySet().stream()
                .filter(entry -> state.is(entry.getKey().get()))
                .findFirst()
                .orElse(null);
        if (cure == null) {
            return false;
        }

        EntropyMemory.Memory memory = EntropyMemory.recall(level, pos);
        Block fallback = cure.getValue().get();
        BlockState cured;
        if (memory != null && state.is(memory.corrupted())) {
            cured = memory.original();
        } else if (fallback != null) {
            cured = fallback.defaultBlockState();
            for (Property<?> property : state.getProperties()) {
                cured = copyProperty(state, cured, property);
            }
        } else {
            cured = level.getFluidState(pos).createLegacyBlock();
        }
        level.setBlock(pos, cured, Block.UPDATE_ALL);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 4, 0.3, 0.3, 0.3, 0.0);
        return true;
    }

    /**
     * Checks whether any block on one of the six sides of a position can be corrupted
     *
     * @param level the level
     * @param pos   the position
     * @return true if one of the six neighboring blocks can be corrupted
     */
    public static boolean isTouchingCorruptible(LevelReader level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (canCorrupt(level.getBlockState(pos.relative(direction)))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Copies a block state property from one block to another, if the other block has it
     *
     * @param from     the block to copy the value from
     * @param to       the block to copy the value to
     * @param property the property to copy
     * @param <T>      the property's value type
     * @return the block copied to, with the property's value set if it has the property
     */
    private static <T extends Comparable<T>> BlockState copyProperty(BlockState from, BlockState to, Property<T> property) {
        return to.hasProperty(property) ? to.setValue(property, from.getValue(property)) : to;
    }
}
