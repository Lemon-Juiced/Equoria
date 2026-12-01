package site.scalarstudios.equoria;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.item.component.EquoriaComponents;
import site.scalarstudios.equoria.item.EquoriaCreativeTabs;
import site.scalarstudios.equoria.item.EquoriaItems;

@Mod(Equoria.MODID)
public class Equoria {
    public static final String MODID = "equoria";

    public Equoria(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        // Register Config
        modContainer.registerConfig(ModConfig.Type.SYNCED, EquoriaConfig.SPEC);

        // Register Blocks, Items and Data Components
        EquoriaBlocks.register(modEventBus);
        EquoriaItems.register(modEventBus);
        EquoriaComponents.register(modEventBus);

        // Register Creative Tabs
        EquoriaCreativeTabs.register(modEventBus);
        modEventBus.addListener(EquoriaCreativeTabs::registerTabs);
    }

    private void commonSetup(FMLCommonSetupEvent event) {}
}
