package site.scalarstudios.equoria.compat.curios;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import site.scalarstudios.equoria.effect.EquoriaEffects;
import site.scalarstudios.equoria.item.EquoriaItems;
import site.scalarstudios.equoria.item.tool.DuskpearlCharmItem;
import site.scalarstudios.equoria.item.tool.PetalstrideSashItem;
import top.theillusivec4.curios.api.CurioAttributeModifiers;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * Curios support, keeping the Curios API calls in one place.
 */
public final class CuriosCompat {
    private CuriosCompat() {}

    /**
     * Checks whether a mob or player is wearing a Veilpetal Pendant
     *
     * @param entity the mob or player
     * @return true if the Entropic Haze can't reach them
     */
    public static boolean isHazeProof(LivingEntity entity) {
        return isWearing(entity, EquoriaItems.VEILPETAL_PENDANT.get());
    }

    /**
     * Checks whether a mob or player has an item in one of their curio slots
     *
     * @param entity the mob or player
     * @param item   the curio
     * @return true if they're wearing it
     */
    public static boolean isWearing(LivingEntity entity, Item item) {
        return CuriosApi.getCuriosInventory(entity).map(curios -> curios.isEquipped(item)).orElse(false);
    }

    /**
     * Lets the Duskpearl Charm be worn in a charm slot, where it pulls items in, the Petalstride Sash in a belt slot,
     * where it makes its wearer faster and lets them step up full blocks when they aren't sneaking, and the Veilpetal
     * Pendant in a necklace slot, where it keeps the Entropic Haze away
     */
    public static void register() {
        CuriosApi.registerCurio(EquoriaItems.DUSKPEARL_CHARM.get(), new ICurioItem() {
            @Override
            public void curioTick(SlotContext slotContext, ItemStack stack) {
                if (slotContext.entity() instanceof Player player && player.level() instanceof ServerLevel level) {
                    DuskpearlCharmItem.pullNearby(level, player);
                }
            }
        });

        // The haze is never given to the wearer (see isHazeProof), and any they already had clears as soon as they put it on
        CuriosApi.registerCurio(EquoriaItems.VEILPETAL_PENDANT.get(), new ICurioItem() {
            @Override
            public void curioTick(SlotContext slotContext, ItemStack stack) {
                if (!slotContext.entity().level().isClientSide()) {
                    slotContext.entity().removeEffect(EquoriaEffects.ENTROPIC_HAZE);
                }
            }
        });

        CuriosApi.registerCurio(EquoriaItems.PETALSTRIDE_SASH.get(), new ICurioItem() {
            @Override
            public CurioAttributeModifiers getDefaultCurioAttributeModifiers(ItemStack stack) {
                return CurioAttributeModifiers.builder()
                        .addModifier(Attributes.MOVEMENT_SPEED, PetalstrideSashItem.SPEED, "belt")
                        .build();
            }

            // The step height is added and removed by hand (on both sides, since the client moves the player) so it
            // can turn off while sneaking, letting the wearer stop at edges without stepping up onto blocks
            @Override
            public void curioTick(SlotContext slotContext, ItemStack stack) {
                AttributeInstance stepHeight = slotContext.entity().getAttribute(Attributes.STEP_HEIGHT);
                if (stepHeight == null) {
                    return;
                }
                boolean stepping = !slotContext.entity().isShiftKeyDown();
                if (stepping && !stepHeight.hasModifier(PetalstrideSashItem.STEP.id())) {
                    stepHeight.addTransientModifier(PetalstrideSashItem.STEP);
                } else if (!stepping) {
                    stepHeight.removeModifier(PetalstrideSashItem.STEP.id());
                }
            }

            @Override
            public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
                AttributeInstance stepHeight = slotContext.entity().getAttribute(Attributes.STEP_HEIGHT);
                if (stepHeight != null) {
                    stepHeight.removeModifier(PetalstrideSashItem.STEP.id());
                }
            }
        });
    }
}
