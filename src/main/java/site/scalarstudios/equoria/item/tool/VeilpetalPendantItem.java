package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

/**
 * A pendant that keeps the Entropic Haze away from its wearer while it's worn in a Curios necklace slot (see
 * CuriosCompat). It does nothing anywhere else.
 */
public class VeilpetalPendantItem extends Item {
    public VeilpetalPendantItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.equoria.veilpetal_pendant.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
