package site.scalarstudios.equoria;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = Equoria.MODID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = Equoria.MODID, value = Dist.CLIENT)
public class EquoriaClient {
    public EquoriaClient(ModContainer container) {}

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {}
}
