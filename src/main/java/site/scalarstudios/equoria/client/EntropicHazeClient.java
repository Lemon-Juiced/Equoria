package site.scalarstudios.equoria.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.effect.EquoriaEffects;

import java.util.List;

/**
 * What the Entropic Haze looks like to the player who has it: a purple and blue haze over the screen (a post effect in
 * assets/equoria/post_effect), thick fog in the same colors and a narrower field of view. It's meant to be harsh
 * without being disorienting, so nothing moves or wobbles.
 */
@EventBusSubscriber(modid = Equoria.MODID, value = Dist.CLIENT)
public class EntropicHazeClient {
    private static final Identifier HAZE_SHADER = Identifier.fromNamespaceAndPath(Equoria.MODID, "entropic_haze");
    private static final float FOV_SCALE = 0.8F;
    private static final float FOG_START = 2.0F;
    private static final float FOG_END = 28.0F;
    // Fog color, between Void Violet and Muted Amethyst
    private static final float FOG_RED = 0.20F;
    private static final float FOG_GREEN = 0.13F;
    private static final float FOG_BLUE = 0.30F;

    /**
     * Checks whether the local player has the haze
     *
     * @return true if they do
     */
    private static boolean hasHaze() {
        Player player = Minecraft.getInstance().player;
        return player != null && player.hasEffect(EquoriaEffects.ENTROPIC_HAZE);
    }

    /**
     * Narrows the field of view
     *
     * @param event the FOV event
     */
    @SubscribeEvent
    static void onComputeFov(ViewportEvent.ComputeFov event) {
        if (hasHaze()) {
            event.setFOV(event.getFOV() * FOV_SCALE);
        }
    }

    /**
     * Pulls the fog in close, unless it's already closer (like underwater)
     *
     * @param event the fog event
     */
    @SubscribeEvent
    static void onRenderFog(ViewportEvent.RenderFog event) {
        if (!hasHaze() || event.getType() == FogType.LAVA || event.getType() == FogType.POWDER_SNOW) {
            return;
        }
        event.setNearPlaneDistance(Math.min(event.getNearPlaneDistance(), FOG_START));
        event.setFarPlaneDistance(Math.min(event.getFarPlaneDistance(), FOG_END));
        event.getFogData().skyEnd = Math.min(event.getFogData().skyEnd, FOG_END);
        event.getFogData().cloudEnd = Math.min(event.getFogData().cloudEnd, FOG_END);
    }

    /**
     * Colors the fog
     *
     * @param event the fog color event
     */
    @SubscribeEvent
    static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        if (hasHaze()) {
            event.setRed(FOG_RED);
            event.setGreen(FOG_GREEN);
            event.setBlue(FOG_BLUE);
        }
    }

    /**
     * Keeps the haze shader in the player's active post effects while they have the effect, and out of it otherwise.
     * Re-checked every tick, since the game can replace the list.
     *
     * @param event the client tick event
     */
    @SubscribeEvent
    static void onClientTick(ClientTickEvent.Post event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        List<Identifier> postEffects = player.getActivePostEffects();
        boolean wanted = player.hasEffect(EquoriaEffects.ENTROPIC_HAZE);
        if (wanted && !postEffects.contains(HAZE_SHADER)) {
            postEffects.add(HAZE_SHADER);
        } else if (!wanted) {
            postEffects.remove(HAZE_SHADER);
        }
    }
}
