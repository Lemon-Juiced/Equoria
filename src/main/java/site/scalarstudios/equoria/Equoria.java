package site.scalarstudios.equoria;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.compat.curios.CuriosCompat;
import site.scalarstudios.equoria.disguise.Disguise;
import site.scalarstudios.equoria.effect.EntropicHazeEffect;
import site.scalarstudios.equoria.effect.EquoriaEffects;
import site.scalarstudios.equoria.entropy.EntropyMemory;
import site.scalarstudios.equoria.item.EquoriaCreativeTabs;
import site.scalarstudios.equoria.item.EquoriaItems;
import site.scalarstudios.equoria.item.component.EquoriaComponents;
import site.scalarstudios.equoria.network.DisguisePayload;
import site.scalarstudios.equoria.network.DoubleJumpPayload;
import site.scalarstudios.equoria.recipe.EquoriaRecipes;

@Mod(Equoria.MODID)
public class Equoria {
    public static final String MODID = "equoria";

    public Equoria(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(DoubleJumpPayload::register);
        modEventBus.addListener(DisguisePayload::register);

        // Register Config
        modContainer.registerConfig(ModConfig.Type.SYNCED, EquoriaConfig.SPEC);

        // Register Blocks, Block Entities, Items, Data Components, Recipes and Disguises
        EquoriaBlocks.register(modEventBus);
        EquoriaBlockEntities.register(modEventBus);
        EquoriaItems.register(modEventBus);
        EquoriaComponents.register(modEventBus);
        EquoriaRecipes.register(modEventBus);
        EntropyMemory.register(modEventBus);
        EquoriaEffects.register(modEventBus);
        Disguise.register(modEventBus);

        // Register Creative Tabs
        EquoriaCreativeTabs.register(modEventBus);
        modEventBus.addListener(EquoriaCreativeTabs::registerTabs);

        // Send cauldron recipes to players (for JEI), since recipes otherwise stay on the server
        NeoForge.EVENT_BUS.addListener((OnDatapackSyncEvent event) -> event.sendRecipes(EquoriaRecipes.CAULDRON_TYPE.get()));

        // Give the Entropic Haze to anything standing on or in Entropy
        NeoForge.EVENT_BUS.addListener((EntityTickEvent.Post event) -> {
            if (event.getEntity() instanceof LivingEntity living && !living.level().isClientSide()) {
                EntropicHazeEffect.exposeIfOnEntropy(living);
            }
        });

        // Forget what broken blocks were before Entropy corrupted them, so only blocks left in place cure back into it
        NeoForge.EVENT_BUS.addListener((BreakBlockEvent event) -> {
            if (!event.isCanceled() && event.getLevel() instanceof Level level && !level.isClientSide()) {
                EntropyMemory.forget(level, event.getPos());
            }
        });
        NeoForge.EVENT_BUS.addListener((ExplosionEvent.Detonate event) -> {
            if (!event.getLevel().isClientSide()) {
                EntropyMemory.forgetAll(event.getLevel(), event.getAffectedBlocks());
            }
        });
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Let the Duskpearl Charm be worn in a Curios charm slot
        event.enqueueWork(CuriosCompat::register);
    }
}
