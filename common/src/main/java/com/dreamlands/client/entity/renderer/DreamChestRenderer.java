package com.dreamlands.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.dreamlands.common.block.DreamChest;
import com.dreamlands.common.block.DreamTrappedChestBlock;
import com.dreamlands.util.MaterialHelper;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrightnessCombiner;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;

import java.util.Calendar;

public class DreamChestRenderer<T extends BlockEntity & LidBlockEntity> implements BlockEntityRenderer<T> {
    private final ModelPart lid;
    private final ModelPart bottom;
    private final ModelPart lock;
    private final ModelPart doubleLeftLid;
    private final ModelPart doubleLeftBottom;
    private final ModelPart doubleLeftLock;
    private final ModelPart doubleRightLid;
    private final ModelPart doubleRightBottom;
    private final ModelPart doubleRightLock;
    public boolean isHoliday;

    public DreamChestRenderer(BlockEntityRendererProvider.Context context) {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(Calendar.MONTH) + 1 == 12 && calendar.get(Calendar.DATE) >= 24 && calendar.get(Calendar.DATE) <= 26) {
            this.isHoliday = true;
        }

        ModelPart chest = context.bakeLayer(ModelLayers.CHEST);
        this.bottom = chest.getChild("bottom");
        this.lid = chest.getChild("lid");
        this.lock = chest.getChild("lock");
        ModelPart chestLeft = context.bakeLayer(ModelLayers.DOUBLE_CHEST_LEFT);
        this.doubleLeftBottom = chestLeft.getChild("bottom");
        this.doubleLeftLid = chestLeft.getChild("lid");
        this.doubleLeftLock = chestLeft.getChild("lock");
        ModelPart chestRight = context.bakeLayer(ModelLayers.DOUBLE_CHEST_RIGHT);
        this.doubleRightBottom = chestRight.getChild("bottom");
        this.doubleRightLid = chestRight.getChild("lid");
        this.doubleRightLock = chestRight.getChild("lock");
    }

    public void render(T tileEntity, float partialTicks, PoseStack stack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Level level = tileEntity.getLevel();
        BlockState chestState = level != null
                ? tileEntity.getBlockState()
                : Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH);
        ChestType chestType = chestState.hasProperty(ChestBlock.TYPE)
                ? chestState.getValue(ChestBlock.TYPE)
                : ChestType.SINGLE;

        Block block = chestState.getBlock();
        if (block instanceof AbstractChestBlock<?> chestBlock) {
            stack.pushPose();
            float rotation = chestState.getValue(ChestBlock.FACING).toYRot();
            stack.translate(0.5D, 0.5D, 0.5D);
            stack.mulPose(Axis.YP.rotationDegrees(-rotation));
            stack.translate(-0.5D, -0.5D, -0.5D);

            DoubleBlockCombiner.NeighborCombineResult<? extends ChestBlockEntity> combineResult;
            if (level != null) {
                combineResult = chestBlock.combine(chestState, level, tileEntity.getBlockPos(), true);
            } else {
                combineResult = DoubleBlockCombiner.Combiner::acceptNone;
            }

            float lidOpenness = combineResult.apply(ChestBlock.opennessCombiner(tileEntity)).get(partialTicks);
            lidOpenness = 1.0F - lidOpenness;
            lidOpenness = 1.0F - lidOpenness * lidOpenness * lidOpenness;

            /// use the chest materials created
            VertexConsumer vertex = this.getChestMaterial(tileEntity, chestType).buffer(bufferSource, RenderType::entityCutout);
            int combinedLight = combineResult.apply(new BrightnessCombiner<>()).applyAsInt(packedLight);

            if (chestType != ChestType.SINGLE) {
                if (chestType == ChestType.LEFT) {
                    this.render(stack, vertex, this.doubleLeftLid, this.doubleLeftLock, this.doubleLeftBottom, lidOpenness, combinedLight, packedOverlay);
                } else {
                    this.render(stack, vertex, this.doubleRightLid, this.doubleRightLock, this.doubleRightBottom, lidOpenness, combinedLight, packedOverlay);
                }
            } else {
                this.render(stack, vertex, this.lid, this.lock, this.bottom, lidOpenness, combinedLight, packedOverlay);
            }

            stack.popPose();
        }
    }

    public Material getChestMaterial(T tileEntity, ChestType chestType) {
        DreamChest chest = (DreamChest) tileEntity.getBlockState().getBlock();

        return MaterialHelper.getChestMaterial(
                chest.getChestMaterialName(),
                chestType,
                chest instanceof DreamTrappedChestBlock,
                chest.hasHolidayVariant(),
                this.isHoliday
        );
    }

    public void render(PoseStack stack, VertexConsumer vertex, ModelPart lid, ModelPart lock, ModelPart bottom, float lidAngle, int packedLight, int packedOverlay) {
        lid.xRot = -(lidAngle * ((float) Math.PI / 2F));
        lock.xRot = lid.xRot;
        lid.render(stack, vertex, packedLight, packedOverlay);
        lock.render(stack, vertex, packedLight, packedOverlay);
        bottom.render(stack, vertex, packedLight, packedOverlay);
    }

}