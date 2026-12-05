package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import site.scalarstudios.equoria.client.DisguiseClient;
import site.scalarstudios.equoria.disguise.Disguise;

import java.util.function.Consumer;

/**
 * The Mirrorbloom and the Whisperleaf. Right Click opens a box to type a name into: the Mirrorbloom takes on that
 * player's skin and the Whisperleaf shows that name above the holder's head (see Disguise). The item is used up, and the
 * disguise lasts until the holder dies.
 */
public class DisguiseItem extends Item {
    private final Disguise.Kind kind;

    public DisguiseItem(Item.Properties properties, Disguise.Kind kind) {
        super(properties);
        this.kind = kind;
    }

    /**
     * Gets which disguise this item gives
     *
     * @return the kind of disguise
     */
    public Disguise.Kind kind() {
        return kind;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // The name is typed on the client, which then tells the server (see DisguisePayload)
        if (level.isClientSide()) {
            DisguiseClient.openScreen(hand, kind);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable(getDescriptionId() + ".tooltip").withStyle(ChatFormatting.GRAY));
    }
}
