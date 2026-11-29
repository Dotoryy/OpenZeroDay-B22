package net.minecraft.util;

public class MouseFilter
{
    private float floatValue;
    private float floatValue2;
    private float floatValue3;

    public float smooth(float amountF, float amountF2)
    {
        this.floatValue += amountF;
        amountF = (this.floatValue - this.floatValue2) * amountF2;
        this.floatValue3 += (amountF - this.floatValue3) * 0.5F;

        if (amountF > 0.0F && amountF > this.floatValue3 || amountF < 0.0F && amountF < this.floatValue3)
        {
            amountF = this.floatValue3;
        }

        this.floatValue2 += amountF;
        return amountF;
    }

    public void reset()
    {
        this.floatValue = 0.0F;
        this.floatValue2 = 0.0F;
        this.floatValue3 = 0.0F;
    }
}
