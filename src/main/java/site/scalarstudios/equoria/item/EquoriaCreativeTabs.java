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
            .icon(() -> new ItemStack(EquoriaItems.ENTROPIC_GRASS_BLOCK.get()))
            .withTabsBefore(ITEMS_TAB.getId())
            .build());

    // Flowers
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FLOWERS_TAB = CREATIVE_MODE_TABS.register("flowers", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.flowers"))
            .icon(() -> new ItemStack(EquoriaItems.DAWNBELL.get()))
            .withTabsBefore(BLOCKS_TAB.getId())
            .build());

    public static void registerTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == ITEMS_TAB.get()) {
            event.accept(EquoriaItems.WAYROOT.get());
            event.accept(EquoriaItems.DUSKPEARL_CHARM.get());
            event.accept(EquoriaItems.DAWN_CENSER.get());
            event.accept(EquoriaItems.BLINKPETAL.get());
            event.accept(EquoriaItems.GREATER_BLINKPETAL.get());
            event.accept(EquoriaItems.PETALSTRIDE_SASH.get());
            event.accept(EquoriaItems.PETALSTEP_ANKLET.get());
            event.accept(EquoriaItems.GREATER_PETALSTEP_ANKLET.get());
            event.accept(EquoriaItems.VEILPETAL_PENDANT.get());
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
            event.accept(EquoriaItems.COPPER_CAULDRON.get());
            event.accept(EquoriaItems.PURESTONE_CAULDRON.get());
            event.accept(EquoriaItems.UMBRALSTONE_CAULDRON.get());
        }

        if (event.getTab() == BLOCKS_TAB.get()) {
            event.accept(EquoriaItems.ENTROPIC_GRASS_BLOCK.get());
            event.accept(EquoriaItems.ENTROPIC_DIRT.get());
            event.accept(EquoriaItems.ENTROPIC_STONE.get());
            event.accept(EquoriaItems.ENTROPIC_SAND.get());
            event.accept(EquoriaItems.ENTROPIC_GRAVEL.get());
            event.accept(EquoriaItems.ENTROPIC_LOG.get());
            event.accept(EquoriaItems.ENTROPIC_LEAVES.get());
            event.accept(EquoriaItems.ENTROPIC_SHRUB.get());
            event.accept(EquoriaItems.ENTROPIC_TENDRILS.get());
            event.accept(EquoriaItems.TWISTED_OOZE.get());
            event.accept(EquoriaItems.ENTROPIC_REEDS.get());
            event.accept(EquoriaItems.ENTROPIC_CACTUS.get());
            event.accept(EquoriaItems.ENTROPIC_FUNGUS.get());
            event.accept(EquoriaItems.ENTROPIC_FUNGUS_BLOCK.get());
            event.accept(EquoriaItems.ENTROPIC_FUNGUS_STEM.get());
            event.accept(EquoriaItems.RIFT_WEED.get());
            event.accept(EquoriaItems.ENTROPIC_CORAL.get());
            event.accept(EquoriaItems.ENTROPIC_CORAL_BLOCK.get());
            event.accept(EquoriaItems.ENTROPIC_GEM_BLOCK.get());
            event.accept(EquoriaItems.ENTROPIC_INGOT_BLOCK.get());
            event.accept(EquoriaItems.RADIANT_GEM_BLOCK.get());
            event.accept(EquoriaItems.RADIANT_INGOT_BLOCK.get());
            EquoriaBlocks.PURESTONE.all().forEach(event::accept);
            EquoriaBlocks.UMBRALSTONE.all().forEach(event::accept);
            event.accept(EquoriaItems.TWISTED_BRICKS.get());
            event.accept(EquoriaItems.TWISTED_BRICK_STAIRS.get());
            event.accept(EquoriaItems.TWISTED_BRICK_SLAB.get());
            event.accept(EquoriaItems.TWISTED_BRICK_WALL.get());
        }

        if (event.getTab() == FLOWERS_TAB.get()) {
            event.accept(EquoriaItems.DAWNBELL.get());
            event.accept(EquoriaItems.DUSKBELL.get());
            event.accept(EquoriaItems.ENTROPIC_BLOOM.get());
            event.accept(EquoriaItems.ENTROPIC_FLOWER.get());
            event.accept(EquoriaItems.WARDBLOOM.get());
            event.accept(EquoriaItems.MENDBLOOM.get());
            event.accept(EquoriaItems.SUNSPROUT.get());
        }
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
