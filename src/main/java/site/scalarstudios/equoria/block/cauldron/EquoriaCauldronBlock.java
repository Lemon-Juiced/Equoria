package site.scalarstudios.equoria.block.cauldron;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A cauldron that crafts cauldron recipes. Fill it with a water bucket, then add items by right clicking with them or
 * dropping them in. As soon as its items match a recipe it crafts, using up the water. Right clicking with an empty hand
 * shows what's inside, and Shift + Right Click with an empty hand takes the most recently added kind of item back out.
 */
public class EquoriaCauldronBlock extends BaseEntityBlock {
    public static final BooleanProperty FILLED = BooleanProperty.create("filled");

    // The same shape as the vanilla cauldron: a hollow bowl on four legs
    private static final VoxelShape SHAPE_INSIDE = Block.column(12.0, 4.0, 16.0);
    private static final VoxelShape SHAPE = Shapes.join(
            Shapes.block(),
            Shapes.or(Block.column(16.0, 8.0, 0.0, 3.0), Block.column(8.0, 16.0, 0.0, 3.0), Block.column(12.0, 0.0, 3.0), SHAPE_INSIDE),
            BooleanOp.ONLY_FIRST
    );

    private final int tier;

    public EquoriaCauldronBlock(int tier, BlockBehaviour.Properties properties) {
        super(properties);
        this.tier = tier;
        this.registerDefaultState(this.stateDefinition.any().setValue(FILLED, false));
    }

    /**
     * The cauldron's tier, which decides which recipes it can craft
     *
     * @return 1 for copper, 2 for Purestone and Umbralstone
     */
    public int tier() {
        return tier;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CauldronBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        // An empty hand shows the contents or takes items out instead (see useWithoutItem)
        if (stack.isEmpty()) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        if (!(level.getBlockEntity(pos) instanceof CauldronBlockEntity cauldron)) {
            return InteractionResult.PASS;
        }
        boolean filled = state.getValue(FILLED);

        // Fill with water
        if (stack.is(Items.WATER_BUCKET) && !filled) {
            if (!level.isClientSide()) {
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Items.BUCKET)));
                level.setBlock(pos, state.setValue(FILLED, true), Block.UPDATE_ALL);
                level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            return InteractionResult.SUCCESS;
        }

        // Take the water back out, as long as nothing's in it
        if (stack.is(Items.BUCKET) && filled && cauldron.getContents().isEmpty()) {
            if (!level.isClientSide()) {
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Items.WATER_BUCKET)));
                level.setBlock(pos, state.setValue(FILLED, false), Block.UPDATE_ALL);
                level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            return InteractionResult.SUCCESS;
        }

        // Add one item
        if (filled) {
            if (!level.isClientSide()) {
                ItemStack added = player.hasInfiniteMaterials() ? stack.copy() : stack;
                if (!cauldron.addItem(added)) {
                    player.sendOverlayMessage(Component.translatable("block.equoria.cauldron.full").withStyle(ChatFormatting.GRAY));
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof CauldronBlockEntity cauldron)) {
            return InteractionResult.SUCCESS;
        }
        if (player.isShiftKeyDown()) {
            ItemStack removed = cauldron.removeLastStack();
            if (!removed.isEmpty()) {
                player.getInventory().placeItemBackInInventory(removed, Prediction.SERVER_ONLY);
            }
        } else {
            player.sendOverlayMessage(describe(state, cauldron.getContents()));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
        if (!level.isClientSide() && entity instanceof ItemEntity item && item.isAlive() && state.getValue(FILLED)
                && level.getBlockEntity(pos) instanceof CauldronBlockEntity cauldron) {
            cauldron.absorb(item);
        }
    }

    /**
     * Describes what's in a cauldron, e.g. "Holding: 4 Umbral Petal, 1 Duskpearl"
     *
     * @param state    the cauldron
     * @param contents the items in it
     * @return the description
     */
    private static Component describe(BlockState state, List<ItemStack> contents) {
        if (!state.getValue(FILLED)) {
            return Component.translatable("block.equoria.cauldron.empty").withStyle(ChatFormatting.GRAY);
        }
        if (contents.isEmpty()) {
            return Component.translatable("block.equoria.cauldron.water").withStyle(ChatFormatting.AQUA);
        }
        Map<String, Integer> counts = new LinkedHashMap<>();
        Map<String, Component> names = new LinkedHashMap<>();
        for (ItemStack stack : contents) {
            String key = stack.getItem().getDescriptionId();
            counts.merge(key, 1, Integer::sum);
            names.putIfAbsent(key, stack.getHoverName());
        }
        MutableComponent list = Component.empty();
        boolean first = true;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (!first) {
                list.append(", ");
            }
            list.append(entry.getValue() + " ").append(names.get(entry.getKey()));
            first = false;
        }
        return Component.translatable("block.equoria.cauldron.holding", list).withStyle(ChatFormatting.LIGHT_PURPLE);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getInteractionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return SHAPE_INSIDE;
    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType type) {
        return false;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FILLED);
    }
}
