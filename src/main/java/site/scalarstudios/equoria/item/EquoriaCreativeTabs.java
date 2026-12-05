package site.scalarstudios.equoria.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;

public class EquoriaCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Equoria.MODID);

    // Items (tools, materials and petals)
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ITEMS_TAB = CREATIVE_MODE_TABS.register("items", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.items"))
            .icon(() -> new ItemStack(EquoriaItems.WAYROOT.get()))
            .build());

    // Blocks (Entropic blocks and stone sets)
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCKS_TAB = CREATIVE_MODE_TABS.register("blocks", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.blocks"))
            .icon(() -> new ItemStack(EquoriaBlocks.ENTROPIC_GRASS_BLOCK.asItem()))
            .withTabsBefore(ITEMS_TAB.getId())
            .build());

    // Flowers
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FLOWERS_TAB = CREATIVE_MODE_TABS.register("flowers", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.flowers"))
            .icon(() -> new ItemStack(EquoriaBlocks.DAWNBELL.asItem()))
            .withTabsBefore(BLOCKS_TAB.getId())
            .build());

    public static void registerTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == ITEMS_TAB.get()) {
            event.accept(EquoriaItems.WAYROOT.get());
            event.accept(EquoriaItems.DUSKPEARL_CHARM.get());
            event.accept(EquoriaItems.DAWN_CENSER.get());
            event.accept(EquoriaItems.GREATER_DAWN_CENSER.get());
            event.accept(EquoriaItems.BLINKPETAL.get());
            event.accept(EquoriaItems.GREATER_BLINKPETAL.get());
            event.accept(EquoriaItems.PETALSTRIDE_SASH.get());
            event.accept(EquoriaItems.PETALSTEP_ANKLET.get());
            event.accept(EquoriaItems.GREATER_PETALSTEP_ANKLET.get());
            event.accept(EquoriaItems.VEILPETAL_PENDANT.get());
            event.accept(EquoriaItems.MIRRORBLOOM.get());
            event.accept(EquoriaItems.WHISPERLEAF.get());
            event.accept(EquoriaItems.PURE_PETAL.get());
            event.accept(EquoriaItems.UMBRAL_PETAL.get());
            event.accept(EquoriaItems.ENTROPIC_PETAL.get());
            event.accept(EquoriaItems.DUSKPEARL.get());
            event.accept(EquoriaItems.ENTROPIC_GEM.get());
            event.accept(EquoriaItems.ENTROPIC_INGOT.get());
            event.accept(EquoriaItems.RADIANT_GEM.get());
            event.accept(EquoriaItems.RADIANT_INGOT.get());
            event.accept(EquoriaItems.BALANCE_INGOT.get());
            event.accept(EquoriaItems.BALANCE_UPGRADE_SMITHING_TEMPLATE.get());
            event.accept(EquoriaItems.BALANCE_SWORD.get());
            event.accept(EquoriaItems.BALANCE_SPEAR.get());
            event.accept(EquoriaItems.BALANCE_SHOVEL.get());
            event.accept(EquoriaItems.BALANCE_PICKAXE.get());
            event.accept(EquoriaItems.BALANCE_AXE.get());
            event.accept(EquoriaItems.BALANCE_HOE.get());
            event.accept(EquoriaItems.BALANCE_HELMET.get());
            event.accept(EquoriaItems.BALANCE_CHESTPLATE.get());
            event.accept(EquoriaItems.BALANCE_LEGGINGS.get());
            event.accept(EquoriaItems.BALANCE_BOOTS.get());
            event.accept(EquoriaItems.BALANCE_HORSE_ARMOR.get());
            event.accept(EquoriaItems.BALANCE_NAUTILUS_ARMOR.get());
            event.accept(EquoriaBlocks.COPPER_CAULDRON.asItem());
            event.accept(EquoriaBlocks.PURESTONE_CAULDRON.asItem());
            event.accept(EquoriaBlocks.UMBRALSTONE_CAULDRON.asItem());
        }

        if (event.getTab() == BLOCKS_TAB.get()) {
            event.accept(EquoriaBlocks.ENTROPIC_GRASS_BLOCK.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_DIRT.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_STONE.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_SAND.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_GRAVEL.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_LOG.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_LEAVES.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_SHRUB.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_TENDRILS.asItem());
            event.accept(EquoriaBlocks.TWISTED_OOZE.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_REEDS.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_CACTUS.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_FUNGUS.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_FUNGUS_BLOCK.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_FUNGUS_STEM.asItem());
            event.accept(EquoriaBlocks.RIFT_WEED.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_CORAL.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_CORAL_BLOCK.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_GEM_BLOCK.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_INGOT_BLOCK.asItem());
            event.accept(EquoriaBlocks.RADIANT_GEM_BLOCK.asItem());
            event.accept(EquoriaBlocks.RADIANT_INGOT_BLOCK.asItem());
            EquoriaBlocks.PURESTONE.all().forEach(event::accept);
            EquoriaBlocks.UMBRALSTONE.all().forEach(event::accept);
            event.accept(EquoriaBlocks.TWISTED_BRICKS.asItem());
            event.accept(EquoriaBlocks.TWISTED_BRICK_STAIRS.asItem());
            event.accept(EquoriaBlocks.TWISTED_BRICK_SLAB.asItem());
            event.accept(EquoriaBlocks.TWISTED_BRICK_WALL.asItem());
        }

        if (event.getTab() == FLOWERS_TAB.get()) {
            event.accept(EquoriaBlocks.DAWNBELL.asItem());
            event.accept(EquoriaBlocks.DUSKBELL.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_BLOOM.asItem());
            event.accept(EquoriaBlocks.ENTROPIC_FLOWER.asItem());
            event.accept(EquoriaBlocks.WARDBLOOM.asItem());
            event.accept(EquoriaBlocks.MENDBLOOM.asItem());
            event.accept(EquoriaBlocks.SUNSPROUT.asItem());
        }
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
