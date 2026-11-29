package net.minecraft.entity.ai.attributes;

public interface IAttribute
{
    String getAttributeUnlocalizedName();

    double clampValue(double amountD);

    double getDefaultValue();

    boolean getShouldWatch();

    IAttribute getIAttribute();
}
