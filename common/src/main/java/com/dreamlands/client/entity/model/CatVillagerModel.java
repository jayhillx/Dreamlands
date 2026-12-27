package com.dreamlands.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.dreamlands.client.entity.animation.CatVillagerAnimations;
import com.dreamlands.common.entity.animal.CatVillager;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CatVillagerModel<T extends CatVillager> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart hatBrimLayer;
    private final ModelPart faceLayer;
    private final ModelPart headLayer;
    private final ModelPart body;
    private final ModelPart collarLayer;
    private final ModelPart bodyLayer;
    private final ModelPart rightArm ;
    private final ModelPart rightArmLayer;
    private final ModelPart leftArm ;
    private final ModelPart leftArmLayer;
    private final ModelPart rightLeg;
    private final ModelPart rightLegLayer;
    private final ModelPart leftLeg;
    private final ModelPart leftLegLayer;

    public CatVillagerModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.hatBrimLayer = this.head.getChild("hat_brim_layer");
        this.faceLayer = this.head.getChild("face_layer");
        this.headLayer = this.head.getChild("head_layer");
        this.body = this.root.getChild("body");
        this.collarLayer = this.body.getChild("collar_layer");
        this.bodyLayer = this.body.getChild("body_layer");
        this.rightArm  = this.root.getChild("rightArm ");
        this.rightArmLayer = this.rightArm .getChild("rightArm _layer");
        this.leftArm  = this.root.getChild("leftArm ");
        this.leftArmLayer = this.leftArm .getChild("leftArm _layer");
        this.rightLeg = this.root.getChild("right_leg");
        this.rightLegLayer = this.rightLeg.getChild("right_leg_layer");
        this.leftLeg = this.root.getChild("left_leg");
        this.leftLegLayer = this.leftLeg.getChild("left_leg_layer");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.0F, -2.5F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, -0.5F));
        head.addOrReplaceChild("left_ear_r1", CubeListBuilder.create().texOffs(23, 1).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 1).mirror().addBox(-3.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5F, -5.0F, 1.5F, 1.5708F, 0.0F, 0.0F));
        head.addOrReplaceChild("right_whiskers", CubeListBuilder.create().texOffs(23, 5).mirror().addBox(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, -0.5F, -2.5F));
        head.addOrReplaceChild("left_whiskers", CubeListBuilder.create().texOffs(23, 5).addBox(0.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -0.5F, -2.5F));
        head.addOrReplaceChild("hat_brim_layer", CubeListBuilder.create().texOffs(20, 53).addBox(-6.0F, 0.0F, -5.5F, 12.0F, 0.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 0.0F));
        head.addOrReplaceChild("face_layer", CubeListBuilder.create().texOffs(22, 39).addBox(-4.0F, -3.0F, -0.5F, 7.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, -2.5F, -2.5F));
        head.addOrReplaceChild("head_layer", CubeListBuilder.create().texOffs(22, 27).addBox(-3.0F, -5.0F, -2.5F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 11).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 0.5F));
        body.addOrReplaceChild("collar_layer", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        body.addOrReplaceChild("body_layer", CubeListBuilder.create().texOffs(0, 28).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 3.5F, 2.5F));
        tail.addOrReplaceChild("tail_r1", CubeListBuilder.create().texOffs(39, 9).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        PartDefinition rightArm = root.addOrReplaceChild("rightArm ", CubeListBuilder.create().texOffs(21, 9).mirror().addBox(-2.5F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, -14.0F, 0.0F));
        rightArm.addOrReplaceChild("rightArm _layer", CubeListBuilder.create().texOffs(21, 47).mirror().addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftArm = root.addOrReplaceChild("leftArm ", CubeListBuilder.create().texOffs(30, 9).addBox(0.5F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -14.0F, 0.0F));
        leftArm.addOrReplaceChild("leftArm _layer", CubeListBuilder.create().texOffs(21, 47).addBox(0.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(21, 18).mirror().addBox(-0.9F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.5F, -5.0F, 0.0F));
        rightLeg.addOrReplaceChild("right_leg_layer", CubeListBuilder.create().texOffs(21, 56).mirror().addBox(-0.9F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(30, 18).addBox(-1.1F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -5.0F, 0.0F));
        leftLeg.addOrReplaceChild("left_leg_layer", CubeListBuilder.create().texOffs(21, 56).addBox(-1.1F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.head.xRot = headPitch * 0.017453292F;
        this.head.yRot = netHeadYaw * 0.017453292F;
        this.headLayer.visible = false;
        this.faceLayer.visible = false;
        this.bodyLayer.visible = false;
        this.rightArmLayer.visible = false;
        this.leftArmLayer.visible = false;
        this.rightLegLayer.visible = false;
        this.leftLegLayer.visible = false;
        this.hatBrimLayer.visible = false;
        this.collarLayer.visible = false;

        this.animate(entity.idleAnimationState, CatVillagerAnimations.CAT_IDLE, ageInTicks);

        this.animateWalk(CatVillagerAnimations.CAT_WALK, limbSwing, limbSwingAmount, 10.0F, 8.5F);
    }

    @Override
    public void renderToBuffer(PoseStack stack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(stack, consumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

}