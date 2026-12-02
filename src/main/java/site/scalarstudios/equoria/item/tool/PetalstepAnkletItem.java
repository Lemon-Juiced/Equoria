package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import site.scalarstudios.equoria.compat.curios.CuriosCompat;
import site.scalarstudios.equoria.item.EquoriaItems;

import java.util.function.Consumer;

/**
 * An anklet worn in a Curios feet slot that gives its wearer a second move in midair. The Petalstep Anklet jumps again,
 * and the Greater Petalstep Anklet dashes about 10 blocks the way the player is moving instead. It does nothing anywhere
 * else. The move itself happens on the client (see DoubleJumpClient), which then tells the server so it can reset fall
 * damage and show the burst of petals to everyone nearby.
 */
public class PetalstepAnkletItem extends Item {
    // Whether the midair move is a dash instead of a jump
    private final boolean dash;

    public PetalstepAnkletItem(Item.Properties properties, boolean dash) {
        super(properties);
        this.dash = dash;
    }

    /**
     * Finishes a midair jump or dash on the server: resets the player's fall distance and plays the move's sound and
     * petals
     *
     * @param player the player who jumped or dashed
     * @param dash   true for a dash, false for a jump
     */
    public static void onAirMove(Player player, boolean dash) {
        PetalstepAnkletItem anklet = dash ? EquoriaItems.GREATER_PETALSTEP_ANKLET.get() : EquoriaItems.PETALSTEP_ANKLET.get();
        if (!CuriosCompat.isWearing(player, anklet) || !(player.level() instanceof ServerLevel level)) {
            return;
        }
        player.resetFallDistance();
        double y = player.getY() + 0.5;
        if (dash) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BREEZE_WIND_CHARGE_BURST, SoundSource.PLAYERS, 0.5F, 1.6F);
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, player.getX(), y, player.getZ(), 20, 0.4, 0.3, 0.4, 0.0);
            level.sendParticles(ParticleTypes.GUST, player.getX(), y, player.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        } else {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BREEZE_JUMP, SoundSource.PLAYERS, 0.6F, 1.4F);
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, player.getX(), player.getY(), player.getZ(), 12, 0.3, 0.05, 0.3, 0.0);
            level.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 6, 0.2, 0.0, 0.2, 0.02);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable(dash ? "item.equoria.greater_petalstep_anklet.tooltip" : "item.equoria.petalstep_anklet.tooltip")
                .withStyle(ChatFormatting.GRAY));
    }
}
