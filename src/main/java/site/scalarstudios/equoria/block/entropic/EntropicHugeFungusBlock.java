package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * What the blocks of huge mushrooms become (the Entropic Fungus Block and Entropic Fungus Stem). It connects to
 * itself like mushroom blocks do and spreads Entropy.
 */
public class EntropicHugeFungusBlock extends HugeMushroomBlock {
    public EntropicHugeFungusBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (Entropy.shouldSpread(random)) {
            Entropy.spread(level, pos, random);
        }
    }
}
