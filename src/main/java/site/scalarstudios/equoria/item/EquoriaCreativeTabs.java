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

    // Items (tools and materials)
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ITEMS_TAB = CREATIVE_MODE_TABS.register("items", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.items"))
            .icon(() -> new ItemStack(EquoriaItems.WAYROOT.get()))
            .build());

    // Blocks (Entropic blocks and stone sets)
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCKS_TAB = CREATIVE_MODE_TABS.register("blocks", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.blocks"))
            .icon(() -> new ItemStack(EquoriaItems.ENTROPIC_GRASS_BLOCK.get()))
            .withTabsBefore(ITEMS_TAB.getKey())
            .build());

    // Flowers (flowers and the petals that plant them)
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FLOWERS_TAB = CREATIVE_MODE_TABS.register("flowers", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.equoria.flowers"))
            .icon(() -> new ItemStack(EquoriaItems.DAWNBELL.get()))
            .withTabsBefore(BLOCKS_TAB.getKey())
            .build());

    public static void registerTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == ITEMS_TAB.get()) {
            event.accept(EquoriaItems.WAYROOT.get());
            event.accept(EquoriaItems.DUSKPEARL.get());
        }

        if (event.getTab() == BLOCKS_TAB.get()) {
            event.accept(EquoriaItems.ENTROPIC_BLOOM.get());
            event.accept(EquoriaItems.ENTROPIC_GRASS_BLOCK.get());
            event.accept(EquoriaItems.ENTROPIC_DIRT.get());
            event.accept(EquoriaItems.ENTROPIC_STONE.get());
            event.accept(EquoriaItems.ENTROPIC_SAND.get());
            event.accept(EquoriaItems.ENTROPIC_GRAVEL.get());
            event.accept(EquoriaItems.ENTROPIC_LOG.get());
            event.accept(EquoriaItems.ENTROPIC_LEAVES.get());
            event.accept(EquoriaItems.ENTROPIC_SHRUB.get());
            event.accept(EquoriaItems.ENTROPIC_TENDRILS.get());
            EquoriaBlocks.PURESTONE.all().forEach(event::accept);
            EquoriaBlocks.UMBRALSTONE.all().forEach(event::accept);
        }

        if (event.getTab() == FLOWERS_TAB.get()) {
            event.accept(EquoriaItems.DAWNBELL.get());
            event.accept(EquoriaItems.PURE_PETAL.get());
            event.accept(EquoriaItems.DUSKBELL.get());
            event.accept(EquoriaItems.UMBRAL_PETAL.get());
            event.accept(EquoriaItems.ENTROPIC_FLOWER.get());
            event.accept(EquoriaItems.ENTROPIC_PETAL.get());
        }
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
