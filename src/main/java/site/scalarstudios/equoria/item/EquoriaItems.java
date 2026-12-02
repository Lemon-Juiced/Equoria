package site.scalarstudios.equoria.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.block.stone.StoneSet;
import site.scalarstudios.equoria.item.balance.BalanceMaterials;
import site.scalarstudios.equoria.item.tool.BlinkpetalItem;
import site.scalarstudios.equoria.item.tool.DawnCenserItem;
import site.scalarstudios.equoria.item.tool.DuskpearlCharmItem;
import site.scalarstudios.equoria.item.tool.PetalstepAnkletItem;
import site.scalarstudios.equoria.item.tool.PetalstrideSashItem;
import site.scalarstudios.equoria.item.tool.VeilpetalPendantItem;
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
    public static final DeferredItem<BlockItem> TWISTED_OOZE = ITEMS.registerSimpleBlockItem(EquoriaBlocks.TWISTED_OOZE);
    public static final DeferredItem<BlockItem> ENTROPIC_REEDS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_REEDS);
    public static final DeferredItem<BlockItem> ENTROPIC_CACTUS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_CACTUS);
    public static final DeferredItem<BlockItem> ENTROPIC_FUNGUS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_FUNGUS);
    public static final DeferredItem<BlockItem> ENTROPIC_FUNGUS_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_FUNGUS_BLOCK);
    public static final DeferredItem<BlockItem> ENTROPIC_FUNGUS_STEM = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_FUNGUS_STEM);
    public static final DeferredItem<BlockItem> RIFT_WEED = ITEMS.registerSimpleBlockItem(EquoriaBlocks.RIFT_WEED);
    public static final DeferredItem<BlockItem> ENTROPIC_CORAL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_CORAL);
    public static final DeferredItem<BlockItem> ENTROPIC_CORAL_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_CORAL_BLOCK);

    // Entropic Gem and Ingot Blocks
    public static final DeferredItem<BlockItem> ENTROPIC_GEM_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_GEM_BLOCK);
    public static final DeferredItem<BlockItem> ENTROPIC_INGOT_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.ENTROPIC_INGOT_BLOCK);
    public static final DeferredItem<BlockItem> SUNSPROUT = ITEMS.registerSimpleBlockItem(EquoriaBlocks.SUNSPROUT);
    public static final DeferredItem<BlockItem> RADIANT_GEM_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.RADIANT_GEM_BLOCK);
    public static final DeferredItem<BlockItem> RADIANT_INGOT_BLOCK = ITEMS.registerSimpleBlockItem(EquoriaBlocks.RADIANT_INGOT_BLOCK);

    // Twisted Bricks
    public static final DeferredItem<BlockItem> TWISTED_BRICKS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.TWISTED_BRICKS);
    public static final DeferredItem<BlockItem> TWISTED_BRICK_STAIRS = ITEMS.registerSimpleBlockItem(EquoriaBlocks.TWISTED_BRICK_STAIRS);
    public static final DeferredItem<BlockItem> TWISTED_BRICK_SLAB = ITEMS.registerSimpleBlockItem(EquoriaBlocks.TWISTED_BRICK_SLAB);
    public static final DeferredItem<BlockItem> TWISTED_BRICK_WALL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.TWISTED_BRICK_WALL);

    // Flowers
    public static final DeferredItem<BlockItem> DAWNBELL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.DAWNBELL);
    public static final DeferredItem<BlockItem> DUSKBELL = ITEMS.registerSimpleBlockItem(EquoriaBlocks.DUSKBELL);
    public static final DeferredItem<BlockItem> WARDBLOOM = ITEMS.registerSimpleBlockItem(EquoriaBlocks.WARDBLOOM);
    public static final DeferredItem<BlockItem> MENDBLOOM = ITEMS.registerSimpleBlockItem(EquoriaBlocks.MENDBLOOM);

    // Petals (each can be planted as a sprout that grows into its flower)
    public static final DeferredItem<BlockItem> PURE_PETAL = registerPetal("pure_petal", EquoriaBlocks.DAWNBELL_SPROUT);
    public static final DeferredItem<BlockItem> UMBRAL_PETAL = registerPetal("umbral_petal", EquoriaBlocks.DUSKBELL_SPROUT);
    public static final DeferredItem<BlockItem> ENTROPIC_PETAL = registerPetal("entropic_petal", EquoriaBlocks.ENTROPIC_FLOWER_SPROUT);

    // Materials
    public static final DeferredItem<Item> ENTROPIC_GEM = ITEMS.registerSimpleItem("entropic_gem");
    public static final DeferredItem<Item> ENTROPIC_INGOT = ITEMS.registerSimpleItem("entropic_ingot");
    public static final DeferredItem<Item> RADIANT_GEM = ITEMS.registerSimpleItem("radiant_gem");
    public static final DeferredItem<Item> RADIANT_INGOT = ITEMS.registerSimpleItem("radiant_ingot");

    // Balance tier (above Netherite), made on a smithing table from Netherite gear
    public static final DeferredItem<Item> BALANCE_INGOT = ITEMS.registerItem("balance_ingot", Item::new, () -> new Item.Properties().fireResistant().rarity(Rarity.EPIC));
    public static final DeferredItem<SmithingTemplateItem> BALANCE_UPGRADE_SMITHING_TEMPLATE = ITEMS.registerItem("balance_upgrade_smithing_template", BalanceMaterials::createUpgradeTemplate, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final DeferredItem<Item> BALANCE_SWORD = ITEMS.registerItem("balance_sword", Item::new, () -> balance().sword(BalanceMaterials.TOOL, 3.0F, -2.4F));
    public static final DeferredItem<Item> BALANCE_SHOVEL = ITEMS.registerItem("balance_shovel", Item::new, () -> balance().shovel(BalanceMaterials.TOOL, 1.5F, -3.0F));
    public static final DeferredItem<Item> BALANCE_PICKAXE = ITEMS.registerItem("balance_pickaxe", Item::new, () -> balance().pickaxe(BalanceMaterials.TOOL, 1.0F, -2.8F));
    public static final DeferredItem<Item> BALANCE_AXE = ITEMS.registerItem("balance_axe", Item::new, () -> balance().axe(BalanceMaterials.TOOL, 5.0F, -3.0F));
    public static final DeferredItem<Item> BALANCE_HOE = ITEMS.registerItem("balance_hoe", Item::new, () -> balance().hoe(BalanceMaterials.TOOL, -5.0F, 0.0F));
    public static final DeferredItem<Item> BALANCE_SPEAR = ITEMS.registerItem("balance_spear", Item::new, () -> balance().spear(BalanceMaterials.TOOL, 1.15F, 1.2F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F));
    public static final DeferredItem<Item> BALANCE_HELMET = ITEMS.registerItem("balance_helmet", Item::new, () -> balance().humanoidArmor(BalanceMaterials.ARMOR, ArmorType.HELMET));
    public static final DeferredItem<Item> BALANCE_CHESTPLATE = ITEMS.registerItem("balance_chestplate", Item::new, () -> balance().humanoidArmor(BalanceMaterials.ARMOR, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> BALANCE_LEGGINGS = ITEMS.registerItem("balance_leggings", Item::new, () -> balance().humanoidArmor(BalanceMaterials.ARMOR, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> BALANCE_BOOTS = ITEMS.registerItem("balance_boots", Item::new, () -> balance().humanoidArmor(BalanceMaterials.ARMOR, ArmorType.BOOTS));
    public static final DeferredItem<Item> BALANCE_HORSE_ARMOR = ITEMS.registerItem("balance_horse_armor", Item::new, () -> balance().horseArmor(BalanceMaterials.ARMOR));
    public static final DeferredItem<Item> BALANCE_NAUTILUS_ARMOR = ITEMS.registerItem("balance_nautilus_armor", Item::new, () -> balance().nautilusArmor(BalanceMaterials.ARMOR));
    public static final DeferredItem<Item> DUSKPEARL = ITEMS.registerItem("duskpearl", Item::new, () -> new Item.Properties().stacksTo(16));

    // Stone Sets
    static {
        registerStoneSet(EquoriaBlocks.PURESTONE);
        registerStoneSet(EquoriaBlocks.UMBRALSTONE);
    }

    // Cauldrons
    public static final DeferredItem<BlockItem> COPPER_CAULDRON = ITEMS.registerSimpleBlockItem(EquoriaBlocks.COPPER_CAULDRON);
    public static final DeferredItem<BlockItem> PURESTONE_CAULDRON = ITEMS.registerSimpleBlockItem(EquoriaBlocks.PURESTONE_CAULDRON);
    public static final DeferredItem<BlockItem> UMBRALSTONE_CAULDRON = ITEMS.registerSimpleBlockItem(EquoriaBlocks.UMBRALSTONE_CAULDRON);

    // Tools
    public static final DeferredItem<DuskpearlCharmItem> DUSKPEARL_CHARM = ITEMS.registerItem("duskpearl_charm", DuskpearlCharmItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final DeferredItem<DawnCenserItem> DAWN_CENSER = ITEMS.registerItem("dawn_censer", DawnCenserItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final DeferredItem<BlinkpetalItem> BLINKPETAL = ITEMS.registerItem("blinkpetal", properties -> new BlinkpetalItem(properties, 8.0), () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final DeferredItem<BlinkpetalItem> GREATER_BLINKPETAL = ITEMS.registerItem("greater_blinkpetal", properties -> new BlinkpetalItem(properties, 16.0), () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
    public static final DeferredItem<PetalstepAnkletItem> PETALSTEP_ANKLET = ITEMS.registerItem("petalstep_anklet", properties -> new PetalstepAnkletItem(properties, false), () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final DeferredItem<PetalstepAnkletItem> GREATER_PETALSTEP_ANKLET = ITEMS.registerItem("greater_petalstep_anklet", properties -> new PetalstepAnkletItem(properties, true), () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
    public static final DeferredItem<VeilpetalPendantItem> VEILPETAL_PENDANT = ITEMS.registerItem("veilpetal_pendant", VeilpetalPendantItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
    public static final DeferredItem<PetalstrideSashItem> PETALSTRIDE_SASH = ITEMS.registerItem("petalstride_sash", PetalstrideSashItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final DeferredItem<WayrootItem> WAYROOT = ITEMS.registerItem("wayroot", WayrootItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));


    /**
     * Makes the properties every Balance tool and armor piece shares: it can't burn, like Netherite, and it's epic
     *
     * @return the properties
     */
    private static Item.Properties balance() {
        return new Item.Properties().fireResistant().rarity(Rarity.EPIC);
    }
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
