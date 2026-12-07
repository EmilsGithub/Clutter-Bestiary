package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.entity.client.animation.EmberTortoiseEntityAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.BestiaryModel;
import net.emilsg.clutterbestiary.entity.custom.EmberTortoiseEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class BabyEmberTortoiseModel<T extends EmberTortoiseEntity> extends BestiaryModel<T> {
    private final ModelPart all;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;

    public BabyEmberTortoiseModel(ModelPart root) {
        super(root);
        this.all = this.root.getChild("all");
        this.body = this.all.getChild("body");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 27.0F, 0.0F));

        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition shell = body.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, 4.0F, -6.0F, 10.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 27).addBox(-4.0F, 7.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(44, 6).addBox(-3.0F, 3.0F, -6.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 15).addBox(-4.0F, 2.0F, -5.0F, 8.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, 0.0F));

        PartDefinition shellTwo = shell.addOrReplaceChild("shellTwo", CubeListBuilder.create().texOffs(36, 15).addBox(-3.0F, -12.0F, -4.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition frontRightLeg = body.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(26, 39).addBox(0.0F, -0.5F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.25F, -5.5F, -5.25F));

        PartDefinition backRightLeg = body.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(44, 0).addBox(0.0F, -0.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.25F, -5.5F, 5.25F));

        PartDefinition frontLeftLeg = body.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(14, 38).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(4.25F, -5.5F, -5.25F));

        PartDefinition backLeftLeg = body.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(38, 39).addBox(-3.0F, -0.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(4.25F, -5.5F, 5.25F));

        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, -6.5F, -4.5F));

        PartDefinition throat = neck.addOrReplaceChild("throat", CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.4239F, -1.3827F));

        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(36, 25).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -1.25F, -4.0F));

        PartDefinition lowerHead = head.addOrReplaceChild("lowerHead", CubeListBuilder.create().texOffs(36, 32).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(EmberTortoiseEntity entity, float limbSwing, float limbSwingAmount, float animationProgress, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(entity, netHeadYaw, headPitch, animationProgress);

        if (!entity.isShielding())
            this.animateWalk(EmberTortoiseEntityAnimations.EMBER_TORTOISE_WALK, limbSwing, limbSwingAmount, 3f, 2f);
        if (entity.isShielding()) {
            this.animate(entity.shieldingAnimationState, EmberTortoiseEntityAnimations.EMBER_TORTOISE_SHIELD, animationProgress, 1f);
            this.animate(entity.shieldingTubeAnimationState, EmberTortoiseEntityAnimations.EMBER_TORTOISE_SHIELD_TUBE_LOOP, animationProgress, 1f);
        }

        this.animate(entity.attackAnimationState, EmberTortoiseEntityAnimations.EMBER_TORTOISE_ATTACK, animationProgress, 1f);
    }

    @Override
    protected ModelPart getHeadPart() {
        return head;
    }
}
