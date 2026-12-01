package site.scalarstudios.equoria.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

import java.util.List;

/**
 * What's inside a cauldron when looking for a recipe: its items (one per stack) and the cauldron's tier
 *
 * @param items the items in the cauldron
 * @param tier  the cauldron's tier, 1 for copper and 2 for Purestone and Umbralstone
 */
public record CauldronInput(List<ItemStack> items, int tier) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return items.get(index);
    }

    @Override
    public int size() {
        return items.size();
    }
}
