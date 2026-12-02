package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.entropy.EquoriaTags;

/**
 * A full block flower that purifies whatever is placed on top of it: a Block of Diamond turns into a Block of Radiant
 * Gem and a Block of Gold into a Block of Radiant Ingot, 10 seconds after it's set there. It's the opposite of what
 * Entropy does to them.
 */
public class SunsproutBlock extends Block {
    // How long a block has to sit on top before it's purified, in ticks
    private static final int PURIFY_DELAY = 200;

    public SunsproutBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (purifiedForm(level.getBlockState(pos.above())) != null) {
            level.scheduleTick(pos, this, PURIFY_DELAY);
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction direction,
                                     BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (direction == Direction.UP && purifiedForm(neighborState) != null) {
            ticks.scheduleTick(pos, this, PURIFY_DELAY);
        }
        return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos above = pos.above();
        Block purified = purifiedForm(level.getBlockState(above));
        if (purified == null) {
            return;
        }
        level.setBlock(above, purified.defaultBlockState(), Block.UPDATE_ALL);
        level.sendParticles(ParticleTypes.END_ROD, above.getX() + 0.5, above.getY() + 0.5, above.getZ() + 0.5, 16, 0.4, 0.4, 0.4, 0.02);
        level.playSound(null, above, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 1.0F, 1.2F);
    }

    /**
     * Gets what a block turns into on top of a Sunsprout
     *
     * @param state the block
     * @return the Radiant block it becomes, or null if it isn't purified
     */
    private static Block purifiedForm(BlockState state) {
        if (state.is(EquoriaTags.PURIFIES_TO_GEM_BLOCK)) {
            return EquoriaBlocks.RADIANT_GEM_BLOCK.get();
        }
        if (state.is(EquoriaTags.PURIFIES_TO_INGOT_BLOCK)) {
            return EquoriaBlocks.RADIANT_INGOT_BLOCK.get();
        }
        return null;
    }
}
