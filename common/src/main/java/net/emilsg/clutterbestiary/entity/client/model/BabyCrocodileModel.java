package net.emilsg.clutterbestiary.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.emilsg.clutterbestiary.animation_handling.animation_states.CrocodileEntityAnimationState;
import net.emilsg.clutterbestiary.entity.client.animation.AnimationBindings;
import net.emilsg.clutterbestiary.entity.client.animation.CrocodileEntityAnimations;
import net.emilsg.clutterbestiary.entity.client.model.parent.ParentTameableModel;
import net.emilsg.clutterbestiary.entity.custom.CrocodileEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyCrocodileModel<T extends CrocodileEntity> extends ParentTameableModel<T> {
    private static final AnimationBindings<CrocodileEntity, CrocodileEntityAnimationState> ANIMATIONS = new AnimationBindings<CrocodileEntity, CrocodileEntityAnimationState>()
            .bind(CrocodileEntityAnimationState.STAYING, CrocodileEntityAnimations.CROCODILE_STAY)
            .bind(CrocodileEntityAnimationState.OPENING_MOUTH, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_OPEN)
            .bind(CrocodileEntityAnimationState.MOUTH_WAITING, CrocodileEntityAnimations.CROCODILE_BITE_WAIT)
            .bind(CrocodileEntityAnimationState.SNAPPING_MOUTH_SHUT, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_SNAP_SHUT)
            .bind(CrocodileEntityAnimationState.ATTACKING_OPEN_MOUTH, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_OPEN, 4.0f)
            .bind(CrocodileEntityAnimationState.ATTACKING_SNAP_SHUT, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_SNAP_SHUT)
            .bind(CrocodileEntityAnimationState.EATING_OPEN_MOUTH, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_OPEN, 4.0f)
            .bind(CrocodileEntityAnimationState.EATING_SNAP_SHUT, CrocodileEntityAnimations.CROCODILE_BITE_MOUTH_SNAP_SHUT);
	private final ModelPart all;
	private final ModelPart frontLeftLeg;
	private final ModelPart frontLeftFoot;
	private final ModelPart frontRightLeg;
	private final ModelPart frontRightFoot;
	private final ModelPart bodyFront;
	private final ModelPart head;
	private final ModelPart upperJaw;
	private final ModelPart lowerJaw;
	private final ModelPart bodyMiddle;
	private final ModelPart bodyBack;
	private final ModelPart tailBase;
	private final ModelPart tailOne;
	private final ModelPart tailTwo;
	private final ModelPart tailThree;
	private final ModelPart backLeftLeg;
	private final ModelPart backLeftFoot;
	private final ModelPart backRightLeg;
	private final ModelPart backRightFoot;

    public BabyCrocodileModel(ModelPart root) {
        super(root);
        this.all = root.getChild("all");
        this.frontLeftLeg = this.all.getChild("frontLeftLeg");
		this.frontLeftFoot = this.frontLeftLeg.getChild("frontLeftFoot");
		this.frontRightLeg = this.all.getChild("frontRightLeg");
		this.frontRightFoot = this.frontRightLeg.getChild("frontRightFoot");
		this.bodyFront = this.all.getChild("bodyFront");
		this.head = this.bodyFront.getChild("head");
		this.upperJaw = this.head.getChild("upperJaw");
		this.lowerJaw = this.head.getChild("lowerJaw");
		this.bodyMiddle = this.all.getChild("bodyMiddle");
		this.bodyBack = this.all.getChild("bodyBack");
		this.tailBase = this.bodyBack.getChild("tailBase");
		this.tailOne = this.tailBase.getChild("tailOne");
		this.tailTwo = this.tailOne.getChild("tailTwo");
		this.tailThree = this.tailTwo.getChild("tailThree");
		this.backLeftLeg = this.all.getChild("backLeftLeg");
		this.backLeftFoot = this.backLeftLeg.getChild("backLeftFoot");
		this.backRightLeg = this.all.getChild("backRightLeg");
		this.backRightFoot = this.backRightLeg.getChild("backRightFoot");
	}

    public static LayerDefinition getTexturedModelData() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(-0.125F, 21.5F, 5.0F));

		PartDefinition frontLeftLeg = all.addOrReplaceChild("frontLeftLeg", CubeListBuilder.create().texOffs(14, 33).addBox(-0.5F, -0.5F, -4.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.625F, 1.0F, -9.0F));

		PartDefinition frontLeftFoot = frontLeftLeg.addOrReplaceChild("frontLeftFoot", CubeListBuilder.create().texOffs(0, 46).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 1.5F, -5.0F));

		PartDefinition frontRightLeg = all.addOrReplaceChild("frontRightLeg", CubeListBuilder.create().texOffs(0, 33).addBox(-1.5F, -0.5F, -4.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.375F, 1.0F, -9.0F));

		PartDefinition frontRightFoot = frontRightLeg.addOrReplaceChild("frontRightFoot", CubeListBuilder.create().texOffs(40, 44).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 1.5F, -5.0F));

		PartDefinition bodyFront = all.addOrReplaceChild("bodyFront", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -0.5F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(0, 40).addBox(-1.0F, -1.5F, -5.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(10, 40).addBox(1.0F, -1.5F, -5.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.125F, -2.0F, -7.0F));

		PartDefinition head = bodyFront.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 18).addBox(-1.5F, -1.0F, -5.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 1.5F, -5.0F));

		PartDefinition upperJaw = head.addOrReplaceChild("upperJaw", CubeListBuilder.create().texOffs(34, 7).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(34, 12).addBox(-1.5F, 1.1F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.05F))
				.texOffs(40, 47).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.05F))
				.texOffs(48, 5).addBox(-1.0F, 1.1F, -7.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.05F)), PartPose.offset(0.5F, 0.0F, -5.0F));

		PartDefinition lowerJaw = head.addOrReplaceChild("lowerJaw", CubeListBuilder.create().texOffs(28, 33).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(36, 0).addBox(-1.5F, -1.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(46, 17).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(48, 9).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 1.0F, -5.0F));

		PartDefinition bodyMiddle = all.addOrReplaceChild("bodyMiddle", CubeListBuilder.create().texOffs(0, 9).addBox(-2.5F, -1.5F, -6.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(28, 38).addBox(1.0F, -2.5F, -6.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(38, 38).addBox(-1.0F, -2.5F, -6.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.125F, -1.0F, -1.0F));

		PartDefinition bodyBack = all.addOrReplaceChild("bodyBack", CubeListBuilder.create().texOffs(20, 7).addBox(-2.0F, -1.5F, -2.5F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(12, 46).addBox(-1.0F, -2.5F, -2.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(48, 13).addBox(1.0F, -2.5F, -2.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.125F, -1.0F, 0.5F));

		PartDefinition tailBase = bodyBack.addOrReplaceChild("tailBase", CubeListBuilder.create().texOffs(36, 17).addBox(1.0F, -2.0F, 0.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(20, 44).addBox(-1.0F, -2.0F, 0.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(18, 18).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 0.5F));

		PartDefinition tailOne = tailBase.addOrReplaceChild("tailOne", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(42, 23).addBox(0.5F, -1.0F, -2.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(30, 44).addBox(-0.5F, -1.0F, -2.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 7.0F));

		PartDefinition tailTwo = tailOne.addOrReplaceChild("tailTwo", CubeListBuilder.create().texOffs(0, 26).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(42, 29).addBox(0.25F, -1.5F, 0.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 3.0F));

		PartDefinition tailThree = tailTwo.addOrReplaceChild("tailThree", CubeListBuilder.create().texOffs(20, 40).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 5.0F));

		PartDefinition backLeftLeg = all.addOrReplaceChild("backLeftLeg", CubeListBuilder.create().texOffs(14, 26).addBox(-0.5F, -0.5F, -1.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.625F, 1.0F, 0.0F));

		PartDefinition backLeftFoot = backLeftLeg.addOrReplaceChild("backLeftFoot", CubeListBuilder.create().texOffs(20, 14).addBox(-2.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 1.5F, 5.0F));

		PartDefinition backRightLeg = all.addOrReplaceChild("backRightLeg", CubeListBuilder.create().texOffs(28, 26).addBox(-1.5F, -0.5F, -1.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.375F, 1.0F, 0.0F));

		PartDefinition backRightFoot = backRightLeg.addOrReplaceChild("backRightFoot", CubeListBuilder.create().texOffs(42, 35).addBox(-1.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 1.5F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void setupAnim(CrocodileEntity crocodileEntity, float limbSwing, float limbSwingAmount, float animationProgress, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.setHeadAngles(crocodileEntity, netHeadYaw, headPitch, animationProgress);
        float tickDelta = Math.clamp(animationProgress - crocodileEntity.tickCount, 0.0f, 1.0f);
        float swimBlend = crocodileEntity.getSwimBlend(tickDelta);
        if (!crocodileEntity.isInWater() && !crocodileEntity.isBasking() && !crocodileEntity.isOrderedToSit()) {
            this.animateWalk(CrocodileEntityAnimations.CROCODILE_WALK, limbSwing, limbSwingAmount, 3.0f, 2.5f);
        }
        this.animate(crocodileEntity.swimAnimationState, CrocodileEntityAnimations.CROCODILE_SWIM, animationProgress, 1.0f);
        this.all.xRot += crocodileEntity.getSwimPitch(tickDelta) * swimBlend;

        this.animate(crocodileEntity.idleAnimationState, CrocodileEntityAnimations.CROCODILE_IDLE, animationProgress, 1.0f);
        ANIMATIONS.apply(crocodileEntity, crocodileEntity.getAnimationController(), animationProgress, this::animate);
    }

    @Override
    protected ModelPart getHeadPart() {
        return head;
    }

    @Override
    public float getBabyScale() {
        return 0.6F;
    }

    @Override
    public float getBabyYOffset() {
        return 1.0F;
    }
}
