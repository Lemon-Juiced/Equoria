package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import site.scalarstudios.equoria.item.component.EquoriaComponents;
import java.util.Set;
import java.util.function.Consumer;

/**
 * The Wayroot, a root that remembers a place. Shift + Right Click binds it to where you're standing (including the
 * dimension), and Right Click pulls you back there from anywhere, even another dimension. Each Wayroot holds its own
 * location, and it needs COOLDOWN_TICKS to recover after each use.
 */
public class WayrootItem extends Item {
    // How long a Wayroot needs to recover after teleporting, in ticks (30 seconds)
    public static final int COOLDOWN_TICKS = 30 * 20;

    public WayrootItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown()) {
            bind(stack, level, player);
            return InteractionResult.SUCCESS;
        }

        GlobalPos location = stack.get(EquoriaComponents.WAYROOT_LOCATION.get());
        if (location == null) {
            if (!level.isClientSide()) {
                player.sendOverlayMessage(Component.translatable("item.equoria.wayroot.unbound").withStyle(ChatFormatting.GRAY));
            }
            return InteractionResult.FAIL;
        }
        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
            ServerLevel destination = serverLevel.getServer().getLevel(location.dimension());
            if (destination == null) {
                player.sendOverlayMessage(Component.translatable("item.equoria.wayroot.missing_dimension").withStyle(ChatFormatting.RED));
                return InteractionResult.FAIL;
            }
            teleport(serverPlayer, serverLevel, destination, location.pos());
            player.getCooldowns().addCooldown(stack, COOLDOWN_TICKS);
        }
        return InteractionResult.SUCCESS;
    }

    /**
     * Binds a Wayroot to the block the player is standing in
     *
     * @param stack  the Wayroot
     * @param level  the level the player is in
     * @param player the player binding it
     */
    private static void bind(ItemStack stack, Level level, Player player) {
        if (level.isClientSide()) {
            return;
        }
        BlockPos pos = player.blockPosition();
        stack.set(EquoriaComponents.WAYROOT_LOCATION.get(), GlobalPos.of(level.dimension(), pos));
        level.playSound(null, pos, SoundEvents.ROOTS_PLACE, SoundSource.PLAYERS, 1.0F, 0.8F);
        player.sendOverlayMessage(Component.translatable("item.equoria.wayroot.bound", pos.getX(), pos.getY(), pos.getZ()).withStyle(ChatFormatting.GREEN));
    }

    /**
     * Teleports a player to the center of a block, playing a sound where they left and where they arrive
     *
     * @param player      the player to teleport
     * @param origin      the level the player is leaving
     * @param destination the level the player is going to
     * @param pos         the block to teleport to
     */
    private static void teleport(ServerPlayer player, ServerLevel origin, ServerLevel destination, BlockPos pos) {
        origin.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
        player.teleportTo(destination, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, Set.of(), player.getYRot(), player.getXRot(), true);
        player.resetFallDistance();
        destination.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        GlobalPos location = stack.get(EquoriaComponents.WAYROOT_LOCATION.get());
        if (location == null) {
            builder.accept(Component.translatable("item.equoria.wayroot.tooltip.unbound").withStyle(ChatFormatting.GRAY));
        } else {
            BlockPos pos = location.pos();
            builder.accept(Component.translatable("item.equoria.wayroot.tooltip.location", pos.getX(), pos.getY(), pos.getZ()).withStyle(ChatFormatting.GREEN));
            builder.accept(Component.translatable("item.equoria.wayroot.tooltip.dimension", location.dimension().identifier().toString()).withStyle(ChatFormatting.DARK_GREEN));
            builder.accept(Component.translatable("item.equoria.wayroot.tooltip.use").withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return stack.has(EquoriaComponents.WAYROOT_LOCATION.get());
    }
}
