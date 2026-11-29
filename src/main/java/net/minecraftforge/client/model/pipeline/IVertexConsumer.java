package net.minecraftforge.client.model.pipeline;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;

public interface IVertexConsumer
{
    VertexFormat getVertexFormat();

    void setQuadTint(int index);

    void setQuadOrientation(EnumFacing enumfacing);

    void setQuadColored();

    void put(int index1, float... afloatVal);
}
