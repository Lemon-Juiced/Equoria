package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * Entropic Leaves, which decay like normal leaves and spread Entropy to the blocks around them.
 */
public class EntropicLeavesBlock extends UntintedParticleLeavesBlock {
    public EntropicLeavesBlock(float leafParticleChance, ParticleOptions leafParticle, BlockBehaviour.Properties properties) {
        super(leafParticleChance, leafParticle, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this.decaying(state)) {
            super.randomTick(state, level, pos, random);
        } else if (Entropy.shouldSpread(random)) {
            Entropy.spread(level, pos, random);
        }
    }
}
