package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import site.scalarstudios.equoria.item.component.EquoriaComponents;

import java.util.function.Consumer;

/**
 * A charm that pulls nearby items and experience to its holder while it's turned on and anywhere in their inventory.
 * Right Click turns it on or off. Items its holder just dropped aren't pulled back until they can be picked up.
 */
public class DuskpearlCharmItem extends Item {
    private static final double RANGE = 7.0;
    private static final double PULL_SPEED = 0.35;

    public DuskpearlCharmItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        boolean active = !isActive(stack);
        stack.set(EquoriaComponents.CHARM_ACTIVE.get(), active);
        if (!level.isClientSide()) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, active ? 1.4F : 0.7F);
            player.sendOverlayMessage(Component.translatable(active ? "item.equoria.duskpearl_charm.on" : "item.equoria.duskpearl_charm.off")
                    .withStyle(active ? ChatFormatting.LIGHT_PURPLE : ChatFormatting.GRAY));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (!isActive(stack) || !(owner instanceof Player player) || player.isSpectator()) {
            return;
        }
        Vec3 target = player.position().add(0.0, 0.75, 0.0);
        AABB area = player.getBoundingBox().inflate(RANGE);
        for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, area, item -> item.isAlive() && !item.hasPickUpDelay())) {
            pull(item, target);
        }
        for (ExperienceOrb orb : level.getEntitiesOfClass(ExperienceOrb.class, area, Entity::isAlive)) {
            pull(orb, target);
        }
    }

    /**
     * Moves an entity toward the charm's holder
     *
     * @param entity the item or experience orb
     * @param target where to pull it to
     */
    private static void pull(Entity entity, Vec3 target) {
        Vec3 toTarget = target.subtract(entity.position());
        if (toTarget.lengthSqr() > 0.25) {
            entity.setDeltaMovement(toTarget.normalize().scale(PULL_SPEED));
            entity.needsSync = true;
        }
    }

    /**
     * Checks whether a charm is turned on
     *
     * @param stack the charm
     * @return true if it's on
     */
    private static boolean isActive(ItemStack stack) {
        return stack.getOrDefault(EquoriaComponents.CHARM_ACTIVE.get(), false);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return isActive(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable(isActive(stack) ? "item.equoria.duskpearl_charm.tooltip.on" : "item.equoria.duskpearl_charm.tooltip.off")
                .withStyle(ChatFormatting.GRAY));
    }
}
