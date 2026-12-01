package site.scalarstudios.equoria.client;

import net.minecraft.world.item.crafting.RecipeHolder;
import site.scalarstudios.equoria.recipe.CauldronRecipe;

import java.util.List;

/**
 * The cauldron recipes the server sent to this client, kept for JEI. Since 1.21.2 recipes stay on the server unless a
 * mod asks for them to be sent, so Equoria sends its cauldron recipes when players join and when datapacks reload.
 */
public class ClientCauldronRecipes {
    private static List<RecipeHolder<CauldronRecipe>> recipes = List.of();

    /**
     * Gets the cauldron recipes the server sent
     *
     * @return the recipes, or an empty list when not connected to a server
     */
    public static List<RecipeHolder<CauldronRecipe>> get() {
        return recipes;
    }

    /**
     * Replaces the stored cauldron recipes
     *
     * @param received the recipes the server sent
     */
    public static void set(List<RecipeHolder<CauldronRecipe>> received) {
        recipes = List.copyOf(received);
    }
}
