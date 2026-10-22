package com.minecolonies.core.client.model.raiders;

import com.minecolonies.api.client.render.modeltype.AmazonModel;
import com.minecolonies.api.entity.mobs.amazons.AbstractEntityAmazonRaider;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/**
 * Amazon Chief model.
 */
public class ModelAmazonChief extends AmazonModel<AbstractEntityAmazonRaider>
{
    /**
     * Create an instance of it.
     */
    public ModelAmazonChief(final ModelPart part)
    {
        super(part);
        hat.visible = false;
    }

    public static LayerDefinition createMesh()
    {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
            .texOffs(32, 0).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, -5.0F, 0.0F));

        PartDefinition earLeft_r1 = head.addOrReplaceChild("earLeft_r1", CubeListBuilder.create().texOffs(24, 0).mirror().addBox(0.2426F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.8787F, -2.0F, -1.2101F, 0.0F, -1.0472F, 0.0F));

        PartDefinition earRight_r1 = head.addOrReplaceChild("earRight_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -2.0F, -1.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition HairExtension = head.addOrReplaceChild("HairExtension", CubeListBuilder.create().texOffs(54, 35).addBox(-4.0F, 1.4F, 3.0F, 8.0F, 8.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition Ponytail = head.addOrReplaceChild("Ponytail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -8.0F, 35.0F, 1.7017F, 0.0F, 0.0F));

        PartDefinition ponyTailTip_r1 = Ponytail.addOrReplaceChild("ponyTailTip_r1", CubeListBuilder.create().texOffs(88, 55).addBox(0.0F, 0.3067F, -2.376F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.5F, -30.0F, 4.8F, 0.2231F, 0.0F, 0.0F));

        PartDefinition ponytailBase_r1 = Ponytail.addOrReplaceChild("ponytailBase_r1", CubeListBuilder.create().texOffs(86, 48).addBox(0.0F, -0.2709F, -2.5443F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -33.0F, 2.0F, 0.5577F, 0.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(96, 3).addBox(-3.8822F, -0.1436F, -4.7627F, 9.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.6178F, -6.3564F, 0.2627F));

        hat.addOrReplaceChild("eagle1_r1", CubeListBuilder.create().texOffs(71, 2).addBox(-5.4042F, -1.0F, 0.4142F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0891F, 1.8614F, -8.927F, 0.0F, 0.7854F, 0.0F));

        hat.addOrReplaceChild("headDress3_r1", CubeListBuilder.create().texOffs(104, 30).addBox(-10.0F, 1.3024F, 2.9958F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1746F, 9.8564F, -3.0289F, 0.3927F, 0.0F, 1.5708F));

        hat.addOrReplaceChild("headDress2_r1", CubeListBuilder.create().texOffs(104, 30).addBox(5.0F, 1.3024F, 2.9958F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.939F, 9.8564F, -3.0289F, 0.3927F, 0.0F, -1.5708F));

        hat.addOrReplaceChild("headDress1_r1", CubeListBuilder.create().texOffs(90, 17).addBox(-4.5F, -0.1048F, 2.6605F, 9.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6178F, 0.9714F, -2.1806F, 0.3927F, 0.0F, 0.0F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 1.0F, -2.0F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(16, 34).addBox(-4.0F, 1.0F, -2.0F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -4.0F, 0.0F));

        body.addOrReplaceChild("breast", CubeListBuilder.create().texOffs(64, 49).addBox(-3.0F, 1.8938F, -5.716F, 8.0F, 3.0F, 3.0F, new CubeDeformation(-0.02F))
            .texOffs(64, 55).addBox(-3.0F, 1.8938F, -5.716F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-1.0F, 3.0F, 4.0F, -0.5236F, 0.0F, 0.0F));

        body.addOrReplaceChild("quiver", CubeListBuilder.create().texOffs(71, 20).addBox(-0.979F, -4.9528F, -1.25F, 3.0F, 14.0F, 0.0F, new CubeDeformation(0.05F))
            .texOffs(63, 19).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 14.0F, 1.0F, new CubeDeformation(0.1F))
            .texOffs(55, 19).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 14.0F, 1.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-4.9F, 2.0F, 4.0F, 0.0F, 0.0F, -0.6109F));

        partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(40, 34).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-5.0F, -1.0F, 0.0F));

        partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 52).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(48, 52).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(5.0F, -1.0F, 0.0F));

        partdefinition.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(0, 34).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-1.9F, 12.0F, 0.0F));

        partdefinition.addOrReplaceChild("leftLeg", CubeListBuilder.create().texOffs(16, 52).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(0, 52).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(1.9F, 12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    public void setRotationAngle(ModelPart modelRenderer, float x, float y, float z)
    {
        modelRenderer.xRot = x;
        modelRenderer.yRot = y;
        modelRenderer.zRot = z;
    }
}
