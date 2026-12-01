package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.EquoriaConfig;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;
import site.scalarstudios.equoria.entropy.Entropy;

/**
 * Cures its chunk. Each tick it checks the next few blocks of the chunk (mendSpeed in the config), from the bottom of
 * the world to the top, and cures every Entropic block it finds. Once it reaches the top it starts again from the
 * bottom.
 */
public class MendbloomBlockEntity extends BlockEntity {
    // The next block of the chunk to check, counting up through each layer of 16 by 16 blocks
    private int cursor;

    public MendbloomBlockEntity(BlockPos pos, BlockState state) {
        super(EquoriaBlockEntities.MENDBLOOM.get(), pos, state);
    }

    /**
     * Checks the next few blocks of the chunk and cures the Entropic ones
     *
     * @param level the level
     */
    public void serverTick(ServerLevel level) {
        int chunkX = worldPosition.getX() & ~15;
        int chunkZ = worldPosition.getZ() & ~15;
        int blocksInChunk = 16 * 16 * level.getHeight();
        int toCheck = EquoriaConfig.MEND_SPEED.get();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int i = 0; i < toCheck; i++) {
            cursor = (cursor + 1) % blocksInChunk;
            pos.set(chunkX + (cursor & 15), level.getMinY() + (cursor >> 8), chunkZ + ((cursor >> 4) & 15));
            Entropy.cure(level, pos);
        }
    }
}
