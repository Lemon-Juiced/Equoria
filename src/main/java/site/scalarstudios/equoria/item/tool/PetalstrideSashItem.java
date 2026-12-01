package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import site.scalarstudios.equoria.Equoria;

import java.util.function.Consumer;

/**
 * A sash that makes its wearer walk 30% faster and step up full blocks without jumping (except while sneaking), while
 * it's worn in a Curios belt slot (see CuriosCompat). It does nothing anywhere else.
 */
public class PetalstrideSashItem extends Item {
    public static final AttributeModifier SPEED = new AttributeModifier(
            Identifier.fromNamespaceAndPath(Equoria.MODID, "petalstride_sash_speed"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    // Players can already step up 0.6 blocks, so this brings it to just over a full block
    public static final AttributeModifier STEP = new AttributeModifier(
            Identifier.fromNamespaceAndPath(Equoria.MODID, "petalstride_sash_step"), 0.5, AttributeModifier.Operation.ADD_VALUE);

    public PetalstrideSashItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.equoria.petalstride_sash.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
