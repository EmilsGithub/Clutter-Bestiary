package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.animation_handling.animation_states.StoatEntityAnimationState;
import net.emilsg.clutterbestiary.entity.client.animation.AnimationBindings;
import net.emilsg.clutterbestiary.entity.client.animation.BabyStoatEntityAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.ParentTameableModel;
import net.emilsg.clutterbestiary.entity.custom.StoatEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class BabyStoatModel<T extends StoatEntity> extends ParentTameableModel<T> {
    private static final AnimationBindings<StoatEntity, StoatEntityAnimationState> ANIMATIONS = new AnimationBindings<StoatEntity, StoatEntityAnimationState>()
            .bind(StoatEntityAnimationState.LAYING_DOWN, BabyStoatEntityAnimations.STOAT_LAYING_DOWN)
            .bind(StoatEntityAnimationState.SLEEPING, BabyStoatEntityAnimations.STOAT_SLEEPING)
            .bind(StoatEntityAnimationState.STANDING_UP, BabyStoatEntityAnimations.STOAT_STANDING_UP)
            .bind(StoatEntityAnimationState.SIT_START, BabyStoatEntityAnimations.STOAT_SIT_START)
            .bind(StoatEntityAnimationState.SITTING, BabyStoatEntityAnimations.STOAT_SITTING)
            .bind(StoatEntityAnimationState.SITTING_UP, BabyStoatEntityAnimations.STOAT_SITTING_UP)
            .bind(StoatEntityAnimationState.SIT_END, BabyStoatEntityAnimations.STOAT_SIT_END);
    private final ModelPart all;
    private final ModelPart back;
    private final ModelPart tail;
    private final ModelPart tailTip;
    private final ModelPart backLeftLeg;
    private final ModelPart backRightLeg;
    private final ModelPart front;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart leftEar;
    private final ModelPart rightEar;

    public BabyStoatModel(ModelPart root) {
        super(root);
        this.all = root.getChild("all");
        this.back = this.all.getChild("back");
        this.tail = this.back.getChild("tail");
        this.tailTip = this.tail.getChild("tailTip");
        this.backLeftLeg = this.back.getChild("backLeftLeg");
        this.backRightLeg = this.back.getChild("backRightLeg");
        this.front = this.all.getChild("front");
        this.frontLeftLeg = this.front.getChild("frontLeftLeg");
        this.frontRightLeg = this.front.getChild("frontRightLeg");
        this.neck = this.front.getChild("neck");
        this.head = this.neck.getChild("head");
        this.leftEar = this.head.getChild("leftEar");
        this.rightEar = this.head.getChild("rightEar");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 24.5F, -1.0F));

        PartDefinition back = all.addOrReplaceChild("back", CubeListBuilder.create().texOffs(8, 5).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 1.0F));

        PartDefinition tail = back.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.125F)), PartPose.offset(0.0F, -0.5F, 1.75F));

        PartDefinition tailTip = tail.addOrReplaceChild("tailTip", CubeListBuilder.create().texOffs(8, 9).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.125F)), PartPose.offset(0.0F, 0.0F, 1.75F));

        PartDefinition backLeftLeg = back.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(6, 15).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.001F)), PartPose.offset(0.75F, 1.5F, 1.5F));

        PartDefinition backRightLeg = back.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(14, 13).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.001F)), PartPose.offset(-0.75F, 1.5F, 1.5F));

        PartDefinition front = all.addOrReplaceChild("front", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.5F, -4.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 2.0F));

        PartDefinition frontLeftLeg = front.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(10, 13).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.001F)), PartPose.offset(0.75F, 1.5F, -3.5F));

        PartDefinition frontRightLeg = front.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(14, 3).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.001F)), PartPose.offset(-0.75F, 1.5F, -3.5F));

        PartDefinition neck = front.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -4.5F));

        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(14, 15).addBox(0.251F, -1.0F, -1.251F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F))
                .texOffs(14, 15).addBox(-1.251F, -1.0F, -1.251F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F))
                .texOffs(10, 15).addBox(-1.251F, -1.0F, -0.751F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F))
                .texOffs(10, 15).addBox(0.251F, -1.0F, -0.751F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F))
                .texOffs(0, 5).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(10, 3).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(6, 13).addBox(-0.5F, -0.725F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 0.0F, -0.5F));

        PartDefinition leftEar = head.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(10, 0).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.85F, -1.5F, 0.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition rightEar = head.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 13).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.85F, -1.5F, 0.5F, 0.0F, 0.7854F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(StoatEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(entity, netHeadYaw, headPitch, ageInTicks);

        this.animateWalk(entity.isFleeing() ? BabyStoatEntityAnimations.STOAT_HOP_WALK : BabyStoatEntityAnimations.STOAT_WALK, limbSwing, limbSwingAmount, 3.5f, 3.0f);

        this.animate(entity.rightEarTwitchAnimationState, BabyStoatEntityAnimations.STOAT_RIGHT_EAR_TWITCH, ageInTicks, 1f);
        this.animate(entity.leftEarTwitchAnimationState, BabyStoatEntityAnimations.STOAT_LEFT_EAR_TWITCH, ageInTicks, 1f);

        ANIMATIONS.apply(entity, entity.getAnimationController(), ageInTicks, this::animate);
    }

    @Override
    protected ModelPart getHeadPart() {
        return this.head;
    }
}
