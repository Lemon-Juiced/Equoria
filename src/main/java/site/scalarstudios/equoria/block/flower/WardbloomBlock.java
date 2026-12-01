package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A flower that wards its chunk: Entropy can't spread into the chunk or within it while the Wardbloom is planted
 */
public class WardbloomBlock extends FlowerBlock implements EntityBlock {
    public WardbloomBlock(BlockBehaviour.Properties properties) {
        super(MobEffects.RESISTANCE, 6.0F, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WardbloomBlockEntity(pos, state);
    }
}
