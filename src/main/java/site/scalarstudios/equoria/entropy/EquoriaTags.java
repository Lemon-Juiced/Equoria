package site.scalarstudios.equoria.entropy;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import site.scalarstudios.equoria.Equoria;

public class EquoriaTags {
    // Every block Entropy has taken over (used to check whether Entropy is next to a block)
    public static final TagKey<Block> ENTROPIC = block("entropic");

    // What Entropy turns each kind of block into, see Entropy#corrupt
    public static final TagKey<Block> CORRUPTS_TO_GRASS = block("corrupts_to/entropic_grass_block");
    public static final TagKey<Block> CORRUPTS_TO_DIRT = block("corrupts_to/entropic_dirt");
    public static final TagKey<Block> CORRUPTS_TO_STONE = block("corrupts_to/entropic_stone");
    public static final TagKey<Block> CORRUPTS_TO_SAND = block("corrupts_to/entropic_sand");
    public static final TagKey<Block> CORRUPTS_TO_GRAVEL = block("corrupts_to/entropic_gravel");
    public static final TagKey<Block> CORRUPTS_TO_LOG = block("corrupts_to/entropic_log");
    public static final TagKey<Block> CORRUPTS_TO_LEAVES = block("corrupts_to/entropic_leaves");
    public static final TagKey<Block> CORRUPTS_TO_SHRUB = block("corrupts_to/entropic_shrub");
    public static final TagKey<Block> CORRUPTS_TO_FLOWER = block("corrupts_to/entropic_flower");

    /**
     * Creates an Equoria block tag
     *
     * @param path the tag's path, e.g. entropic
     * @return the tag, e.g. equoria:entropic
     */
    private static TagKey<Block> block(String path) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Equoria.MODID, path));
    }
}
