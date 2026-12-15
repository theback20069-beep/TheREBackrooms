package com.steelrework.therebackrooms.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;

/** Separate low-poly geometry and idle motion for each Backrooms creature. */
public class BackroomsMobModel extends ZombieModel<ZombieRenderState> {
    public enum Variant { CLOSER, NEIGHBOR, STATIC_WALKER, PEEKER, FLOWER_EYE, GIANT_BLOOM }
    private final Variant variant;

    public BackroomsMobModel(ModelPart root, Variant variant) {
        super(root);
        this.variant = variant;
    }

    public static LayerDefinition createLayer(Variant variant) {
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(0.0F), 0.0F);
        PartDefinition root = mesh.getRoot();
        float head = variant == Variant.CLOSER ? 3.0F : (variant == Variant.GIANT_BLOOM ? 6.0F : 4.0F);
        float headHeight = variant == Variant.CLOSER ? 7.0F : (variant == Variant.PEEKER ? 6.0F : (variant == Variant.GIANT_BLOOM ? 10.0F : 8.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-head, -8.0F, -head, head * 2.0F, headHeight, head * 2.0F), PartPose.ZERO);
        root.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(32, 0)
                .addBox(-head, -8.0F, -head, head * 2.0F, headHeight, head * 2.0F, new CubeDeformation(0.45F)), PartPose.ZERO);

        float torsoWidth = variant == Variant.GIANT_BLOOM ? 13.0F : (variant == Variant.NEIGHBOR ? 8.0F : (variant == Variant.FLOWER_EYE ? 5.0F : 6.0F));
        float torsoHeight = variant == Variant.GIANT_BLOOM ? 18.0F : (variant == Variant.CLOSER ? 14.0F : (variant == Variant.PEEKER ? 7.0F : 11.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16)
                .addBox(-torsoWidth / 2.0F, 0.0F, -2.0F, torsoWidth, torsoHeight, 4.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        float armWidth = variant == Variant.GIANT_BLOOM ? 6.0F : (variant == Variant.CLOSER ? 2.5F : (variant == Variant.NEIGHBOR ? 4.0F : 3.0F));
        float armHeight = variant == Variant.GIANT_BLOOM ? 20.0F : (variant == Variant.CLOSER ? 17.0F : (variant == Variant.PEEKER ? 7.0F : 12.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16)
                .addBox(-armWidth / 2.0F, -2.0F, -2.0F, armWidth, armHeight, 4.0F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16)
                .addBox(-armWidth / 2.0F, -2.0F, -2.0F, armWidth, armHeight, 4.0F),
                PartPose.offset(5.0F, 2.0F, 0.0F));

        float legWidth = variant == Variant.GIANT_BLOOM ? 5.0F : (variant == Variant.CLOSER ? 2.5F : (variant == Variant.NEIGHBOR ? 4.0F : 3.0F));
        float legHeight = variant == Variant.GIANT_BLOOM ? 15.0F : (variant == Variant.CLOSER ? 14.0F : (variant == Variant.PEEKER ? 6.0F : 12.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16)
                .addBox(-legWidth / 2.0F, 0.0F, -2.0F, legWidth, legHeight, 4.0F),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 16)
                .addBox(-legWidth / 2.0F, 0.0F, -2.0F, legWidth, legHeight, 4.0F),
                PartPose.offset(1.9F, 12.0F, 0.0F));

        if (variant == Variant.FLOWER_EYE || variant == Variant.GIANT_BLOOM) {
            PartDefinition flowerHead = root.getChild("head");
            int petals = variant == Variant.GIANT_BLOOM ? 8 : 4;
            float petalRadius = variant == Variant.GIANT_BLOOM ? 7.0F : 4.0F;
            for (int i = 0; i < petals; i++) {
                float angle = (float)(Math.PI * 2.0D * i / petals);
                float size = variant == Variant.GIANT_BLOOM ? 5.0F : 2.0F;
                flowerHead.addOrReplaceChild("petal_" + i,
                        CubeListBuilder.create().texOffs(32, 32).addBox(-size, -size, -1.0F, size * 2.0F, size * 2.0F, 2.0F),
                        PartPose.offsetAndRotation((float)Math.cos(angle) * petalRadius, -3.0F,
                                (float)Math.sin(angle) * petalRadius, 0.0F, angle, 0.0F));
            }
            flowerHead.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(48, 0)
                    .addBox(-2.5F, -2.5F, -4.1F, 5.0F, 5.0F, 1.0F), PartPose.ZERO);
        }
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override public void setupAnim(ZombieRenderState state) {
        super.setupAnim(state);
        float t = state.ageInTicks;
        switch (variant) {
            case CLOSER -> {
                head.zRot = (float)Math.sin(t * 0.11F) * 0.045F;
                body.xRot = -0.06F + (float)Math.sin(t * 0.07F) * 0.025F;
            }
            case NEIGHBOR -> {
                head.zRot = (float)Math.sin(t * 0.045F) * 0.16F;
                head.xRot += (float)Math.sin(t * 0.035F) * 0.035F;
            }
            case STATIC_WALKER -> {
                body.zRot = (float)Math.sin(t * 0.09F) * 0.06F;
                rightArm.zRot = -0.12F;
                leftArm.zRot = 0.12F;
            }
            case PEEKER -> {
                head.xRot += (float)Math.sin(t * 0.16F) * 0.12F;
                body.xRot = 0.12F;
            }
            case FLOWER_EYE -> {
                for (int i = 0; i < 4; i++) {
                    ModelPart petal = head.getChild("petal_" + i);
                    petal.zRot = (float)Math.sin(t * 0.08F + i * 1.57F) * 0.12F;
                }
                head.yRot += (float)Math.sin(t * 0.035F) * 0.08F;
            }
            case GIANT_BLOOM -> {
                for (int i = 0; i < 8; i++) {
                    ModelPart petal = head.getChild("petal_" + i);
                    petal.zRot = (float)Math.sin(t * 0.045F + i * 0.78F) * 0.18F;
                }
                head.yRot += (float)Math.sin(t * 0.02F) * 0.05F;
                body.xRot = (float)Math.sin(t * 0.035F) * 0.035F;
            }
        }
    }
}
