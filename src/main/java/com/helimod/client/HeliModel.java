package com.helimod.client;

import com.helimod.HeliMod;
import com.helimod.entity.HeliEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Light utility helicopter: glazed cockpit (the pilot is visible inside), engine cowl,
 * tail boom with fin and tail rotor, four-blade main rotor, skids, stub wings with rocket pods
 * and a chin gun that follows the pilot's pitch. Texture 256x256, front = -Z, ground = y 24.
 * The model and its texture are generated together (see README), the glass is transparent in the texture.
 */
public class HeliModel<T extends HeliEntity> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(HeliMod.MODID, "heli"), "main");

    private final ModelPart root;
    private final ModelPart rotor;
    private final ModelPart tailRotor;
    private final ModelPart gun;

    public HeliModel(ModelPart root) {
        this.root = root;
        this.rotor = root.getChild("rotor");
        this.tailRotor = root.getChild("tail_rotor");
        this.gun = root.getChild("gun");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("floor",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, 10.0F, -18.0F, 16.0F, 8.0F, 36.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("chin",
                CubeListBuilder.create().texOffs(104, 0).addBox(-6.0F, 11.0F, -24.0F, 12.0F, 6.0F, 6.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("canopy",
                CubeListBuilder.create().texOffs(140, 0).addBox(-7.0F, -13.0F, -17.0F, 14.0F, 23.0F, 19.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("cabin",
                CubeListBuilder.create().texOffs(0, 44).addBox(-8.0F, -2.0F, 2.0F, 16.0F, 12.0F, 16.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("cowl",
                CubeListBuilder.create().texOffs(64, 44).addBox(-6.0F, -8.0F, 3.0F, 12.0F, 6.0F, 14.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("exh_l",
                CubeListBuilder.create().texOffs(116, 44).addBox(6.0F, -5.0F, 14.0F, 2.0F, 2.0F, 5.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("exh_r",
                CubeListBuilder.create().texOffs(130, 44).addBox(-8.0F, -5.0F, 14.0F, 2.0F, 2.0F, 5.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("boom1",
                CubeListBuilder.create().texOffs(144, 44).addBox(-3.0F, 0.0F, 18.0F, 6.0F, 6.0F, 18.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("boom2",
                CubeListBuilder.create().texOffs(192, 44).addBox(-2.0F, 0.0F, 36.0F, 4.0F, 5.0F, 14.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("fin",
                CubeListBuilder.create().texOffs(228, 44).addBox(-1.0F, -13.0F, 44.0F, 2.0F, 16.0F, 8.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("stab",
                CubeListBuilder.create().texOffs(0, 72).addBox(-8.0F, 1.0F, 42.0F, 16.0F, 1.0F, 6.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("mast",
                CubeListBuilder.create().texOffs(44, 72).addBox(-2.0F, -17.0F, 8.0F, 4.0F, 9.0F, 4.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("skid_l",
                CubeListBuilder.create().texOffs(60, 72).addBox(8.0F, 22.0F, -16.0F, 2.0F, 2.0F, 34.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("skid_r",
                CubeListBuilder.create().texOffs(132, 72).addBox(-10.0F, 22.0F, -16.0F, 2.0F, 2.0F, 34.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("strut_a",
                CubeListBuilder.create().texOffs(204, 72).addBox(8.0F, 18.0F, -8.0F, 1.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("strut_b",
                CubeListBuilder.create().texOffs(210, 72).addBox(8.0F, 18.0F, 8.0F, 1.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("strut_c",
                CubeListBuilder.create().texOffs(216, 72).addBox(-9.0F, 18.0F, -8.0F, 1.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("strut_d",
                CubeListBuilder.create().texOffs(222, 72).addBox(-9.0F, 18.0F, 8.0F, 1.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("wing_l",
                CubeListBuilder.create().texOffs(0, 108).addBox(8.0F, 5.0F, -2.0F, 8.0F, 2.0F, 10.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("wing_r",
                CubeListBuilder.create().texOffs(36, 108).addBox(-16.0F, 5.0F, -2.0F, 8.0F, 2.0F, 10.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("pod_l",
                CubeListBuilder.create().texOffs(72, 108).addBox(13.0F, 8.0F, -6.0F, 3.0F, 3.0F, 14.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("pod_r",
                CubeListBuilder.create().texOffs(106, 108).addBox(-16.0F, 8.0F, -6.0F, 3.0F, 3.0F, 14.0F),
                PartPose.ZERO);

        // Main rotor: hub and two crossed blades, spins around the vertical axis
        root.addOrReplaceChild("rotor",
                CubeListBuilder.create()
                        .texOffs(0, 125).addBox(-32.0F, -1.0F, -1.5F, 64.0F, 1.0F, 3.0F)
                        .texOffs(0, 129).addBox(-1.5F, -1.0F, -32.0F, 3.0F, 1.0F, 64.0F)
                        .texOffs(134, 129).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 2.0F, 6.0F),
                PartPose.offset(0.0F, -17.0F, 10.0F));

        // Tail rotor on the right side of the fin, spins around the X axis
        root.addOrReplaceChild("tail_rotor",
                CubeListBuilder.create()
                        .texOffs(158, 129).addBox(0.0F, -6.0F, -1.0F, 1.0F, 12.0F, 2.0F)
                        .texOffs(164, 129).addBox(0.0F, -1.0F, -6.0F, 1.0F, 2.0F, 12.0F),
                PartPose.offset(1.0F, -7.0F, 48.0F));

        // Chin gun, follows the pilot's pitch
        root.addOrReplaceChild("gun",
                CubeListBuilder.create().texOffs(190, 129).addBox(-1.5F, -1.5F, -12.0F, 3.0F, 3.0F, 14.0F),
                PartPose.offset(0.0F, 17.0F, -22.0F));

        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        // Rotors spin while somebody sits in the helicopter or it is in the air.
        if (entity.isVehicle() || !entity.onGround()) {
            this.rotor.yRot = ageInTicks * 1.6F;
            this.tailRotor.xRot = ageInTicks * 2.2F;
        }
        // Negative pitch = looking up.
        this.gun.xRot = Mth.clamp(headPitch, -30.0F, 30.0F) * ((float) Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
