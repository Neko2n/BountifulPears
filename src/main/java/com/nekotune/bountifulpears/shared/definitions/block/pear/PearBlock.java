package com.nekotune.bountifulpears.shared.definitions.block.pear;

import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;

import net.hecco.bountifulfares.definition.block.custom.FruitBlock;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PearBlock extends FruitBlock {
    private static final Map<Direction, VoxelShape[]> SHAPES;
    private static final VoxelShape DEFAULT_SHAPE;

    public PearBlock(Supplier<Item> fruitItem, boolean alwaysEat, Properties settings) {
        super(fruitItem, alwaysEat, settings);
    }

    @Override
    protected Map<Direction, VoxelShape[]> getVoxelMap() {
        return SHAPES;
    }

    @Override
    protected VoxelShape defaultShape() {
        return DEFAULT_SHAPE;
    }

    static {
        final var northShapes = new VoxelShape[] { (VoxelShape) Stream.of(
                Block.box((double) 8.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F, (double) 16.0F),
                Block.box((double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F),
                Block.box((double) 4.0F, (double) 16.0F, (double) 8.0F, (double) 12.0F, (double) 20.0F, (double) 12.0F),
                Block.box((double) 8.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F, (double) 8.0F))
                .reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                Shapes.join(
                        Block.box((double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F,
                                (double) 16.0F),
                        Block.box((double) 4.0F, (double) 16.0F, (double) 8.0F, (double) 12.0F, (double) 20.0F,
                                (double) 12.0F),
                        BooleanOp.OR),
                Shapes.join(
                        Block.box((double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 8.0F, (double) 16.0F,
                                (double) 16.0F),
                        Block.box((double) 4.0F, (double) 16.0F, (double) 8.0F, (double) 8.0F, (double) 20.0F,
                                (double) 12.0F),
                        BooleanOp.OR) };
        final var eastShapes = new VoxelShape[] { (VoxelShape) Stream.of(
                Block.box((double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F, (double) 16.0F),
                Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 8.0F),
                Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 8.0F, (double) 20.0F, (double) 12.0F),
                Block.box((double) 8.0F, (double) 16.0F, (double) 8.0F, (double) 12.0F, (double) 20.0F, (double) 12.0F))
                .reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                Shapes.join(
                        Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F,
                                (double) 16.0F),
                        Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 8.0F, (double) 20.0F,
                                (double) 12.0F),
                        BooleanOp.OR),
                Shapes.join(
                        Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F,
                                (double) 8.0F),
                        Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 8.0F, (double) 20.0F,
                                (double) 8.0F),
                        BooleanOp.OR) };
        final var southShapes = new VoxelShape[] { (VoxelShape) Stream.of(
                Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F),
                Block.box((double) 8.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F, (double) 8.0F),
                Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F, (double) 8.0F),
                Block.box((double) 4.0F, (double) 16.0F, (double) 8.0F, (double) 8.0F, (double) 20.0F, (double) 12.0F))
                .reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                Shapes.join(
                        Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F,
                                (double) 8.0F),
                        Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F,
                                (double) 8.0F),
                        BooleanOp.OR),
                Shapes.join(
                        Block.box((double) 8.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F,
                                (double) 8.0F),
                        Block.box((double) 8.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F,
                                (double) 8.0F),
                        BooleanOp.OR) };
        final var westShapes = new VoxelShape[] { (VoxelShape) Stream.of(
                Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F, (double) 8.0F),
                Block.box((double) 8.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F, (double) 16.0F),
                Block.box((double) 8.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F, (double) 12.0F),
                Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 8.0F, (double) 20.0F, (double) 8.0F))
                .reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
                Shapes.join(
                        Block.box((double) 8.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F,
                                (double) 16.0F),
                        Block.box((double) 8.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F,
                                (double) 12.0F),
                        BooleanOp.OR),
                Shapes.join(
                        Block.box((double) 8.0F, (double) 0.0F, (double) 8.0F, (double) 16.0F, (double) 16.0F,
                                (double) 16.0F),
                        Block.box((double) 8.0F, (double) 16.0F, (double) 8.0F, (double) 12.0F, (double) 20.0F,
                                (double) 12.0F),
                        BooleanOp.OR) };
        SHAPES = Map.of(
                Direction.NORTH, northShapes,
                Direction.EAST, eastShapes,
                Direction.SOUTH, southShapes,
                Direction.WEST, westShapes);
        DEFAULT_SHAPE = Shapes.join(
                Block.box((double) 4.0F, (double) 16.0F, (double) 4.0F, (double) 12.0F, (double) 20.0F, (double) 12.0F),
                Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F, (double) 16.0F),
                BooleanOp.OR);
    }
}
