package site.scalarstudios.equoria.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import site.scalarstudios.equoria.Equoria;

public class EquoriaEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, Equoria.MODID);

    // Given to anything standing on or in Entropic blocks
    public static final DeferredHolder<MobEffect, MobEffect> ENTROPIC_HAZE = MOB_EFFECTS.register("entropic_haze",
            id -> new EntropicHazeEffect(MobEffectCategory.HARMFUL, 0x552448, id));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
