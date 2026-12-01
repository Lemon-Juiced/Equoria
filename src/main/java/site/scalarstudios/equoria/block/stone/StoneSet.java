package site.scalarstudios.equoria.block.stone;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * A full set of stone blocks with every variant vanilla stone and stone bricks have, plus a wall for the stone itself.
 * Every block's name comes from the set's name, so a set named "purestone" registers "purestone", "purestone_stairs",
 * "smooth_purestone", "cracked_purestone_bricks" and so on.
 */
public class StoneSet {
    // Stone
    public final DeferredBlock<Block> stone;
    public final DeferredBlock<StairBlock> stairs;
    public final DeferredBlock<SlabBlock> slab;
    public final DeferredBlock<WallBlock> wall;
    public final DeferredBlock<ButtonBlock> button;
    public final DeferredBlock<PressurePlateBlock> pressurePlate;

    // Smooth Stone
    public final DeferredBlock<Block> smooth;
    public final DeferredBlock<SlabBlock> smoothSlab;

    // Stone Bricks
    public final DeferredBlock<Block> bricks;
    public final DeferredBlock<StairBlock> brickStairs;
    public final DeferredBlock<SlabBlock> brickSlab;
    public final DeferredBlock<WallBlock> brickWall;
    public final DeferredBlock<Block> crackedBricks;
    public final DeferredBlock<Block> chiseledBricks;

    /**
     * Registers every block in the set
     *
     * @param blocks the register to add the blocks to
     * @param name the name of the stone, which every block's name is built from
     * @param mapColor the color the blocks show on maps
     */
    public StoneSet(DeferredRegister.Blocks blocks, String name, MapColor mapColor) {
        stone = blocks.registerSimpleBlock(name, () -> properties(mapColor));
        stairs = blocks.registerBlock(name + "_stairs", properties -> new StairBlock(stone.get().defaultBlockState(), properties), () -> properties(mapColor));
        slab = blocks.registerBlock(name + "_slab", SlabBlock::new, () -> properties(mapColor).strength(2.0F, 6.0F));
        wall = blocks.registerBlock(name + "_wall", WallBlock::new, () -> properties(mapColor).forceSolidOn());
        button = blocks.registerBlock(
                name + "_button",
                properties -> new ButtonBlock(BlockSetType.STONE, 20, properties),
                () -> BlockBehaviour.Properties.of()
                        .noCollision()
                        .strength(0.5F)
                        .pushReaction(PushReaction.POPPED)
        );
        pressurePlate = blocks.registerBlock(
                name + "_pressure_plate",
                properties -> new PressurePlateBlock(BlockSetType.STONE, properties),
                () -> BlockBehaviour.Properties.of()
                        .mapColor(mapColor)
                        .forceSolidOn()
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .noCollision()
                        .strength(0.5F)
                        .pushReaction(PushReaction.POPPED)
        );

        smooth = blocks.registerSimpleBlock("smooth_" + name, () -> properties(mapColor).strength(2.0F, 6.0F));
        smoothSlab = blocks.registerBlock("smooth_" + name + "_slab", SlabBlock::new, () -> properties(mapColor).strength(2.0F, 6.0F));

        bricks = blocks.registerSimpleBlock(name + "_bricks", () -> properties(mapColor));
        brickStairs = blocks.registerBlock(name + "_brick_stairs", properties -> new StairBlock(bricks.get().defaultBlockState(), properties), () -> properties(mapColor));
        brickSlab = blocks.registerBlock(name + "_brick_slab", SlabBlock::new, () -> properties(mapColor));
        brickWall = blocks.registerBlock(name + "_brick_wall", WallBlock::new, () -> properties(mapColor).forceSolidOn());
        crackedBricks = blocks.registerSimpleBlock("cracked_" + name + "_bricks", () -> properties(mapColor));
        chiseledBricks = blocks.registerSimpleBlock("chiseled_" + name + "_bricks", () -> properties(mapColor));
    }

    /**
     * Every block in the set, in the order they appear in the creative tab
     *
     * @return the blocks
     */
    public List<DeferredBlock<? extends Block>> all() {
        return List.of(stone, stairs, slab, wall, button, pressurePlate, smooth, smoothSlab, bricks, brickStairs, brickSlab, brickWall, crackedBricks, chiseledBricks);
    }

    /**
     * Block properties for the stone blocks, matching vanilla stone
     *
     * @param mapColor the color the block shows on maps
     * @return the properties
     */
    private static BlockBehaviour.Properties properties(MapColor mapColor) {
        return BlockBehaviour.Properties.of()
                .mapColor(mapColor)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F);
    }
}
