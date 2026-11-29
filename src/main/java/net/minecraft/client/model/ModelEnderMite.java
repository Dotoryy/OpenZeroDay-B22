package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelEnderMite extends ModelBase
{
    private static final int[][] intValueArray = new int[][] {{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
    private static final int[][] intValueArray2 = new int[][] {{0, 0}, {0, 5}, {0, 14}, {0, 18}};
    private static final int intValue = intValueArray.length;
    private final ModelRenderer[] modelRendererArray;

    public ModelEnderMite()
    {
        this.modelRendererArray = new ModelRenderer[intValue];
        float f = -3.5F;

        for (int i = 0; i < this.modelRendererArray.length; ++i)
        {
            this.modelRendererArray[i] = new ModelRenderer(this, intValueArray2[i][0], intValueArray2[i][1]);
            this.modelRendererArray[i].addBox((float)intValueArray[i][0] * -0.5F, 0.0F, (float)intValueArray[i][2] * -0.5F, intValueArray[i][0], intValueArray[i][1], intValueArray[i][2]);
            this.modelRendererArray[i].setRotationPoint(0.0F, (float)(24 - intValueArray[i][1]), f);

            if (i < this.modelRendererArray.length - 1)
            {
                f += (float)(intValueArray[i][2] + intValueArray[i + 1][2]) * 0.5F;
            }
        }
    }

    public void render(Entity entityIn, float left, float top, float right, float bottom, float amountF, float scale)
    {
        this.setRotationAngles(left, top, right, bottom, amountF, scale, entityIn);

        for (int i = 0; i < this.modelRendererArray.length; ++i)
        {
            this.modelRendererArray[i].render(scale);
        }
    }

    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn)
    {
        for (int i = 0; i < this.modelRendererArray.length; ++i)
        {
            this.modelRendererArray[i].rotateAngleY = MathHelper.cos(ageInTicks * 0.9F + (float)i * 0.15F * (float)Math.PI) * (float)Math.PI * 0.01F * (float)(1 + Math.abs(i - 2));
            this.modelRendererArray[i].rotationPointX = MathHelper.sin(ageInTicks * 0.9F + (float)i * 0.15F * (float)Math.PI) * (float)Math.PI * 0.1F * (float)Math.abs(i - 2);
        }
    }
}
