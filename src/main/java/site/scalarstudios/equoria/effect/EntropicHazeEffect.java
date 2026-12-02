package site.scalarstudios.equoria.effect;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import site.scalarstudios.equoria.compat.curios.CuriosCompat;
import site.scalarstudios.equoria.entropy.EquoriaTags;

import java.util.List;

/**
 * The haze that hangs over Entropic land, given to anything standing on or in an Entropic block. It wears off a few
 * seconds after stepping off.
 * - Players see the world through a purple haze, with fog and a narrower view (client side, see EntropicHazeClient)
 * - Hostile mobs are strengthened: more damage, speed and health, and they slowly regenerate
 * - Every other mob is slowed down
 */
public class EntropicHazeEffect extends MobEffect {
    // How long the haze lasts after the last time it was refreshed
    private static final int DURATION = 60;
    // How often standing on Entropy is checked
    private static final int CHECK_INTERVAL = 10;
    // Hostile mobs heal 1 health this often
    private static final int REGEN_INTERVAL = 40;

    private final List<Buff> hostileBuffs;
    private final List<Buff> passiveBuffs;

    public EntropicHazeEffect(MobEffectCategory category, int color, Identifier id) {
        super(category, color);
        this.hostileBuffs = List.of(
                new Buff(Attributes.ATTACK_DAMAGE, new AttributeModifier(id.withSuffix("_strength"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)),
                new Buff(Attributes.MOVEMENT_SPEED, new AttributeModifier(id.withSuffix("_speed"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)),
                new Buff(Attributes.MAX_HEALTH, new AttributeModifier(id.withSuffix("_health"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)));
        this.passiveBuffs = List.of(
                new Buff(Attributes.MOVEMENT_SPEED, new AttributeModifier(id.withSuffix("_slowness"), -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)));
    }

    /**
     * Gives the haze to a mob or player standing on or in an Entropic block. Called every tick for every living
     * entity, but only checks every half second. Creative and spectator players, and anyone wearing a Veilpetal
     * Pendant, are left alone.
     *
     * @param entity the mob or player
     */
    public static void exposeIfOnEntropy(LivingEntity entity) {
        if (entity.tickCount % CHECK_INTERVAL != 0 || entity.isSpectator() || (entity instanceof Player player && player.isCreative())) {
            return;
        }
        boolean onEntropy = entity.getBlockStateOn().is(EquoriaTags.ENTROPIC) || entity.getInBlockState().is(EquoriaTags.ENTROPIC);
        if (onEntropy && !CuriosCompat.isHazeProof(entity)) {
            entity.addEffect(new MobEffectInstance(EquoriaEffects.ENTROPIC_HAZE, DURATION, 0, true, true, true));
        }
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity mob, int amplifier) {
        if (mob instanceof Player) {
            return true;
        }
        boolean hostile = mob instanceof Enemy;
        for (Buff buff : hostile ? hostileBuffs : passiveBuffs) {
            AttributeInstance attribute = mob.getAttribute(buff.attribute());
            if (attribute != null && !attribute.hasModifier(buff.modifier().id())) {
                attribute.addTransientModifier(buff.modifier());
            }
        }
        if (hostile && mob.tickCount % REGEN_INTERVAL == 0 && mob.getHealth() < mob.getMaxHealth()) {
            mob.heal(1.0F);
        }
        return true;
    }

    @Override
    public void removeAttributeModifiers(AttributeMap attributes) {
        super.removeAttributeModifiers(attributes);
        for (List<Buff> buffs : List.of(hostileBuffs, passiveBuffs)) {
            for (Buff buff : buffs) {
                AttributeInstance attribute = attributes.getInstance(buff.attribute());
                if (attribute != null) {
                    attribute.removeModifier(buff.modifier().id());
                }
            }
        }
    }

    /**
     * An attribute change the haze gives
     *
     * @param attribute the attribute
     * @param modifier  the change to it
     */
    private record Buff(Holder<Attribute> attribute, AttributeModifier modifier) {}
}
