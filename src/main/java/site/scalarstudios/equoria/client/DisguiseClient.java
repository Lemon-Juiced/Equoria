package site.scalarstudios.equoria.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ResolvableProfile;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.disguise.Disguise;

/**
 * Shows disguises (see Disguise): players wearing a Mirrorbloom disguise are drawn with the copied player's skin, and
 * players wearing a Whisperleaf disguise have the false name above their head. Only how they're drawn changes.
 */
@EventBusSubscriber(modid = Equoria.MODID, value = Dist.CLIENT)
public class DisguiseClient {
    /**
     * Opens the box to type a disguise name into, called by DisguiseItem on the client
     *
     * @param hand the hand holding the item
     * @param kind which disguise it's for
     */
    public static void openScreen(InteractionHand hand, Disguise.Kind kind) {
        Minecraft.getInstance().gui.setScreen(new DisguiseScreen(hand, kind));
    }

    /**
     * Swaps a disguised player's skin for the one they copied, once it has loaded (until then they keep their own)
     *
     * @param event the event to register render state modifiers with
     */
    @SubscribeEvent
    static void registerRenderStateModifiers(RegisterRenderStateModifiersEvent event) {
        event.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
            @Override
            public <T extends Avatar & ClientAvatarEntity> void accept(T avatar, AvatarRenderState state) {
                String username = avatar.getExistingDataOrNull(Disguise.SKIN);
                if (username == null || username.isEmpty()) {
                    return;
                }
                PlayerSkinRenderCache cache = Minecraft.getInstance().playerSkinRenderCache();
                ResolvableProfile profile = ResolvableProfile.createUnresolved(username);
                if (cache.lookup(profile).isDone()) {
                    state.skin = cache.getOrDefault(profile).playerSkin();
                }
            }
        });
    }

    /**
     * Shows a disguised player's false name above their head, keeping the style (like a team color) of the real one
     *
     * @param event the event deciding the name tag
     */
    @SubscribeEvent
    static void onNameTag(RenderNameTagEvent.CanRender event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }
        String name = player.getExistingDataOrNull(Disguise.NAME);
        if (name != null && !name.isEmpty()) {
            Component original = event.getOriginalContent();
            event.setContent(original == null ? Component.literal(name) : Component.literal(name).withStyle(original.getStyle()));
        }
    }
}
