package site.scalarstudios.equoria.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.recipe.CauldronRecipe;

import java.util.List;

/**
 * The JEI page for cauldron recipes, drawn from textures/gui/jei_cauldron.png. The ingredients fill a grid of up to 4 by
 * 4 slots, and the arrow has a water bucket above it (the cauldron needs water) and the lowest tier cauldron that can
 * craft the recipe below it.
 */
public class CauldronCategory implements IRecipeCategory<CauldronRecipe> {
    public static final IRecipeType<CauldronRecipe> TYPE = IRecipeType.create(Identifier.fromNamespaceAndPath(Equoria.MODID, "cauldron"), CauldronRecipe.class);

    private static final Identifier JEI_TEXTURE = Identifier.fromNamespaceAndPath(Equoria.MODID, "textures/gui/jei_cauldron.png");
    private static final int WIDTH = 140;
    private static final int HEIGHT = 78;

    // Where things go on the page (item positions, the slot backgrounds sit one pixel up and left of them)
    private static final int GRID_X = 5;
    private static final int GRID_Y = 5;
    private static final int GRID_COLUMNS = 4;
    private static final int SLOT_SIZE = 18;
    private static final int OUTPUT_X = 115;
    private static final int OUTPUT_Y = 31;
    private static final int ICON_X = 85;
    private static final int WATER_Y = 12;
    private static final int CAULDRON_Y = 52;
    private static final int ICON_SIZE = 16;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable water;
    private final IDrawable copperCauldron;
    private final IDrawable purestoneCauldron;

    public CauldronCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(JEI_TEXTURE, 0, 0, WIDTH, HEIGHT);
        this.icon = guiHelper.createDrawableItemLike(EquoriaBlocks.COPPER_CAULDRON.get());
        this.water = guiHelper.createDrawableItemLike(Items.WATER_BUCKET);
        this.copperCauldron = guiHelper.createDrawableItemLike(EquoriaBlocks.COPPER_CAULDRON.get());
        this.purestoneCauldron = guiHelper.createDrawableItemLike(EquoriaBlocks.PURESTONE_CAULDRON.get());
    }

    @Override
    public IRecipeType<CauldronRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.equoria.cauldron");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CauldronRecipe recipe, IFocusGroup focuses) {
        List<Ingredient> ingredients = recipe.ingredients();
        for (int i = 0; i < ingredients.size(); i++) {
            int x = GRID_X + (i % GRID_COLUMNS) * SLOT_SIZE;
            int y = GRID_Y + (i / GRID_COLUMNS) * SLOT_SIZE;
            builder.addSlot(RecipeIngredientRole.INPUT, x, y).setStandardSlotBackground().add(ingredients.get(i));
        }
        builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y).add(recipe.result());
    }

    @Override
    public void draw(CauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor graphics, double mouseX, double mouseY) {
        this.background.draw(graphics);
        this.water.draw(graphics, ICON_X, WATER_Y);
        (recipe.tier() > 1 ? this.purestoneCauldron : this.copperCauldron).draw(graphics, ICON_X, CAULDRON_Y);
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, CauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (isOver(mouseX, mouseY, WATER_Y)) {
            tooltip.add(Component.translatable("jei.equoria.cauldron.water"));
        } else if (isOver(mouseX, mouseY, CAULDRON_Y)) {
            tooltip.add(Component.translatable(recipe.tier() > 1 ? "jei.equoria.cauldron.tier_2" : "jei.equoria.cauldron.tier_1"));
        }
    }

    /**
     * Checks whether the mouse is over one of the icons next to the arrow
     *
     * @param mouseX the mouse's x position on the page
     * @param mouseY the mouse's y position on the page
     * @param iconY  the icon's y position
     * @return true if the mouse is over the icon
     */
    private static boolean isOver(double mouseX, double mouseY, int iconY) {
        return mouseX >= ICON_X && mouseX < ICON_X + ICON_SIZE && mouseY >= iconY && mouseY < iconY + ICON_SIZE;
    }
}
