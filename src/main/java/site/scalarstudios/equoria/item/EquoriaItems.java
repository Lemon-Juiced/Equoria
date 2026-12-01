package site.scalarstudios.equoria.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.block.stone.StoneSet;
import site.scalarstudios.equoria.item.tool.WayrootItem;

public class EquoriaItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Equoria.MODID);

    // Entropic Bloom
    public static final DeferredItem<BlockItem> ENTROPIC_BLOOM = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_BLOOM);

    // Entropic Blocks
    public static final DeferredItem<BlockItem> ENTROPIC_GRASS_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_GRASS_BLOCK);
    public static final DeferredItem<BlockItem> ENTROPIC_DIRT = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_DIRT);
    public static final DeferredItem<BlockItem> ENTROPIC_STONE = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_STONE);
    public static final DeferredItem<BlockItem> ENTROPIC_SAND = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_SAND);
    public static final DeferredItem<BlockItem> ENTROPIC_GRAVEL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_GRAVEL);
    public static final DeferredItem<BlockItem> ENTROPIC_LOG = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_LOG);
    public static final DeferredItem<BlockItem> ENTROPIC_LEAVES = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_LEAVES);
    public static final DeferredItem<BlockItem> ENTROPIC_SHRUB = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_SHRUB);
    public static final DeferredItem<BlockItem> ENTROPIC_FLOWER = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_FLOWER);
    public static final DeferredItem<BlockItem> ENTROPIC_TENDRILS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_TENDRILS);

    // Flowers
    public static final DeferredItem<BlockItem> DAWNBELL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.DAWNBELL);
    public static final DeferredItem<BlockItem> DUSKBELL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.DUSKBELL);

    // Petals (each can be planted as a sprout that grows into its flower)
    public static final DeferredItem<BlockItem> PURE_PETAL = registerPetal("pure_petal", EquoriaBlocks.DAWNBELL_SPROUT);
    public static final DeferredItem<BlockItem> UMBRAL_PETAL = registerPetal("umbral_petal", EquoriaBlocks.DUSKBELL_SPROUT);
    public static final DeferredItem<BlockItem> ENTROPIC_PETAL = registerPetal("entropic_petal", EquoriaBlocks.ENTROPIC_FLOWER_SPROUT);

    // Materials
    public static final DeferredItem<Item> DUSKPEARL = ITEMS.registerItem("duskpearl", Item::new, () -> new Item.Properties().stacksTo(16));

    // Stone Sets
    static {
        registerStoneSet(EquoriaBlocks.PURESTONE);
        registerStoneSet(EquoriaBlocks.UMBRALSTONE);
    }

    // Tools
    public static final DeferredItem<WayrootItem> WAYROOT = ITEMS.registerItem("wayroot", WayrootItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));

    /**
     * Registers petals that plant the given sprout, the same way seeds plant crops
     *
     * @param name the petals' registry name
     * @param sprout the sprout the petals plant
     * @return the registered petals
     */
    private static DeferredItem<BlockItem> registerPetal(String name, DeferredBlock<? extends Block> sprout) {
        return ITEMS.registerItem(name, properties -> new BlockItem(sprout.get(), properties), () -> new Item.Properties().useItemDescriptionPrefix());
    }

    /**
     * Registers a block item for every block in a stone set
     *
     * @param set the stone set
     */
    private static void registerStoneSet(StoneSet set) {
        set.all().forEach(ITEMS::registerSimpleBlockItem);
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
