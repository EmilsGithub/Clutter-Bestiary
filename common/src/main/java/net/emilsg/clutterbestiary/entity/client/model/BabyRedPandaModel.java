package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.animation_handling.animation_states.RedPandaEntityAnimationState;
import net.emilsg.clutterbestiary.entity.client.animation.AnimationBindings;
import net.emilsg.clutterbestiary.entity.client.animation.BabyRedPandaAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.ParentTameableModel;
import net.emilsg.clutterbestiary.entity.custom.RedPandaEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class BabyRedPandaModel<T extends RedPandaEntity> extends ParentTameableModel<T> {
    private static final AnimationBindings<RedPandaEntity, RedPandaEntityAnimationState> ANIMATIONS = new AnimationBindings<RedPandaEntity, RedPandaEntityAnimationState>()
            .bind(RedPandaEntityAnimationState.LAYING_DOWN, BabyRedPandaAnimations.RED_PANDA_LAY_DOWN)
            .bind(RedPandaEntityAnimationState.SLEEPING, BabyRedPandaAnimations.RED_PANDA_SLEEP)
            .bind(RedPandaEntityAnimationState.STANDING_UP, BabyRedPandaAnimations.RED_PANDA_STAND_UP)
            .bind(RedPandaEntityAnimationState.STARTING_Y_POSE, BabyRedPandaAnimations.RED_PANDA_Y_POSE_START)
            .bind(RedPandaEntityAnimationState.Y_POSING, BabyRedPandaAnimations.RED_PANDA_Y_POSING)
            .bind(RedPandaEntityAnimationState.ENDING_Y_POSE, BabyRedPandaAnimations.RED_PANDA_Y_POSE_END)
            .bind(RedPandaEntityAnimationState.SIT_START, BabyRedPandaAnimations.RED_PANDA_SIT_START)
            .bind(RedPandaEntityAnimationState.SIT_END, BabyRedPandaAnimations.RED_PANDA_SIT_END);
    private final ModelPart all;
    private final ModelPart body;
    private final ModelPart head;
    private float dropPitch;

    public BabyRedPandaModel(ModelPart root) {
        super(root);
        this.all = root.getChild("all");
        this.body = this.all.getChild("body");
        this.head = this.body.getChild("head");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 21.0F, 5.0F));

        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition tailOne = body.addOrReplaceChild("tailOne", CubeListBuilder.create().texOffs(12, 7).addBox(-1.0F, -1.0F, -0.15F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.4F, 0.1745F, 0.0F, 0.0F));

        PartDefinition tailTwo = tailOne.addOrReplaceChild("tailTwo", CubeListBuilder.create().texOffs(12, 11).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 1.8F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 7).addBox(-1.5F, -1.0F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -3.5F));

        PartDefinition snout = head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(14, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F))
                .texOffs(14, 5).addBox(-0.5F, -0.225F, -0.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 1.0F, -3.5F));

        PartDefinition rightEar = head.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(6, 13).addBox(-1.25F, -1.25F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(-1.0F, -0.5F, -1.0F));

        PartDefinition leftEar = head.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 13).addBox(-0.75F, -1.25F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(1.0F, -0.5F, -1.0F));

        PartDefinition frontLeftLeg = all.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(14, 2).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.75F, 1.25F, -6.5F));

        PartDefinition frontRightLeg = all.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(12, 15).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.75F, 1.25F, -6.5F));

        PartDefinition backLeftLeg = all.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.75F, 1.25F, -3.5F));

        PartDefinition backRightLeg = all.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(4, 16).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.75F, 1.25F, -3.5F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(entity, headYaw, headPitch, animationProgress);

        this.animateWalk(BabyRedPandaAnimations.RED_PANDA_WALK, limbAngle, limbDistance, 3f, 2f);

        ANIMATIONS.apply(entity, entity.getAnimationController(), animationProgress, this::animate);
        this.animate(entity.rightEarTwitchAnimationState, BabyRedPandaAnimations.RED_PANDA_RIGHT_EAR_TWITCH, animationProgress, 1f);
        this.animate(entity.leftEarTwitchAnimationState, BabyRedPandaAnimations.RED_PANDA_LEFT_EAR_TWITCH, animationProgress, 1f);
        this.animate(entity.sniffAnimationState, BabyRedPandaAnimations.RED_PANDA_SNIFF, animationProgress, 1f);
    }

    @Override
    protected ModelPart getHeadPart() {
        return this.head;
    }
}
