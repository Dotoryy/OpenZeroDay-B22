package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelVillager extends ModelBase
{
    public ModelRenderer villagerHead;
    public ModelRenderer villagerBody;
    public ModelRenderer villagerArms;
    public ModelRenderer rightVillagerLeg;
    public ModelRenderer leftVillagerLeg;
    public ModelRenderer villagerNose;

    public ModelVillager(float amountF)
    {
        this(amountF, 0.0F, 64, 64);
    }

    public ModelVillager(float amountF, float amountF2, int value, int value2)
    {
        this.villagerHead = (new ModelRenderer(this)).setTextureSize(value, value2);
        this.villagerHead.setRotationPoint(0.0F, 0.0F + amountF2, 0.0F);
        this.villagerHead.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8, 10, 8, amountF);
        this.villagerNose = (new ModelRenderer(this)).setTextureSize(value, value2);
        this.villagerNose.setRotationPoint(0.0F, amountF2 - 2.0F, 0.0F);
        this.villagerNose.setTextureOffset(24, 0).addBox(-1.0F, -1.0F, -6.0F, 2, 4, 2, amountF);
        this.villagerHead.addChild(this.villagerNose);
        this.villagerBody = (new ModelRenderer(this)).setTextureSize(value, value2);
        this.villagerBody.setRotationPoint(0.0F, 0.0F + amountF2, 0.0F);
        this.villagerBody.setTextureOffset(16, 20).addBox(-4.0F, 0.0F, -3.0F, 8, 12, 6, amountF);
        this.villagerBody.setTextureOffset(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8, 18, 6, amountF + 0.5F);
        this.villagerArms = (new ModelRenderer(this)).setTextureSize(value, value2);
        this.villagerArms.setRotationPoint(0.0F, 0.0F + amountF2 + 2.0F, 0.0F);
        this.villagerArms.setTextureOffset(44, 22).addBox(-8.0F, -2.0F, -2.0F, 4, 8, 4, amountF);
        this.villagerArms.setTextureOffset(44, 22).addBox(4.0F, -2.0F, -2.0F, 4, 8, 4, amountF);
        this.villagerArms.setTextureOffset(40, 38).addBox(-4.0F, 2.0F, -2.0F, 8, 4, 4, amountF);
        this.rightVillagerLeg = (new ModelRenderer(this, 0, 22)).setTextureSize(value, value2);
        this.rightVillagerLeg.setRotationPoint(-2.0F, 12.0F + amountF2, 0.0F);
        this.rightVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, amountF);
        this.leftVillagerLeg = (new ModelRenderer(this, 0, 22)).setTextureSize(value, value2);
        this.leftVillagerLeg.mirror = true;
        this.leftVillagerLeg.setRotationPoint(2.0F, 12.0F + amountF2, 0.0F);
        this.leftVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, amountF);
    }

    public void render(Entity entityIn, float left, float top, float right, float bottom, float amountF, float scale)
    {
        this.setRotationAngles(left, top, right, bottom, amountF, scale, entityIn);
        this.villagerHead.render(scale);
        this.villagerBody.render(scale);
        this.rightVillagerLeg.render(scale);
        this.leftVillagerLeg.render(scale);
        this.villagerArms.render(scale);
    }

    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn)
    {
        this.villagerHead.rotateAngleY = netHeadYaw / (180F / (float)Math.PI);
        this.villagerHead.rotateAngleX = headPitch / (180F / (float)Math.PI);
        this.villagerArms.rotationPointY = 3.0F;
        this.villagerArms.rotationPointZ = -1.0F;
        this.villagerArms.rotateAngleX = -0.75F;
        this.rightVillagerLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
        this.leftVillagerLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
        this.rightVillagerLeg.rotateAngleY = 0.0F;
        this.leftVillagerLeg.rotateAngleY = 0.0F;
    }
}
