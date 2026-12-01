package site.scalarstudios.equoria.item.component;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import com.mojang.serialization.Codec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;

public class EquoriaComponents {
    public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Equoria.MODID);

    // The location (and dimension) a Wayroot is bound to, synced to clients for the tooltip and glint
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<GlobalPos>> WAYROOT_LOCATION = COMPONENTS.registerComponentType(
            "wayroot_location",
            builder -> builder.persistent(GlobalPos.CODEC).networkSynchronized(GlobalPos.STREAM_CODEC)
    );

    // Whether a Duskpearl Charm is turned on
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> CHARM_ACTIVE = COMPONENTS.registerComponentType(
            "charm_active",
            builder -> builder.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL)
    );

    public static void register(IEventBus eventBus) {
        COMPONENTS.register(eventBus);
    }
}
