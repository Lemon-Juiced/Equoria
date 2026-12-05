package site.scalarstudios.equoria.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.client.ClientCauldronRecipes;
import site.scalarstudios.equoria.item.EquoriaItems;

import java.util.Arrays;
import java.util.List;

/**
 * Equoria's JEI support: the cauldron recipe page, with the three cauldrons as crafting stations, and info pages for
 * the blocks made by converting a Block of Diamond or Gold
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

        // How the blocks made by converting a Block of Diamond or Gold are made
        registration.addItemStackInfo(stacks(EquoriaBlocks.RADIANT_GEM_BLOCK.asItem(), EquoriaBlocks.RADIANT_INGOT_BLOCK.asItem(),
                EquoriaItems.RADIANT_GEM.get(), EquoriaItems.RADIANT_INGOT.get()), Component.translatable("jei.equoria.info.radiant"));
        registration.addItemStackInfo(new ItemStack(EquoriaBlocks.SUNSPROUT.asItem()), Component.translatable("jei.equoria.info.sunsprout"));
        registration.addItemStackInfo(stacks(EquoriaBlocks.ENTROPIC_GEM_BLOCK.asItem(), EquoriaBlocks.ENTROPIC_INGOT_BLOCK.asItem(),
                EquoriaItems.ENTROPIC_GEM.get(), EquoriaItems.ENTROPIC_INGOT.get()), Component.translatable("jei.equoria.info.entropic"));
    }

    /**
     * Makes a stack of each item
     *
     * @param items the items
     * @return one stack of each
     */
    private static List<ItemStack> stacks(ItemLike... items) {
        return Arrays.stream(items).map(ItemStack::new).toList();
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(CauldronCategory.TYPE,
                EquoriaBlocks.COPPER_CAULDRON.get(), EquoriaBlocks.PURESTONE_CAULDRON.get(), EquoriaBlocks.UMBRALSTONE_CAULDRON.get());
    }
}
