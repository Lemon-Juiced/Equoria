package site.scalarstudios.equoria.disguise;

import com.mojang.serialization.Codec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.item.tool.DisguiseItem;

import java.util.regex.Pattern;

/**
 * The disguises a player can take on with a Mirrorbloom (another player's skin) or a Whisperleaf (a false name above
 * their head). Each is saved on the player and synced to every client that can see them, so everyone sees the
 * disguise. They only change how the player looks to others, nothing else (chat, the player list and commands still
 * use the real name), and they last until the player dies, since neither is copied to the respawned player.
 */
public class Disguise {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Equoria.MODID);

    // The longest name either disguise accepts, the same as a real player name
    public static final int MAX_LENGTH = 16;
    // What a Minecraft username can be made of, for the Mirrorbloom
    private static final Pattern USERNAME = Pattern.compile("[A-Za-z0-9_]{1,16}");

    /**
     * Which disguise an item gives
     */
    public enum Kind {
        // Looks like another player (Mirrorbloom)
        SKIN,
        // Goes by another name (Whisperleaf)
        NAME
    }

    // The username whose skin the player is wearing
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<String>> SKIN = ATTACHMENT_TYPES.register(
            "disguise_skin",
            () -> AttachmentType.builder(() -> "").serialize(Codec.STRING.fieldOf("username")).sync(ByteBufCodecs.STRING_UTF8).build()
    );

    // The name shown above the player's head
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<String>> NAME = ATTACHMENT_TYPES.register(
            "disguise_name",
            () -> AttachmentType.builder(() -> "").serialize(Codec.STRING.fieldOf("name")).sync(ByteBufCodecs.STRING_UTF8).build()
    );

    /**
     * Cleans up what the player typed into a disguise item, or returns null if it can't be used
     *
     * @param kind  which disguise it's for
     * @param input what the player typed
     * @return the name to use, or null if it isn't allowed
     */
    public static String clean(Kind kind, String input) {
        String text = StringUtil.filterText(input).trim();
        if (text.isEmpty() || text.length() > MAX_LENGTH) {
            return null;
        }
        if (kind == Kind.SKIN && !USERNAME.matcher(text).matches()) {
            return null;
        }
        return text;
    }

    /**
     * Puts a disguise on a player from the item in their hand, using the item up. Does nothing if they aren't holding
     * the right item anymore or the name isn't allowed.
     *
     * @param player the player
     * @param hand   the hand holding the disguise item
     * @param kind   which disguise the player chose
     * @param input  the name the player typed
     */
    public static void apply(ServerPlayer player, InteractionHand hand, Kind kind, String input) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(stack.getItem() instanceof DisguiseItem item) || item.kind() != kind) {
            return;
        }
        String text = clean(kind, input);
        if (text == null) {
            player.sendOverlayMessage(Component.translatable("disguise.equoria.invalid").withStyle(ChatFormatting.RED));
            return;
        }

        player.setData(kind == Kind.SKIN ? SKIN : NAME, text);
        stack.consume(1, player);
        SoundEvent sound = kind == Kind.SKIN ? SoundEvents.ILLUSIONER_MIRROR_MOVE : SoundEvents.ILLUSIONER_CAST_SPELL;
        ServerLevel level = player.level();
        level.playSound(null, player.getX(), player.getY(), player.getZ(), sound, SoundSource.PLAYERS, 1.0F, 1.0F);
        String message = kind == Kind.SKIN ? "disguise.equoria.skin" : "disguise.equoria.name";
        player.sendOverlayMessage(Component.translatable(message, text).withStyle(ChatFormatting.LIGHT_PURPLE));
    }

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
