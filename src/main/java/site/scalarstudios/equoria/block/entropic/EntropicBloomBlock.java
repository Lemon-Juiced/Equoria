package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * The Entropic Bloom, a starting point for Entropy. It spreads Entropy every random tick (unlike other Entropic
 * blocks, it ignores the spreadChance config value), starting with the block it's planted on.
 */
public class EntropicBloomBlock extends FlowerBlock {
    public EntropicBloomBlock(Holder<MobEffect> suspiciousStewEffect, float effectSeconds, BlockBehaviour.Properties properties) {
        super(suspiciousStewEffect, effectSeconds, properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!Entropy.tryCorrupt(level, pos.below())) {
            Entropy.spread(level, pos, random);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(3) == 0) {
            level.addParticle(
                    ParticleTypes.REVERSE_PORTAL,
                    pos.getX() + 0.3 + random.nextDouble() * 0.4,
                    pos.getY() + 0.5 + random.nextDouble() * 0.4,
                    pos.getZ() + 0.3 + random.nextDouble() * 0.4,
                    0.0, 0.02, 0.0
            );
        }
    }
}
