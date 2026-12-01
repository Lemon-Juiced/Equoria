package site.scalarstudios.equoria.block.cauldron;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import site.scalarstudios.equoria.block.EquoriaBlockEntities;
import site.scalarstudios.equoria.recipe.CauldronInput;
import site.scalarstudios.equoria.recipe.CauldronRecipe;
import site.scalarstudios.equoria.recipe.EquoriaRecipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Holds the items put into a cauldron, one item per slot, and crafts a cauldron recipe as soon as they match one
 */
public class CauldronBlockEntity extends BlockEntity {
    private final NonNullList<ItemStack> items = NonNullList.withSize(CauldronRecipe.MAX_INGREDIENTS, ItemStack.EMPTY);

    public CauldronBlockEntity(BlockPos pos, BlockState state) {
        super(EquoriaBlockEntities.CAULDRON.get(), pos, state);
    }

    /**
     * Gets the items in the cauldron, in the order they were added
     *
     * @return the items, without empty slots
     */
    public List<ItemStack> getContents() {
        return items.stream().filter(stack -> !stack.isEmpty()).toList();
    }

    /**
     * Adds one item to the cauldron and crafts if the cauldron now matches a recipe. Items can only be added while the
     * cauldron holds water and has room.
     *
     * @param stack the stack to take one item from, which is shrunk by one if the item was added
     * @return true if the item was added
     */
    public boolean addItem(ItemStack stack) {
        if (stack.isEmpty() || !getBlockState().getValue(EquoriaCauldronBlock.FILLED)) {
            return false;
        }
        for (int slot = 0; slot < items.size(); slot++) {
            if (items.get(slot).isEmpty()) {
                items.set(slot, stack.split(1));
                contentsChanged();
                if (level != null) {
                    level.playSound(null, worldPosition, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 0.3F, 1.2F);
                }
                tryCraft();
                return true;
            }
        }
        return false;
    }

    /**
     * Takes the most recently added kind of item back out of the cauldron, all of it at once. For example, after adding
     * 4 Umbral Petals and then a Duskpearl, the first call takes out the Duskpearl and the second takes out all 4 petals.
     *
     * @return the items taken out, or an empty stack if the cauldron is empty
     */
    public ItemStack removeLastStack() {
        List<ItemStack> contents = getContents();
        if (contents.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack last = contents.getLast();
        ItemStack removed = last.copyWithCount(0);
        List<ItemStack> kept = new ArrayList<>();
        for (ItemStack stack : contents) {
            if (ItemStack.isSameItemSameComponents(stack, last)) {
                removed.grow(stack.getCount());
            } else {
                kept.add(stack);
            }
        }
        // Keep the remaining items in order with no gaps, so the last slot is always the most recent item
        items.clear();
        for (int slot = 0; slot < kept.size(); slot++) {
            items.set(slot, kept.get(slot));
        }
        contentsChanged();
        return removed;
    }

    /**
     * Pulls every item it can out of an item entity that fell into the cauldron, the way a hopper does
     *
     * @param entity the item entity
     */
    public void absorb(ItemEntity entity) {
        ItemStack stack = entity.getItem().copy();
        boolean changed = false;
        while (!stack.isEmpty() && addItem(stack)) {
            changed = true;
        }
        if (changed) {
            if (stack.isEmpty()) {
                entity.discard();
            } else {
                entity.setItem(stack);
            }
        }
    }

    /**
     * Crafts the recipe matching the cauldron's contents, if there is one. Crafting uses up the items and the water,
     * and the result pops out of the top of the cauldron.
     */
    private void tryCraft() {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        int tier = getBlockState().getBlock() instanceof EquoriaCauldronBlock cauldron ? cauldron.tier() : 1;
        CauldronInput input = new CauldronInput(getContents(), tier);
        Optional<RecipeHolder<CauldronRecipe>> recipe = serverLevel.recipeAccess().getRecipeFor(EquoriaRecipes.CAULDRON_TYPE.get(), input, serverLevel);
        if (recipe.isEmpty()) {
            return;
        }
        ItemStack result = recipe.get().value().assemble(input);
        items.clear();
        contentsChanged();
        serverLevel.setBlock(worldPosition, getBlockState().setValue(EquoriaCauldronBlock.FILLED, false), Block.UPDATE_ALL);

        ItemEntity output = new ItemEntity(serverLevel, worldPosition.getX() + 0.5, worldPosition.getY() + 1.0, worldPosition.getZ() + 0.5, result);
        output.setDeltaMovement(0.0, 0.25, 0.0);
        serverLevel.addFreshEntity(output);
        serverLevel.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0F, 1.0F);
        serverLevel.sendParticles(ParticleTypes.WITCH, worldPosition.getX() + 0.5, worldPosition.getY() + 0.9, worldPosition.getZ() + 0.5, 20, 0.25, 0.1, 0.25, 0.05);
    }

    /**
     * Saves the cauldron and sends its new contents to nearby players, so they can see what's inside
     */
    private void contentsChanged() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        items.clear();
        ContainerHelper.loadAllItems(input, items);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, items, true);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (level != null) {
            Containers.dropContents(level, pos, items);
        }
    }
}
