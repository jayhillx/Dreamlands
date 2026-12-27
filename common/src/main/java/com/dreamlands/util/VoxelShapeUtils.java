/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.BiFunction;
import java.util.function.Function;

public class VoxelShapeUtils {

    /**
     * Helper for creating a voxel shape that will rotate with the blocks direction state.
     * <p>
     * Currently only for horizontal use.
     *
     * <pre>{@code
     *  private static final Function<Direction, VoxelShape> SHAPE = VoxelShapeUtils.createShapeRotator(Block.box(3.0D, 3.0D, 3.0D, 13.0D, 13.0D, 18.0D));
     * }</pre>
     *
     * <pre>{@code
     *  @Override
     *  public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
     *      return SHAPE.apply(state.getValue(FACING));
     *  }
     * }</pre>
     *
     * @param shape Just one shape that should be used.
     */
    public static Function<Direction, VoxelShape> createShapeRotator(VoxelShape shape) {
        BiFunction<Direction, Integer, VoxelShape> rotator = createShapeRotator(new VoxelShape[]{shape});
        return (direction) -> rotator.apply(direction, 0);
    }

    /**
     * Helper for creating multiple voxel shapes that will rotate with the blocks direction state.
     *
     * <pre>{@code
     *  private static final VoxelShape[] CAKE_SHAPES = {
     *          Block.box(1.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(3.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(5.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(7.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(9.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(11.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D),
     *          Block.box(13.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D)
     *  };
     *  private static final BiFunction<Direction, Integer, VoxelShape> SHAPE_BY_PROPERTIES = VoxelShapeUtils.createShapeRotator(CAKE_SHAPES);
     * }</pre>
     *
     * <pre>{@code
     *  @Override
     *  public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
     *      return SHAPE_BY_PROPERTIES.apply(state.getValue(FACING), state.getValue(BITES));
     *  }
     * }</pre>
     *
     * @param shapes An array of shapes to be used.
     */
    public static BiFunction<Direction, Integer, VoxelShape> createShapeRotator(VoxelShape[] shapes) {
        return Util.memoize((direction, index) -> {
            VoxelShape shape = shapes[index];

            if (direction == Direction.NORTH) {
                return shape;
            }

            VoxelShape rotated = Shapes.empty();
            for (AABB box : shape.toAabbs()) {
                AABB rotatedBox = switch (direction) {
                    case EAST -> new AABB(1 - box.maxZ, box.minY, box.minX, 1 - box.minZ, box.maxY, box.maxX);
                    case SOUTH -> new AABB(1 - box.maxX, box.minY, 1 - box.maxZ, 1 - box.minX, box.maxY, 1 - box.minZ);
                    case WEST -> new AABB(box.minZ, box.minY, 1 - box.maxX, box.maxZ, box.maxY, 1 - box.minX);
                    default -> box;
                };

                rotated = Shapes.or(rotated, Shapes.create(rotatedBox));
            }

            return rotated.optimize();
        });
    }

}