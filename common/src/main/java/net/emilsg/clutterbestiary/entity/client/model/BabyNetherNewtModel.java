package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.entity.client.animation.NetherNewtEntityAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.ParentTameableModel;
import net.emilsg.clutterbestiary.entity.custom.AbstractNetherNewtEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;


public class BabyNetherNewtModel<T extends AbstractNetherNewtEntity> extends ParentTameableModel<T> {

    private final ModelPart all;
    private final ModelPart body;
    private final ModelPart torso;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart beard;
    private final ModelPart frontMushroom;
    private final ModelPart middleRightMushroom;
    private final ModelPart middleLeftMushroom;
    private final ModelPart backLeftMushroom;
    private final ModelPart backRightMushroom;
    private final ModelPart upperLeftFrontLeg;
    private final ModelPart lowerLeftFrontLeg;
    private final ModelPart upperRightFrontLeg;
    private final ModelPart lowerRightFrontLeg;
    private final ModelPart upperLeftBackLeg;
    private final ModelPart lowerLeftBackLeg;
    private final ModelPart upperRightBackLeg;
    private final ModelPart lowerRightBackLeg;
    private final ModelPart tailOne;
    private final ModelPart tailTwo;
    private final ModelPart tailThree;
    private final ModelPart tailFour;

    public BabyNetherNewtModel(ModelPart root) {
        super(root);
        this.all = root.getChild("all");
        this.body = this.all.getChild("body");
        this.torso = this.body.getChild("torso");
        this.head = this.body.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.beard = this.jaw.getChild("beard");
        this.frontMushroom = this.body.getChild("frontMushroom");
        this.middleRightMushroom = this.body.getChild("middleRightMushroom");
        this.middleLeftMushroom = this.body.getChild("middleLeftMushroom");
        this.backLeftMushroom = this.body.getChild("backLeftMushroom");
        this.backRightMushroom = this.body.getChild("backRightMushroom");
        this.upperLeftFrontLeg = this.body.getChild("upperLeftFrontLeg");
        this.lowerLeftFrontLeg = this.upperLeftFrontLeg.getChild("lowerLeftFrontLeg");
        this.upperRightFrontLeg = this.body.getChild("upperRightFrontLeg");
        this.lowerRightFrontLeg = this.upperRightFrontLeg.getChild("lowerRightFrontLeg");
        this.upperLeftBackLeg = this.body.getChild("upperLeftBackLeg");
        this.lowerLeftBackLeg = this.upperLeftBackLeg.getChild("lowerLeftBackLeg");
        this.upperRightBackLeg = this.body.getChild("upperRightBackLeg");
        this.lowerRightBackLeg = this.upperRightBackLeg.getChild("lowerRightBackLeg");
        this.tailOne = this.body.getChild("tailOne");
        this.tailTwo = this.tailOne.getChild("tailTwo");
        this.tailThree = this.tailTwo.getChild("tailThree");
        this.tailFour = this.tailThree.getChild("tailFour");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 25.5F, 0.0F));

        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create().texOffs(14, 4).addBox(0.0F, -3.25F, -5.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.75F, 2.75F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 7).addBox(-1.5F, -1.5F, -3.5F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.125F))
                .texOffs(0, 0).addBox(-1.5F, -1.5F, -3.5F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.25F, -2.25F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(22, 17).addBox(-1.8F, -2.5F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F))
                .texOffs(22, 19).addBox(0.8F, -2.5F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F))
                .texOffs(14, 18).addBox(-1.0F, -2.0F, -3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 14).addBox(-2.0F, -2.975F, -4.5F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 0).addBox(-2.0F, -2.975F, -4.5F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.125F)), PartPose.offset(0.0F, -0.25F, -4.75F));

        PartDefinition Neck_r1 = head.addOrReplaceChild("Neck_r1", CubeListBuilder.create().texOffs(8, 18).addBox(0.0F, -0.5F, -0.25F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, -2.0F, 1.0908F, 0.0F, 0.0F));

        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(20, 14).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -2.0F));

        PartDefinition beard = jaw.addOrReplaceChild("beard", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -1.0F));

        PartDefinition frontMushroom = body.addOrReplaceChild("frontMushroom", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, -4.25F));

        PartDefinition middleRightMushroom = body.addOrReplaceChild("middleRightMushroom", CubeListBuilder.create(), PartPose.offset(-0.9F, -1.0F, -2.25F));

        PartDefinition middleLeftMushroom = body.addOrReplaceChild("middleLeftMushroom", CubeListBuilder.create(), PartPose.offset(0.9F, -1.0F, -2.25F));

        PartDefinition backLeftMushroom = body.addOrReplaceChild("backLeftMushroom", CubeListBuilder.create(), PartPose.offset(0.9F, -1.0F, -0.25F));

        PartDefinition backRightMushroom = body.addOrReplaceChild("backRightMushroom", CubeListBuilder.create(), PartPose.offset(-0.9F, -1.0F, 0.75F));

        PartDefinition upperLeftFrontLeg = body.addOrReplaceChild("upperLeftFrontLeg", CubeListBuilder.create().texOffs(18, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(1.0F, 0.5F, -4.75F, 0.0F, 0.0F, -0.2618F));

        PartDefinition lowerLeftFrontLeg = upperLeftFrontLeg.addOrReplaceChild("lowerLeftFrontLeg", CubeListBuilder.create().texOffs(0, 22).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition upperRightFrontLeg = body.addOrReplaceChild("upperRightFrontLeg", CubeListBuilder.create().texOffs(4, 22).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-1.0F, 0.5F, -4.75F, 0.0F, 0.0F, 0.2618F));

        PartDefinition lowerRightFrontLeg = upperRightFrontLeg.addOrReplaceChild("lowerRightFrontLeg", CubeListBuilder.create().texOffs(22, 4).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition upperLeftBackLeg = body.addOrReplaceChild("upperLeftBackLeg", CubeListBuilder.create().texOffs(22, 6).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(1.0F, 0.5F, -1.75F, 0.0F, 0.0F, -0.2618F));

        PartDefinition lowerLeftBackLeg = upperLeftBackLeg.addOrReplaceChild("lowerLeftBackLeg", CubeListBuilder.create().texOffs(22, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition upperRightBackLeg = body.addOrReplaceChild("upperRightBackLeg", CubeListBuilder.create().texOffs(22, 10).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F)), PartPose.offsetAndRotation(-1.0F, 0.5F, -1.75F, 0.0F, 0.0F, 0.2618F));

        PartDefinition lowerRightBackLeg = upperRightBackLeg.addOrReplaceChild("lowerRightBackLeg", CubeListBuilder.create().texOffs(22, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition tailOne = body.addOrReplaceChild("tailOne", CubeListBuilder.create().texOffs(12, 14).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.25F))
                .texOffs(22, 21).addBox(0.0F, -2.25F, 0.675F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.3F, -0.75F));

        PartDefinition tailTwo = tailOne.addOrReplaceChild("tailTwo", CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, -1.0F, -0.35F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 23).addBox(0.0F, -1.9F, 0.175F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.15F, 2.25F));

        PartDefinition tailThree = tailTwo.addOrReplaceChild("tailThree", CubeListBuilder.create().texOffs(14, 10).addBox(-1.0F, -1.0F, -0.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F))
                .texOffs(10, 23).addBox(0.0F, -1.7F, 0.175F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.15F, 1.35F));

        PartDefinition tailFour = tailThree.addOrReplaceChild("tailFour", CubeListBuilder.create().texOffs(14, 21).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.15F, 1.45F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(AbstractNetherNewtEntity newt, float limbSwing, float limbSwingAmount, float animationProgress, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(newt, netHeadYaw, headPitch, animationProgress);

        if (!newt.isOrderedToSit()) {
            this.animateWalk(NetherNewtEntityAnimations.NETHER_NEWT_WALK, limbSwing, limbSwingAmount, 1.5f, 2f);
            this.animate(newt.idleAnimationState, NetherNewtEntityAnimations.NETHER_NEWT_IDLE, animationProgress, 1f);

        } else {
            this.animate(newt.sittingAnimationState, NetherNewtEntityAnimations.BABY_NETHER_NEWT_SIT, animationProgress, 1.0f);
        }

        this.updateVisibleParts(newt);
    }

    @Override
    protected ModelPart getHeadPart() {
        return head;
    }

    private void updateVisibleParts(AbstractNetherNewtEntity netherNewtEntity) {
        int fungiCount = netherNewtEntity.getFungiCount();

        frontMushroom.visible = fungiCount >= 1;
        middleRightMushroom.visible = fungiCount >= 4;
        middleLeftMushroom.visible = fungiCount >= 2;
        backLeftMushroom.visible = fungiCount >= 5;
        backRightMushroom.visible = fungiCount >= 3;
    }
}
