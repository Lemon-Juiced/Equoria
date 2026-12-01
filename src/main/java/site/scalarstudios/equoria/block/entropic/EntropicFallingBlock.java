package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * An Entropic block that falls like sand or gravel and spreads Entropy to the blocks around it.
 */
public class EntropicFallingBlock extends ColoredFallingBlock {
    public EntropicFallingBlock(ColorRGBA dustColor, BlockBehaviour.Properties properties) {
        super(dustColor, properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (Entropy.shouldSpread(random)) {
            Entropy.spread(level, pos, random);
        }
    }
}
