package site.scalarstudios.equoria.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.gui.GuiLayer;
import site.scalarstudios.equoria.block.cauldron.CauldronBlockEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows the items inside a cauldron in a row under the crosshair while the player looks at it, with matching items
 * grouped together and counted
 */
public class CauldronContentsOverlay implements GuiLayer {
    private static final int SLOT_SIZE = 18;
    private static final int OFFSET_BELOW_CROSSHAIR = 12;

    @Override
    public void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || !(minecraft.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        if (!(minecraft.level.getBlockEntity(hit.getBlockPos()) instanceof CauldronBlockEntity cauldron)) {
            return;
        }
        List<ItemStack> grouped = group(cauldron.getContents());
        if (grouped.isEmpty()) {
            return;
        }

        int x = graphics.guiWidth() / 2 - grouped.size() * SLOT_SIZE / 2;
        int y = graphics.guiHeight() / 2 + OFFSET_BELOW_CROSSHAIR;
        for (ItemStack stack : grouped) {
            graphics.item(stack, x + 1, y + 1);
            graphics.itemDecorations(minecraft.font, stack, x + 1, y + 1);
            x += SLOT_SIZE;
        }
    }

    /**
     * Groups matching items into single stacks, keeping the order they were first added in
     *
     * @param contents the cauldron's items, one per stack
     * @return the grouped stacks, with counts
     */
    private static List<ItemStack> group(List<ItemStack> contents) {
        List<ItemStack> grouped = new ArrayList<>();
        for (ItemStack stack : contents) {
            ItemStack match = grouped.stream().filter(other -> ItemStack.isSameItemSameComponents(other, stack)).findFirst().orElse(null);
            if (match != null) {
                match.grow(stack.getCount());
            } else {
                grouped.add(stack.copy());
            }
        }
        return grouped;
    }
}
