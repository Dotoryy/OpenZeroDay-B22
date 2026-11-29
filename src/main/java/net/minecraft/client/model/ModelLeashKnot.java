package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelLeashKnot extends ModelBase
{
    public ModelRenderer modelRenderer;

    public ModelLeashKnot()
    {
        this(0, 0, 32, 32);
    }

    public ModelLeashKnot(int value, int value2, int textureWidth, int textureHeight)
    {
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.modelRenderer = new ModelRenderer(this, value, value2);
        this.modelRenderer.addBox(-3.0F, -6.0F, -3.0F, 6, 8, 6, 0.0F);
        this.modelRenderer.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    public void render(Entity entityIn, float left, float top, float right, float bottom, float amountF, float scale)
    {
        this.setRotationAngles(left, top, right, bottom, amountF, scale, entityIn);
        this.modelRenderer.render(scale);
    }

    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn)
    {
        super.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
        this.modelRenderer.rotateAngleY = netHeadYaw / (180F / (float)Math.PI);
        this.modelRenderer.rotateAngleX = headPitch / (180F / (float)Math.PI);
    }
}
