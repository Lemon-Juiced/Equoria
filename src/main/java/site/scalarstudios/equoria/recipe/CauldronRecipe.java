package site.scalarstudios.equoria.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;

import java.util.List;

/**
 * A recipe crafted by putting items into a filled cauldron. The items can go in in any order, and the cauldron crafts
 * as soon as it holds exactly the recipe's ingredients. A recipe can need a higher tier cauldron, so later recipes
 * only work in the Purestone and Umbralstone Cauldrons.
 *
 * In JSON:
 * {"type": "equoria:cauldron", "tier": 2, "ingredients": ["equoria:umbral_petal", "#minecraft:small_flowers"], "result": {"id": "equoria:entropic_bloom"}}
 */
public class CauldronRecipe implements Recipe<CauldronInput> {
    // The most items a cauldron (and so a recipe) can hold
    public static final int MAX_INGREDIENTS = 16;
    public static final int MAX_TIER = 2;

    public static final MapCodec<CauldronRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.intRange(1, MAX_TIER).optionalFieldOf("tier", 1).forGetter(CauldronRecipe::tier),
            Ingredient.CODEC.listOf(1, MAX_INGREDIENTS).fieldOf("ingredients").forGetter(CauldronRecipe::ingredients),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(CauldronRecipe::result)
    ).apply(instance, CauldronRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CauldronRecipe> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, CauldronRecipe::tier,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), CauldronRecipe::ingredients,
            ItemStackTemplate.STREAM_CODEC, CauldronRecipe::result,
            CauldronRecipe::new
    );

    private final int tier;
    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;

    public CauldronRecipe(int tier, List<Ingredient> ingredients, ItemStackTemplate result) {
        this.tier = tier;
        this.ingredients = ingredients;
        this.result = result;
    }

    /**
     * The lowest cauldron tier that can craft this recipe
     *
     * @return the tier, 1 for copper and 2 for Purestone and Umbralstone
     */
    public int tier() {
        return tier;
    }

    /**
     * The items that have to be in the cauldron, in any order
     *
     * @return the ingredients
     */
    public List<Ingredient> ingredients() {
        return ingredients;
    }

    /**
     * What the recipe crafts
     *
     * @return the result
     */
    public ItemStackTemplate result() {
        return result;
    }

    @Override
    public boolean matches(CauldronInput input, Level level) {
        return input.tier() >= tier
                && input.size() == ingredients.size()
                && RecipeMatcher.findMatches(input.items(), ingredients) != null;
    }

    @Override
    public ItemStack assemble(CauldronInput input) {
        return result.create();
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public RecipeSerializer<CauldronRecipe> getSerializer() {
        return EquoriaRecipes.CAULDRON_SERIALIZER.get();
    }

    @Override
    public RecipeType<CauldronRecipe> getType() {
        return EquoriaRecipes.CAULDRON_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
