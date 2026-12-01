package site.scalarstudios.equoria;

import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.client.CauldronContentsOverlay;
import site.scalarstudios.equoria.client.ClientCauldronRecipes;
import site.scalarstudios.equoria.recipe.EquoriaRecipes;

import java.util.List;


@Mod(value = Equoria.MODID, dist = Dist.CLIENT)

@EventBusSubscriber(modid = Equoria.MODID, value = Dist.CLIENT)
public class EquoriaClient {
    public EquoriaClient(ModContainer container) {}

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {}

    /**
     * Tints the water in the cauldrons by biome, like the water in the vanilla cauldron
     *
     * @param event the event to register block tints with
     */
    @SubscribeEvent
    static void registerBlockTints(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.water()), EquoriaBlocks.COPPER_CAULDRON.get(), EquoriaBlocks.PURESTONE_CAULDRON.get(), EquoriaBlocks.UMBRALSTONE_CAULDRON.get());
    }

    /**
     * Adds the overlay that shows a cauldron's contents while the player looks at it
     *
     * @param event the event to register HUD layers with
     */
    @SubscribeEvent
    static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CROSSHAIR, Identifier.fromNamespaceAndPath(Equoria.MODID, "cauldron_contents"), new CauldronContentsOverlay());
    }

    /**
     * Keeps the cauldron recipes the server sends, before JEI starts and reads them
     *
     * @param event the event with the recipes the server sent
     */
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    static void onRecipesReceived(RecipesReceivedEvent event) {
        ClientCauldronRecipes.set(List.copyOf(event.getRecipeMap().byType(EquoriaRecipes.CAULDRON_TYPE.get())));
    }

    /**
     * Forgets the cauldron recipes when leaving a server
     *
     * @param event the logging out event
     */
    @SubscribeEvent
    static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientCauldronRecipes.set(List.of());
    }
}
