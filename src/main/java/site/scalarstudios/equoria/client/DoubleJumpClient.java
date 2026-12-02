package site.scalarstudios.equoria.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.compat.curios.CuriosCompat;
import site.scalarstudios.equoria.item.EquoriaItems;
import site.scalarstudios.equoria.network.DoubleJumpPayload;

/**
 * The Petalstep Anklets' midair move. The client moves its own player, so the move happens here: pressing jump again in
 * midair jumps once more (Petalstep Anklet) or dashes the way the player is moving (Greater Petalstep Anklet), then the
 * server is told so it can reset fall damage. Jump has to be let go of while in the air first, otherwise the press that
 * started the normal jump would set it off too (this runs after the player has already left the ground that tick). The
 * move comes back on landing, or on touching water or something climbable.
 */
@EventBusSubscriber(modid = Equoria.MODID, value = Dist.CLIENT)
public class DoubleJumpClient {
    // Starting speed of the dash. Air slows the player by about 9% a tick, so over the second or so the lift keeps them
    // up, this carries them about 10 blocks.
    private static final double DASH_SPEED = 1.0;
    // Upward push, a little more than a normal jump (0.42), so the dash has time to carry the player before they land
    private static final double DASH_LIFT = 0.5;

    // Whether jump has been let go of since leaving the ground
    private static boolean releasedInAir;
    private static boolean airMoveUsed;

    /**
     * Watches the jump key and jumps or dashes when it's pressed in midair
     *
     * @param event the client tick event
     */
    @SubscribeEvent
    static void onClientTick(ClientTickEvent.Post event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        boolean jumpDown = player.input.keyPresses.jump();
        if (player.onGround() || player.onClimbable() || player.isInWater() || player.isInLava()) {
            airMoveUsed = false;
            releasedInAir = false;
            return;
        }
        if (!jumpDown) {
            releasedInAir = true;
            return;
        }
        if (!releasedInAir || airMoveUsed || player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || player.isSpectator()) {
            return;
        }

        // The greater anklet wins if both are somehow worn
        boolean dash = CuriosCompat.isWearing(player, EquoriaItems.GREATER_PETALSTEP_ANKLET.get());
        if (!dash && !CuriosCompat.isWearing(player, EquoriaItems.PETALSTEP_ANKLET.get())) {
            return;
        }
        if (dash) {
            dash(player);
        } else {
            player.jumpFromGround();
        }
        player.resetFallDistance();
        airMoveUsed = true;
        ClientPacketDistributor.sendToServer(new DoubleJumpPayload(dash));
    }

    /**
     * Launches the player the way they're moving with the movement keys, or forward if they aren't pressing any
     *
     * @param player the local player
     */
    private static void dash(LocalPlayer player) {
        Vec2 input = player.input.getMoveVector();
        // x is strafing (left is positive) and z is forward, relative to where the player faces
        Vec3 local = input.equals(Vec2.ZERO) ? new Vec3(0.0, 0.0, 1.0) : new Vec3(input.x, 0.0, input.y).normalize();
        float sin = Mth.sin(player.getYRot() * Mth.DEG_TO_RAD);
        float cos = Mth.cos(player.getYRot() * Mth.DEG_TO_RAD);
        Vec3 direction = new Vec3(local.x * cos - local.z * sin, 0.0, local.z * cos + local.x * sin);
        player.setDeltaMovement(direction.x * DASH_SPEED, DASH_LIFT, direction.z * DASH_SPEED);
    }
}
