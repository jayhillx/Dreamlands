package com.dreamlands.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Axis;
import com.dreamlands.common.entity.vehicle.DreamBoat;
import com.dreamlands.common.entity.vehicle.DreamChestBoat;
import com.dreamlands.util.BoatTypeHelper;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.vehicle.Boat;
import org.joml.Quaternionf;

import java.util.IdentityHashMap;
import java.util.Map;

public class DreamBoatRenderer extends EntityRenderer<Boat> {
    private final Map<BoatTypeHelper.BoatType, Pair<ResourceLocation, ListModel<Boat>>> boatResources;

    public DreamBoatRenderer(EntityRendererProvider.Context context, boolean chest) {
        super(context);
        this.shadowRadius = 0.8F;
        this.boatResources = this.createBoatResources(context, chest);
    }

    private IdentityHashMap<BoatTypeHelper.BoatType, Pair<ResourceLocation, ListModel<Boat>>> createBoatResources(EntityRendererProvider.Context context, boolean chest) {
        IdentityHashMap<BoatTypeHelper.BoatType, Pair<ResourceLocation, ListModel<Boat>>> boatModel = new IdentityHashMap<>();
        BoatTypeHelper.getBoats().values().forEach((type) -> {
            boatModel.put(type, Pair.of(type.getTexture(chest), createBoatModel(context, type, chest)));
        });

        return boatModel;
    }

    private static ListModel<Boat> createBoatModel(EntityRendererProvider.Context context, BoatTypeHelper.BoatType type, boolean chest) {
        ModelPart model = context.bakeLayer(type.getModelLayer(chest));
        return type.raft()
                ? chest ? new ChestRaftModel(model) : new RaftModel(model)
                : chest ? new ChestBoatModel(model) : new BoatModel(model);
    }

    @Override
    public ResourceLocation getTextureLocation(Boat boat) {
        if (boat instanceof DreamBoat dreamBoat) {
            return this.boatResources.get(dreamBoat.getBoatType()).getFirst();
        } else if (boat instanceof DreamChestBoat mystanicaBoat) {
            return this.boatResources.get(mystanicaBoat.getBoatType()).getFirst();
        } else {
            return this.getTextureLocation(boat);
        }
    }

    @Override
    public void render(Boat boat, float f, float g, PoseStack stack, MultiBufferSource source, int i) {
        if (boat instanceof DreamBoat || boat instanceof DreamChestBoat) {
            stack.pushPose();
            stack.translate(0.0F, 0.375F, 0.0F);
            stack.mulPose(Axis.YP.rotationDegrees(180.0F - f));
            float h = boat.getHurtTime() - g;
            float j = boat.getDamage() - g;
            if (j < 0.0F) {
                j = 0.0F;
            }

            if (h > 0.0F) {
                stack.mulPose(Axis.XP.rotationDegrees(Mth.sin(h) * h * j / 10.0F * boat.getHurtDir()));
            }

            float angle = boat.getBubbleAngle(g);
            if (!Mth.equal(angle, 0.0F)) {
                stack.mulPose(new Quaternionf().setAngleAxis(angle * (float) (Math.PI / 180.0), 1.0F, 0.0F, 1.0F));
            }

            BoatTypeHelper.BoatType type;
            if (boat instanceof DreamChestBoat chestBoat) {
                type = chestBoat.getBoatType();
            } else {
                type = ((DreamBoat)boat).getBoatType();
            }

            Pair<ResourceLocation, ListModel<Boat>> pair = this.boatResources.get(type);
            ListModel<Boat> list = pair.getSecond();
            stack.scale(-1.0F, -1.0F, 1.0F);
            stack.mulPose(Axis.YP.rotationDegrees(90.0F));
            list.setupAnim(boat, g, 0.0F, -0.1F, 0.0F, 0.0F);
            list.renderToBuffer(stack, source.getBuffer(list.renderType(pair.getFirst())), i, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

            if (!boat.isUnderWater()) {
                if (list instanceof WaterPatchModel model) {
                    model.waterPatch().render(stack, source.getBuffer(RenderType.waterMask()), i, OverlayTexture.NO_OVERLAY);
                }
            }

            stack.popPose();
            super.render(boat, f, g, stack, source, i);
        } else {
            super.render(boat, f, g, stack, source, i);
        }
    }

}