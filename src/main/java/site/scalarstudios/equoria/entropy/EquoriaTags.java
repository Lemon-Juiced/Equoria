package site.scalarstudios.equoria.entropy;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import site.scalarstudios.equoria.Equoria;

public class EquoriaTags {
    // Every block Entropy has taken over (used to check whether Entropy is next to a block)
    public static final TagKey<Block> ENTROPIC = block("entropic");

    // Blocks Entropy can never corrupt, like the Wardbloom and Mendbloom
    public static final TagKey<Block> ENTROPY_IMMUNE = block("entropy_immune");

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
    public static final TagKey<Block> CORRUPTS_TO_TENDRILS = block("corrupts_to/entropic_tendrils");
    public static final TagKey<Block> CORRUPTS_TO_TWISTED_OOZE = block("corrupts_to/twisted_ooze");
    public static final TagKey<Block> CORRUPTS_TO_REEDS = block("corrupts_to/entropic_reeds");
    public static final TagKey<Block> CORRUPTS_TO_CACTUS = block("corrupts_to/entropic_cactus");
    public static final TagKey<Block> CORRUPTS_TO_FUNGUS = block("corrupts_to/entropic_fungus");
    public static final TagKey<Block> CORRUPTS_TO_FUNGUS_BLOCK = block("corrupts_to/entropic_fungus_block");
    public static final TagKey<Block> CORRUPTS_TO_FUNGUS_STEM = block("corrupts_to/entropic_fungus_stem");
    public static final TagKey<Block> CORRUPTS_TO_RIFT_WEED = block("corrupts_to/rift_weed");
    public static final TagKey<Block> CORRUPTS_TO_CORAL = block("corrupts_to/entropic_coral");
    public static final TagKey<Block> CORRUPTS_TO_CORAL_BLOCK = block("corrupts_to/entropic_coral_block");
    public static final TagKey<Block> CORRUPTS_TO_GEM_BLOCK = block("corrupts_to/entropic_gem_block");
    public static final TagKey<Block> CORRUPTS_TO_INGOT_BLOCK = block("corrupts_to/entropic_ingot_block");

    // What a Sunsprout purifies each kind of block on top of it into, see SunsproutBlock
    public static final TagKey<Block> PURIFIES_TO_GEM_BLOCK = block("purifies_to/radiant_gem_block");
    public static final TagKey<Block> PURIFIES_TO_INGOT_BLOCK = block("purifies_to/radiant_ingot_block");

    // Tall plants that are corrupted all at once, from the bottom of the stack up, so the upper parts don't break off
    public static final TagKey<Block> CORRUPTS_AS_COLUMN = block("corrupts_as_column");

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
