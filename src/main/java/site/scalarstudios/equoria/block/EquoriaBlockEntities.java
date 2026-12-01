package site.scalarstudios.equoria.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.cauldron.CauldronBlockEntity;

import java.util.Set;

public class EquoriaBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Equoria.MODID);

    // Cauldrons (the items put into them)
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CauldronBlockEntity>> CAULDRON = BLOCK_ENTITIES.register(
            "cauldron",
            () -> new BlockEntityType<>(CauldronBlockEntity::new, Set.of(
                    EquoriaBlocks.COPPER_CAULDRON.get(),
                    EquoriaBlocks.PURESTONE_CAULDRON.get(),
                    EquoriaBlocks.UMBRALSTONE_CAULDRON.get()
            ))
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
