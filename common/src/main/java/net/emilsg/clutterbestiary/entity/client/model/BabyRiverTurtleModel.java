package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.animation_handling.animation_states.RiverTurtleAnimationState;
import net.emilsg.clutterbestiary.entity.client.animation.AnimationBindings;
import net.emilsg.clutterbestiary.entity.client.animation.RiverTurtleAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.BestiaryModel;
import net.emilsg.clutterbestiary.entity.custom.RiverTurtleEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class BabyRiverTurtleModel<T extends RiverTurtleEntity> extends BestiaryModel<T> {
    private static final AnimationBindings<RiverTurtleEntity, RiverTurtleAnimationState> ANIMATIONS = new AnimationBindings<RiverTurtleEntity, RiverTurtleAnimationState>()
            .bind(RiverTurtleAnimationState.HIDING, RiverTurtleAnimations.RIVER_TURTLE_HIDE)
            .bind(RiverTurtleAnimationState.UNHIDING, RiverTurtleAnimations.RIVER_TURTLE_UNHIDE)
            .bind(RiverTurtleAnimationState.SIT_START, RiverTurtleAnimations.RIVER_TURTLE_SIT_START)
            .bind(RiverTurtleAnimationState.SIT_END, RiverTurtleAnimations.RIVER_TURTLE_SIT_END);
    private final ModelPart all;
    private final ModelPart body;
    private final ModelPart frontLegs;
    private final ModelPart frontRightLeg;
    private final ModelPart frontRightLegToes;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontLeftLegToes;
    private final ModelPart backLegs;
    private final ModelPart backRightLeg;
    private final ModelPart backRightLegToes;
    private final ModelPart backLeftLeg;
    private final ModelPart backLeftLegToes;
    private final ModelPart stomach;
    private final ModelPart shell;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart tail;

    public BabyRiverTurtleModel(ModelPart root) {
        super(root);
        this.all = root.getChild("all");
        this.body = this.all.getChild("body");
        this.frontLegs = this.body.getChild("frontLegs");
        this.frontRightLeg = this.frontLegs.getChild("frontRightLeg");
        this.frontRightLegToes = this.frontRightLeg.getChild("frontRightLegToes");
        this.frontLeftLeg = this.frontLegs.getChild("frontLeftLeg");
        this.frontLeftLegToes = this.frontLeftLeg.getChild("frontLeftLegToes");
        this.backLegs = this.body.getChild("backLegs");
        this.backRightLeg = this.backLegs.getChild("backRightLeg");
        this.backRightLegToes = this.backRightLeg.getChild("backRightLegToes");
        this.backLeftLeg = this.backLegs.getChild("backLeftLeg");
        this.backLeftLegToes = this.backLeftLeg.getChild("backLeftLegToes");
        this.stomach = this.body.getChild("stomach");
        this.shell = this.body.getChild("shell");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(2.0F, 25.0F, 3.0F));

        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(-2.0F, -2.0F, 0.0F));

        PartDefinition frontLegs = body.addOrReplaceChild("frontLegs", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -5.25F));

        PartDefinition frontRightLeg = frontLegs.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(14, 14).addBox(0.0F, 0.0F, -0.01F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -1.0F, 1.0F));

        PartDefinition frontRightLegToes = frontRightLeg.addOrReplaceChild("frontRightLegToes", CubeListBuilder.create().texOffs(8, 16).addBox(0.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offset(0.0F, 0.99F, 0.0F));

        PartDefinition frontLeftLeg = frontLegs.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(10, 14).addBox(-1.0F, 0.0F, -0.01F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -1.0F, 1.0F));

        PartDefinition frontLeftLegToes = frontLeftLeg.addOrReplaceChild("frontLeftLegToes", CubeListBuilder.create().texOffs(4, 16).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.99F, 0.0F));

        PartDefinition backLegs = body.addOrReplaceChild("backLegs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.25F));

        PartDefinition backRightLeg = backLegs.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(6, 14).addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offset(-2.0F, 0.0F, -1.0F));

        PartDefinition backRightLegToes = backRightLeg.addOrReplaceChild("backRightLegToes", CubeListBuilder.create().texOffs(0, 16).addBox(0.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.99F, -1.0F));

        PartDefinition backLeftLeg = backLegs.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(6, 12).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offset(2.0F, 0.0F, -2.0F));

        PartDefinition backLeftLegToes = backLeftLeg.addOrReplaceChild("backLeftLegToes", CubeListBuilder.create().texOffs(0, 15).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.99F, 0.0F));

        PartDefinition stomach = body.addOrReplaceChild("stomach", CubeListBuilder.create().texOffs(0, 7).addBox(-3.0F, -3.5F, -4.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 2.0F, 0.0F));

        PartDefinition shell = body.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, -2.5F));

        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 12).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.125F)), PartPose.offset(0.0F, 0.0F, -4.0F));

        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(10, 7).addBox(-1.0F, -0.75F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -3.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(10, 11).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, -1.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(entity, headYaw, headPitch, animationProgress);

        if (!entity.isHiding() && !entity.isInWater()) {
            this.animateWalk(RiverTurtleAnimations.RIVER_TURTLE_WALK, limbAngle, limbDistance, 3f, 2f);
        } else if (entity.isInWater()) {
            this.animateWalk(RiverTurtleAnimations.RIVER_TURTLE_SWIM, limbAngle, limbDistance, 3f, 2f);
        }

        ANIMATIONS.apply(entity, entity.getAnimationController(), animationProgress, this::animate);
    }

    @Override
    protected ModelPart getHeadPart() {
        return neck;
    }
}
