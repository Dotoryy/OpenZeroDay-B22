package net.minecraft.util;

public class Vec4b
{
    private byte byteVal;
    private byte byteVal2;
    private byte byteVal3;
    private byte byteVal4;

    public Vec4b(byte byteData, byte byteData2, byte byteData3, byte byteData4)
    {
        this.byteVal = byteData;
        this.byteVal2 = byteData2;
        this.byteVal3 = byteData3;
        this.byteVal4 = byteData4;
    }

    public Vec4b(Vec4b vec4b)
    {
        this.byteVal = vec4b.byteVal;
        this.byteVal2 = vec4b.byteVal2;
        this.byteVal3 = vec4b.byteVal3;
        this.byteVal4 = vec4b.byteVal4;
    }

    public byte getByteVal()
    {
        return this.byteVal;
    }

    public byte getByteVal2()
    {
        return this.byteVal2;
    }

    public byte getByteVal3()
    {
        return this.byteVal3;
    }

    public byte getByteVal4()
    {
        return this.byteVal4;
    }

    public boolean equals(Object p_equals_1_)
    {
        if (this == p_equals_1_)
        {
            return true;
        }
        else if (!(p_equals_1_ instanceof Vec4b))
        {
            return false;
        }
        else
        {
            Vec4b vec4b = (Vec4b)p_equals_1_;
            return this.byteVal != vec4b.byteVal ? false : (this.byteVal4 != vec4b.byteVal4 ? false : (this.byteVal2 != vec4b.byteVal2 ? false : this.byteVal3 == vec4b.byteVal3));
        }
    }

    public int hashCode()
    {
        int i = this.byteVal;
        i = 31 * i + this.byteVal2;
        i = 31 * i + this.byteVal3;
        i = 31 * i + this.byteVal4;
        return i;
    }
}
