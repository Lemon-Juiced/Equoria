package site.scalarstudios.equoria.block.entropic;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import site.scalarstudios.equoria.block.EquoriaBlocks;
import site.scalarstudios.equoria.entropy.Entropy;
import site.scalarstudios.equoria.entropy.EquoriaTags;

import java.util.ArrayList;
import java.util.List;

/**
 * Entropic Tendrils, how Entropy reaches over water and blocks it can't corrupt. Tendrils grow along the faces of
 * blocks like glow lichen. Each new tendril is one step further from where Entropy could last corrupt something, and
 * after MAX_REACH steps the tendrils are too weak to grow any further. When a tendril reaches a block Entropy can
 * corrupt, it corrupts it and normal spreading takes over from there.
 */
public class EntropicTendrilsBlock extends MultifaceBlock {
    // How many blocks tendrils can reach over things Entropy can't corrupt
    public static final int MAX_REACH = 8;
    // How many steps this tendril is from where it started (1 is next to Entropy, MAX_REACH is as far as it goes)
    public static final IntegerProperty REACH = IntegerProperty.create("reach", 1, MAX_REACH);

    public EntropicTendrilsBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(REACH, 1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(REACH);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!Entropy.shouldSpread(random)) {
            return;
        }
        BlockPos target = pos.offset(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
        if (target.equals(pos) || !level.isLoaded(target)) {
            return;
        }
        if (!Entropy.tryCorrupt(level, target) && state.getValue(REACH) < MAX_REACH) {
            grow(level, target, state.getValue(REACH) + 1, random);
        }
    }

    /**
     * Grows a tendril at a position, on a random face it can attach to that isn't already Entropic. The position must
     * be air, a water source or an existing tendril (which gains a face and keeps the shorter reach).
     *
     * @param level  the level
     * @param pos    the position to grow at
     * @param reach  how many steps the new tendril is from where it started
     * @param random the random source
     * @return true if a tendril grew
     */
    public static boolean grow(ServerLevel level, BlockPos pos, int reach, RandomSource random) {
        if (Entropy.isWarded(level, pos)) {
            return false;
        }
        EntropicTendrilsBlock tendrils = EquoriaBlocks.ENTROPIC_TENDRILS.get();
        BlockState existing = level.getBlockState(pos);
        boolean isTendril = existing.is(tendrils);
        boolean isWaterSource = existing.is(Blocks.WATER) && existing.getFluidState().isSource();
        if (!isTendril && !isWaterSource && !existing.isAir()) {
            return false;
        }

        List<Direction> faces = new ArrayList<>();
        for (Direction direction : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(direction));
            if (!neighbor.is(EquoriaTags.ENTROPIC) && tendrils.isValidStateForPlacement(level, existing, pos, direction)) {
                faces.add(direction);
            }
        }
        if (faces.isEmpty()) {
            return false;
        }

        BlockState grown = tendrils.getStateForPlacement(existing, level, pos, faces.get(random.nextInt(faces.size())));
        if (grown == null) {
            return false;
        }
        int newReach = isTendril ? Math.min(existing.getValue(REACH), reach) : reach;
        level.setBlock(pos, grown.setValue(REACH, newReach), Block.UPDATE_ALL);
        return true;
    }
}
