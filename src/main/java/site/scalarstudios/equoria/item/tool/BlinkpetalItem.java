package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * A petal that blinks its holder toward where they're looking, up to 8 blocks for the Blinkpetal and 16 for the
 * Greater Blinkpetal. It stops short of walls and backs up
 * until there's room to stand, so the player never ends up inside a block.
 */
public class BlinkpetalItem extends Item {
    private static final int COOLDOWN_TICKS = 60;
    // How far back to step each time the landing spot is blocked
    private static final double STEP_BACK = 0.25;

    // How far it can blink, in blocks
    private final double range;

    public BlinkpetalItem(Item.Properties properties, double range) {
        super(properties);
        this.range = range;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }
        Vec3 start = player.position();
        Vec3 destination = findDestination(serverLevel, player);
        if (destination == null) {
            return InteractionResult.FAIL;
        }

        effects(serverLevel, start);
        player.teleportTo(destination.x, destination.y, destination.z);
        player.resetFallDistance();
        effects(serverLevel, destination);
        player.getCooldowns().addCooldown(player.getItemInHand(hand), COOLDOWN_TICKS);
        return InteractionResult.SUCCESS;
    }

    /**
     * Finds where to blink to: as far toward where the player is looking as it can go, up to its range, where the
     * player fits
     *
     * @param level  the level
     * @param player the player
     * @return where the player's feet should go, or null if there's nowhere to go
     */
    private Vec3 findDestination(ServerLevel level, Player player) {
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        BlockHitResult hit = level.clip(new ClipContext(eye, eye.add(look.scale(range)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        double distance = hit.getType() == HitResult.Type.MISS ? range : hit.getLocation().distanceTo(eye) - 0.5;
        Vec3 feetOffset = player.position().subtract(eye);

        for (; distance > 1.0; distance -= STEP_BACK) {
            Vec3 feet = eye.add(look.scale(distance)).add(feetOffset);
            if (level.noCollision(player, player.getBoundingBox().move(feet.subtract(player.position())))) {
                return feet;
            }
        }
        return null;
    }

    /**
     * Plays the blink's sound and particles at a spot
     *
     * @param level the level
     * @param pos   the spot
     */
    private static void effects(ServerLevel level, Vec3 pos) {
        level.playSound(null, pos.x, pos.y, pos.z, SoundEvents.PLAYER_TELEPORT, SoundSource.PLAYERS, 0.8F, 1.4F);
        level.sendParticles(ParticleTypes.REVERSE_PORTAL, pos.x, pos.y + 1.0, pos.z, 24, 0.3, 0.6, 0.3, 0.05);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.equoria.blinkpetal.tooltip", (int) range).withStyle(ChatFormatting.GRAY));
    }
}
