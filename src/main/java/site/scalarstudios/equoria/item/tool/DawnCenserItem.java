package site.scalarstudios.equoria.item.tool;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import site.scalarstudios.equoria.entropy.EquoriaTags;

import java.util.function.Consumer;

/**
 * A censer that works like a watering can: while Right Click is held, plants within 2 blocks of the block it's pointed
 * at grow much faster. That's anything that grows over time (crops, saplings, sugar cane, cactus, cocoa, vines and so
 * on), but not grass, moss or nylium, which would only spread, or anything Entropic. It doesn't use anything up.
 */
public class DawnCenserItem extends Item {
    private static final int RADIUS = 2;
    // Each plant in range gets a growth tick with a 1 in this chance every tick, about 2 a second instead of the usual
    // one every minute or so
    private static final int GROWTH_CHANCE = 10;
    private static final int USE_DURATION = 72000;

    public DawnCenserItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return USE_DURATION;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.NONE;
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int ticksRemaining) {
        if (!(level instanceof ServerLevel serverLevel) || !(user instanceof Player player)) {
            return;
        }
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        BlockPos center = hit.getBlockPos();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-RADIUS, -1, -RADIUS), center.offset(RADIUS, 1, RADIUS))) {
            BlockState state = serverLevel.getBlockState(pos);
            if (canGrow(state) && serverLevel.getRandom().nextInt(GROWTH_CHANCE) == 0) {
                state.randomTick(serverLevel, pos.immutable(), serverLevel.getRandom());
            }
        }

        // Drifting incense over the area, and a soft chime now and then
        int elapsed = USE_DURATION - ticksRemaining;
        if (elapsed % 4 == 0) {
            serverLevel.sendParticles(ParticleTypes.WHITE_SMOKE, center.getX() + 0.5, center.getY() + 1.2, center.getZ() + 0.5,
                    3, RADIUS * 0.5, 0.2, RADIUS * 0.5, 0.01);
            serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, center.getX() + 0.5, center.getY() + 1.0, center.getZ() + 0.5,
                    1, RADIUS * 0.5, 0.3, RADIUS * 0.5, 0.0);
        }
        if (elapsed % 30 == 0) {
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.6F, 1.5F);
        }
    }

    /**
     * Checks whether the censer can make a block grow
     *
     * @param state the block
     * @return true if it's a plant that grows over time, and isn't grass, moss, nylium or Entropic
     */
    private static boolean canGrow(BlockState state) {
        if (!state.isRandomlyTicking() || state.is(EquoriaTags.ENTROPIC)) {
            return false;
        }
        Block block = state.getBlock();
        // Grass, moss and nylium spread onto their neighbors instead of growing
        if (block instanceof BonemealableBlock plant) {
            return plant.getType() == BonemealableBlock.Type.GROWER;
        }
        // Plants that grow on their own but can't be bone mealed
        return block instanceof VegetationBlock || block instanceof SugarCaneBlock || block instanceof CactusBlock
                || block instanceof ChorusFlowerBlock || block instanceof VineBlock;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("item.equoria.dawn_censer.tooltip").withStyle(ChatFormatting.GRAY));
    }
}
