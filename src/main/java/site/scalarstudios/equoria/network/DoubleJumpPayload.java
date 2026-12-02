package site.scalarstudios.equoria.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.item.tool.PetalstepAnkletItem;

/**
 * Sent when the player jumps or dashes in midair with a Petalstep Anklet, so the server can reset their fall damage and
 * show the move
 *
 * @param dash true for the Greater Petalstep Anklet's dash, false for a jump
 */
public record DoubleJumpPayload(boolean dash) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<DoubleJumpPayload> TYPE = new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(Equoria.MODID, "double_jump"));
    public static final StreamCodec<ByteBuf, DoubleJumpPayload> STREAM_CODEC = ByteBufCodecs.BOOL.map(DoubleJumpPayload::new, DoubleJumpPayload::dash);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private static void handle(DoubleJumpPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> PetalstepAnkletItem.onAirMove(context.player(), payload.dash()));
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, STREAM_CODEC, DoubleJumpPayload::handle);
    }
}
