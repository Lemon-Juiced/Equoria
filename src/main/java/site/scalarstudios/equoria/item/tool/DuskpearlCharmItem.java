package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

/**
 * A charm that pulls nearby items and experience to its wearer while it's worn in a Curios charm slot. It does
 * nothing anywhere else. Items its wearer just dropped aren't pulled back until they can be picked up.
 */
public class DuskpearlCharmItem extends Item {
    private static final double RANGE = 12.0;
    private static final double PULL_SPEED = 0.6;
    // Anything this close is handed straight to the wearer instead of waiting for it to drift into them
    private static final double REACH = 1.5;

    public DuskpearlCharmItem(Item.Properties properties) {
        super(properties);
    }

    /**
     * Pulls the items and experience around a player toward them
     *
     * @param level  the level
     * @param player the charm's wearer
     */
    public static void pullNearby(ServerLevel level, Player player) {
        if (player.isSpectator()) {
            return;
        }
        Vec3 target = player.position().add(0.0, player.getBbHeight() * 0.5, 0.0);
        AABB area = player.getBoundingBox().inflate(RANGE);
        for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, area, item -> item.isAlive() && !item.hasPickUpDelay())) {
            pull(item, player, target);
        }
        for (ExperienceOrb orb : level.getEntitiesOfClass(ExperienceOrb.class, area, Entity::isAlive)) {
            pull(orb, player, target);
        }
    }

    /**
     * Moves an entity toward the charm's wearer, or hands it over once it's close enough. Picking it up goes through
     * the usual pickup, so a full inventory still leaves items where they are.
     *
     * @param entity the item or experience orb
     * @param player the charm's wearer
     * @param target where to pull it to
     */
    private static void pull(Entity entity, Player player, Vec3 target) {
        Vec3 toTarget = target.subtract(entity.position());
        double distance = toTarget.length();
        if (distance <= REACH) {
            entity.playerTouch(player);
            if (entity.isAlive()) {
                // Not picked up (a full inventory), so stop it from piling up inside the player
                entity.setDeltaMovement(Vec3.ZERO);
                entity.needsSync = true;
            }
            return;
        }
        // Fast enough to cross the range in about a second, but never overshooting the player
        entity.setDeltaMovement(toTarget.scale(Math.min(PULL_SPEED, distance) / distance));
        entity.needsSync = true;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.equoria.duskpearl_charm.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
