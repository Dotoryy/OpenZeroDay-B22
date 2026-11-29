package net.minecraft.util;

public class Matrix4f extends org.lwjgl.util.vector.Matrix4f
{
    public Matrix4f(float[] amountFArray)
    {
        this.m00 = amountFArray[0];
        this.m01 = amountFArray[1];
        this.m02 = amountFArray[2];
        this.m03 = amountFArray[3];
        this.m10 = amountFArray[4];
        this.m11 = amountFArray[5];
        this.m12 = amountFArray[6];
        this.m13 = amountFArray[7];
        this.m20 = amountFArray[8];
        this.m21 = amountFArray[9];
        this.m22 = amountFArray[10];
        this.m23 = amountFArray[11];
        this.m30 = amountFArray[12];
        this.m31 = amountFArray[13];
        this.m32 = amountFArray[14];
        this.m33 = amountFArray[15];
    }

    public Matrix4f()
    {
        this.m00 = this.m01 = this.m02 = this.m03 = this.m10 = this.m11 = this.m12 = this.m13 = this.m20 = this.m21 = this.m22 = this.m23 = this.m30 = this.m31 = this.m32 = this.m33 = 0.0F;
    }
}
