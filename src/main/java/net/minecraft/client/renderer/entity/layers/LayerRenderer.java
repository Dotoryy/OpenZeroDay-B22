package net.minecraft.client.renderer.entity.layers;

import net.minecraft.entity.EntityLivingBase;

public interface LayerRenderer<E extends EntityLivingBase>
{
    void doRenderLayer(E entitylivingbaseIn, float amountF, float amountF2, float partialTicks, float amountF3, float amountF4, float amountF5, float scale);

    boolean shouldCombineTextures();
}
