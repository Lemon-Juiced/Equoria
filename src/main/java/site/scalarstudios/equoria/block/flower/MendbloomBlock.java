package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;

/**
 * A flower that cures every Entropic block in its chunk over time
 */
public class MendbloomBlock extends FlowerBlock implements EntityBlock {
    public MendbloomBlock(BlockBehaviour.Properties properties) {
        super(MobEffects.REGENERATION, 6.0F, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MendbloomBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide() || type != EquoriaBlockEntities.MENDBLOOM.get()) {
            return null;
        }
        return (BlockEntityTicker<T>) (BlockEntityTicker<MendbloomBlockEntity>) (tickLevel, pos, tickState, mendbloom) -> mendbloom.serverTick((ServerLevel) tickLevel);
    }
}
