package site.scalarstudios.equoria.entropy;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import site.scalarstudios.equoria.Equoria;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Remembers what each block Entropy corrupted used to be, saved with the chunk, so curing can put it back. A memory is
 * forgotten when the block is broken, so a corrupted block that's mined and placed somewhere else cures into the
 * default block instead (see Entropy#cure).
 */
public class EntropyMemory {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Equoria.MODID);

    /**
     * What a corrupted block used to be
     *
     * @param original  the block before Entropy corrupted it
     * @param corrupted the Entropic block it became, checked when curing so a different block placed there later isn't
     *                  turned into the original
     */
    public record Memory(BlockState original, Block corrupted) {}

    /**
     * One saved memory, with its position packed into a long
     *
     * @param pos       the block's position
     * @param original  the block before Entropy corrupted it
     * @param corrupted the Entropic block it became
     */
    private record Entry(long pos, BlockState original, Block corrupted) {
        private static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.LONG.fieldOf("pos").forGetter(Entry::pos),
                BlockState.CODEC.fieldOf("original").forGetter(Entry::original),
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("corrupted").forGetter(Entry::corrupted)
        ).apply(instance, Entry::new));
    }

    private static final MapCodec<Map<Long, Memory>> MAP_CODEC = Entry.CODEC.listOf().fieldOf("entries").xmap(
            entries -> {
                Map<Long, Memory> memories = new HashMap<>();
                entries.forEach(entry -> memories.put(entry.pos(), new Memory(entry.original(), entry.corrupted())));
                return memories;
            },
            memories -> memories.entrySet().stream()
                    .map(memory -> new Entry(memory.getKey(), memory.getValue().original(), memory.getValue().corrupted()))
                    .toList()
    );

    // The memories for every corrupted block in a chunk
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Map<Long, Memory>>> MEMORIES = ATTACHMENT_TYPES.register(
            "entropy_memories",
            () -> AttachmentType.<Map<Long, Memory>>builder(() -> new HashMap<>()).serialize(MAP_CODEC, memories -> !memories.isEmpty()).build()
    );

    /**
     * Remembers what a block was before Entropy corrupted it
     *
     * @param level     the level
     * @param pos       the block's position
     * @param original  the block before it was corrupted
     * @param corrupted the Entropic block it became
     */
    public static void remember(Level level, BlockPos pos, BlockState original, Block corrupted) {
        LevelChunk chunk = level.getChunkAt(pos);
        chunk.getData(MEMORIES).put(pos.asLong(), new Memory(original, corrupted));
        chunk.markUnsaved();
    }

    /**
     * Gets and forgets what a corrupted block used to be
     *
     * @param level the level
     * @param pos   the block's position
     * @return the memory, or null if there isn't one
     */
    public static Memory recall(Level level, BlockPos pos) {
        LevelChunk chunk = level.getChunkAt(pos);
        Map<Long, Memory> memories = chunk.getExistingDataOrNull(MEMORIES);
        if (memories == null) {
            return null;
        }
        Memory memory = memories.remove(pos.asLong());
        if (memory != null) {
            chunk.markUnsaved();
        }
        return memory;
    }

    /**
     * Forgets what a block used to be, used when the block is broken
     *
     * @param level the level
     * @param pos   the block's position
     */
    public static void forget(Level level, BlockPos pos) {
        recall(level, pos);
    }

    /**
     * Forgets the memories of several blocks, used when an explosion breaks them
     *
     * @param level     the level
     * @param positions the blocks' positions
     */
    public static void forgetAll(Level level, List<BlockPos> positions) {
        positions.forEach(pos -> forget(level, pos));
    }

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
