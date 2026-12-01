package site.scalarstudios.equoria.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;
import site.scalarstudios.equoria.block.cauldron.CauldronBlockEntity;
import site.scalarstudios.equoria.block.flower.MendbloomBlockEntity;
import site.scalarstudios.equoria.block.flower.WardbloomBlockEntity;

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

    // Wardbloom (marks its chunk as warded) and Mendbloom (cures its chunk)
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WardbloomBlockEntity>> WARDBLOOM = BLOCK_ENTITIES.register(
            "wardbloom",
            () -> new BlockEntityType<>(WardbloomBlockEntity::new, Set.of(EquoriaBlocks.WARDBLOOM.get()))
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MendbloomBlockEntity>> MENDBLOOM = BLOCK_ENTITIES.register(
            "mendbloom",
            () -> new BlockEntityType<>(MendbloomBlockEntity::new, Set.of(EquoriaBlocks.MENDBLOOM.get()))
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
