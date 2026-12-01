package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;

/**
 * Marks a chunk as warded. It holds no data: Entropy checks whether its chunk has one (see Entropy#isWarded).
 */
public class WardbloomBlockEntity extends BlockEntity {
    public WardbloomBlockEntity(BlockPos pos, BlockState state) {
        super(EquoriaBlockEntities.WARDBLOOM.get(), pos, state);
    }
}
