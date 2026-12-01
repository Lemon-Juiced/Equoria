package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * A full Entropic block (grass, dirt or stone) that spreads Entropy to the blocks around it.
 */
public class EntropicBlock extends Block {
    public EntropicBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (Entropy.shouldSpread(random)) {
            Entropy.spread(level, pos, random);
        }
    }
}
