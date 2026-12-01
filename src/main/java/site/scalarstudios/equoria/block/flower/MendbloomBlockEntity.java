package site.scalarstudios.equoria.block.flower;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.block.state.BlockState;
import site.scalarstudios.equoria.EquoriaConfig;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;
import site.scalarstudios.equoria.entropy.Entropy;
import site.scalarstudios.equoria.entropy.EquoriaTags;

/**
 * Wards and cures its chunk. Like a Wardbloom, it stops Entropy from spreading into or within its chunk (see
 * Entropy#isWarded). On top of that, each tick it checks the next few blocks of the chunk (mendSpeed in the config),
 * from the bottom of the world to the top, and cures every Entropic block it finds. Sections of the chunk with no
 * Entropic blocks are skipped without checking each block. Once it reaches the top it starts again from the bottom.
 */
public class MendbloomBlockEntity extends BlockEntity {
    private static final int BLOCKS_PER_SECTION = 16 * 16 * 16;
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
        LevelChunk chunk = level.getChunkAt(worldPosition);
        LevelChunkSection[] sections = chunk.getSections();
        int chunkX = worldPosition.getX() & ~15;
        int chunkZ = worldPosition.getZ() & ~15;
        int blocksInChunk = BLOCKS_PER_SECTION * sections.length;
        int toCheck = EquoriaConfig.MEND_SPEED.get();
        // Stops it from looping forever over a chunk that's fully cured
        int sectionsSkipped = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        while (toCheck > 0 && sectionsSkipped <= sections.length) {
            cursor %= blocksInChunk;
            LevelChunkSection section = sections[cursor / BLOCKS_PER_SECTION];
            if (section.hasOnlyAir() || !section.maybeHas(state -> state.is(EquoriaTags.ENTROPIC))) {
                // Jump to the start of the next section
                cursor = (cursor / BLOCKS_PER_SECTION + 1) * BLOCKS_PER_SECTION;
                sectionsSkipped++;
                continue;
            }
            pos.set(chunkX + (cursor & 15), level.getMinY() + (cursor >> 8), chunkZ + ((cursor >> 4) & 15));
            Entropy.cure(level, pos);
            cursor++;
            toCheck--;
        }
    }
}
