package site.scalarstudios.equoria.compat.curios;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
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
     * Lets the Duskpearl Charm be worn in a charm slot, where it pulls items in, and the Petalstride Sash in a belt
     * slot, where it makes its wearer faster and lets them step up full blocks when they aren't sneaking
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
