package site.scalarstudios.equoria.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.neoforged.neoforge.network.codec.NeoForgeStreamCodecs;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.disguise.Disguise;

/**
 * Sent when the player confirms the name they typed into a Mirrorbloom or Whisperleaf, so the server can put the
 * disguise on them
 *
 * @param hand the hand holding the item
 * @param kind which disguise it's for
 * @param text the name the player typed
 */
public record DisguisePayload(InteractionHand hand, Disguise.Kind kind, String text) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<DisguisePayload> TYPE = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(Equoria.MODID, "disguise"));
    public static final StreamCodec<FriendlyByteBuf, DisguisePayload> STREAM_CODEC = StreamCodec.composite(
            InteractionHand.STREAM_CODEC, DisguisePayload::hand,
            NeoForgeStreamCodecs.enumCodec(Disguise.Kind.class), DisguisePayload::kind,
            ByteBufCodecs.stringUtf8(Disguise.MAX_LENGTH), DisguisePayload::text,
            DisguisePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private static void handle(DisguisePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Disguise.apply(player, payload.hand(), payload.kind(), payload.text());
            }
        });
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, STREAM_CODEC, DisguisePayload::handle);
    }
}
