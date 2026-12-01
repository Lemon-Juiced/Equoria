package site.scalarstudios.equoria.item.component;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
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

    public static void register(IEventBus eventBus) {
        COMPONENTS.register(eventBus);
    }
}
