package site.scalarstudios.equoria.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.client.ClientCauldronRecipes;

/**
 * Equoria's JEI support: the cauldron recipe page, with the three cauldrons as crafting stations
 */
@JeiPlugin
public class EquoriaJeiPlugin implements IModPlugin {
    private static final Identifier UID = Identifier.fromNamespaceAndPath(Equoria.MODID, "jei_plugin");

    @Override
    public Identifier getPluginUid() {
        return UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new CauldronCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(CauldronCategory.TYPE, ClientCauldronRecipes.get().stream().map(RecipeHolder::value).toList());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(CauldronCategory.TYPE,
                EquoriaBlocks.COPPER_CAULDRON.get(), EquoriaBlocks.PURESTONE_CAULDRON.get(), EquoriaBlocks.UMBRALSTONE_CAULDRON.get());
    }
}
