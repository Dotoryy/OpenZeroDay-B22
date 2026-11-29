package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.util.MathHelper;

public class ModelWither extends ModelBase
{
    private ModelRenderer[] modelRendererArray;
    private ModelRenderer[] modelRendererArray2;

    public ModelWither(float amountF)
    {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.modelRendererArray = new ModelRenderer[3];
        this.modelRendererArray[0] = new ModelRenderer(this, 0, 16);
        this.modelRendererArray[0].addBox(-10.0F, 3.9F, -0.5F, 20, 3, 3, amountF);
        this.modelRendererArray[1] = (new ModelRenderer(this)).setTextureSize(this.textureWidth, this.textureHeight);
        this.modelRendererArray[1].setRotationPoint(-2.0F, 6.9F, -0.5F);
        this.modelRendererArray[1].setTextureOffset(0, 22).addBox(0.0F, 0.0F, 0.0F, 3, 10, 3, amountF);
        this.modelRendererArray[1].setTextureOffset(24, 22).addBox(-4.0F, 1.5F, 0.5F, 11, 2, 2, amountF);
        this.modelRendererArray[1].setTextureOffset(24, 22).addBox(-4.0F, 4.0F, 0.5F, 11, 2, 2, amountF);
        this.modelRendererArray[1].setTextureOffset(24, 22).addBox(-4.0F, 6.5F, 0.5F, 11, 2, 2, amountF);
        this.modelRendererArray[2] = new ModelRenderer(this, 12, 22);
        this.modelRendererArray[2].addBox(0.0F, 0.0F, 0.0F, 3, 6, 3, amountF);
        this.modelRendererArray2 = new ModelRenderer[3];
        this.modelRendererArray2[0] = new ModelRenderer(this, 0, 0);
        this.modelRendererArray2[0].addBox(-4.0F, -4.0F, -4.0F, 8, 8, 8, amountF);
        this.modelRendererArray2[1] = new ModelRenderer(this, 32, 0);
        this.modelRendererArray2[1].addBox(-4.0F, -4.0F, -4.0F, 6, 6, 6, amountF);
        this.modelRendererArray2[1].rotationPointX = -8.0F;
        this.modelRendererArray2[1].rotationPointY = 4.0F;
        this.modelRendererArray2[2] = new ModelRenderer(this, 32, 0);
        this.modelRendererArray2[2].addBox(-4.0F, -4.0F, -4.0F, 6, 6, 6, amountF);
        this.modelRendererArray2[2].rotationPointX = 10.0F;
        this.modelRendererArray2[2].rotationPointY = 4.0F;
    }

    public void render(Entity entityIn, float left, float top, float right, float bottom, float amountF, float scale)
    {
        this.setRotationAngles(left, top, right, bottom, amountF, scale, entityIn);

        for (ModelRenderer modelrenderer : this.modelRendererArray2)
        {
            modelrenderer.render(scale);
        }

        for (ModelRenderer modelrenderer1 : this.modelRendererArray)
        {
            modelrenderer1.render(scale);
        }
    }

    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn)
    {
        float f = MathHelper.cos(ageInTicks * 0.1F);
        this.modelRendererArray[1].rotateAngleX = (0.065F + 0.05F * f) * (float)Math.PI;
        this.modelRendererArray[2].setRotationPoint(-2.0F, 6.9F + MathHelper.cos(this.modelRendererArray[1].rotateAngleX) * 10.0F, -0.5F + MathHelper.sin(this.modelRendererArray[1].rotateAngleX) * 10.0F);
        this.modelRendererArray[2].rotateAngleX = (0.265F + 0.1F * f) * (float)Math.PI;
        this.modelRendererArray2[0].rotateAngleY = netHeadYaw / (180F / (float)Math.PI);
        this.modelRendererArray2[0].rotateAngleX = headPitch / (180F / (float)Math.PI);
    }

    public void setLivingAnimations(EntityLivingBase entitylivingbaseIn, float amountF, float amountF2, float partialTickTime)
    {
        EntityWither entitywither = (EntityWither)entitylivingbaseIn;

        for (int i = 1; i < 3; ++i)
        {
            this.modelRendererArray2[i].rotateAngleY = (entitywither.computeFloatFromInt(i - 1) - entitylivingbaseIn.renderYawOffset) / (180F / (float)Math.PI);
            this.modelRendererArray2[i].rotateAngleX = entitywither.computeFloatFromInt2(i - 1) / (180F / (float)Math.PI);
        }
    }
}
