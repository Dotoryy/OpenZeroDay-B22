package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorSimplex
{
    private static int[][] intValueArray = new int[][] {{1, 1, 0}, { -1, 1, 0}, {1, -1, 0}, { -1, -1, 0}, {1, 0, 1}, { -1, 0, 1}, {1, 0, -1}, { -1, 0, -1}, {0, 1, 1}, {0, -1, 1}, {0, 1, -1}, {0, -1, -1}};
    public static final double doubleValue = Math.sqrt(3.0D);
    private int[] intValueArray2;
    public double doubleValue2;
    public double doubleValue3;
    public double doubleValue4;
    private static final double doubleValue5 = 0.5D * (doubleValue - 1.0D);
    private static final double doubleValue6 = (3.0D - doubleValue) / 6.0D;

    public NoiseGeneratorSimplex()
    {
        this(new Random());
    }

    public NoiseGeneratorSimplex(Random random)
    {
        this.intValueArray2 = new int[512];
        this.doubleValue2 = random.nextDouble() * 256.0D;
        this.doubleValue3 = random.nextDouble() * 256.0D;
        this.doubleValue4 = random.nextDouble() * 256.0D;

        for (int i = 0; i < 256; this.intValueArray2[i] = i++)
        {
            ;
        }

        for (int l = 0; l < 256; ++l)
        {
            int j = random.nextInt(256 - l) + l;
            int k = this.intValueArray2[l];
            this.intValueArray2[l] = this.intValueArray2[j];
            this.intValueArray2[j] = k;
            this.intValueArray2[l + 256] = this.intValueArray2[l];
        }
    }

    private static int computeIntFromDouble(double amountD)
    {
        return amountD > 0.0D ? (int)amountD : (int)amountD - 1;
    }

    private static double computeDoubleFromIntArray(int[] valueArray, double amountD, double amountD2)
    {
        return (double)valueArray[0] * amountD + (double)valueArray[1] * amountD2;
    }

    public double computeDoubleFromDouble(double amountD, double amountD2)
    {
        double d3 = 0.5D * (doubleValue - 1.0D);
        double d4 = (amountD + amountD2) * d3;
        int i = computeIntFromDouble(amountD + d4);
        int j = computeIntFromDouble(amountD2 + d4);
        double d5 = (3.0D - doubleValue) / 6.0D;
        double d6 = (double)(i + j) * d5;
        double d7 = (double)i - d6;
        double d8 = (double)j - d6;
        double d9 = amountD - d7;
        double d10 = amountD2 - d8;
        int k;
        int l;

        if (d9 > d10)
        {
            k = 1;
            l = 0;
        }
        else
        {
            k = 0;
            l = 1;
        }

        double d11 = d9 - (double)k + d5;
        double d12 = d10 - (double)l + d5;
        double d13 = d9 - 1.0D + 2.0D * d5;
        double d14 = d10 - 1.0D + 2.0D * d5;
        int i1 = i & 255;
        int j1 = j & 255;
        int k1 = this.intValueArray2[i1 + this.intValueArray2[j1]] % 12;
        int l1 = this.intValueArray2[i1 + k + this.intValueArray2[j1 + l]] % 12;
        int i2 = this.intValueArray2[i1 + 1 + this.intValueArray2[j1 + 1]] % 12;
        double d15 = 0.5D - d9 * d9 - d10 * d10;
        double d0;

        if (d15 < 0.0D)
        {
            d0 = 0.0D;
        }
        else
        {
            d15 = d15 * d15;
            d0 = d15 * d15 * computeDoubleFromIntArray(intValueArray[k1], d9, d10);
        }

        double d16 = 0.5D - d11 * d11 - d12 * d12;
        double d1;

        if (d16 < 0.0D)
        {
            d1 = 0.0D;
        }
        else
        {
            d16 = d16 * d16;
            d1 = d16 * d16 * computeDoubleFromIntArray(intValueArray[l1], d11, d12);
        }

        double d17 = 0.5D - d13 * d13 - d14 * d14;
        double d2;

        if (d17 < 0.0D)
        {
            d2 = 0.0D;
        }
        else
        {
            d17 = d17 * d17;
            d2 = d17 * d17 * computeDoubleFromIntArray(intValueArray[i2], d13, d14);
        }

        return 70.0D * (d0 + d1 + d2);
    }

    public void processDoubleArray(double[] amountDArray, double amountD, double amountD2, int value, int value2, double posX, double posY, double posZ)
    {
        int i = 0;

        for (int j = 0; j < value2; ++j)
        {
            double d0 = (amountD2 + (double)j) * posY + this.doubleValue3;

            for (int k = 0; k < value; ++k)
            {
                double d1 = (amountD + (double)k) * posX + this.doubleValue2;
                double d5 = (d1 + d0) * doubleValue5;
                int l = computeIntFromDouble(d1 + d5);
                int i1 = computeIntFromDouble(d0 + d5);
                double d6 = (double)(l + i1) * doubleValue6;
                double d7 = (double)l - d6;
                double d8 = (double)i1 - d6;
                double d9 = d1 - d7;
                double d10 = d0 - d8;
                int j1;
                int k1;

                if (d9 > d10)
                {
                    j1 = 1;
                    k1 = 0;
                }
                else
                {
                    j1 = 0;
                    k1 = 1;
                }

                double d11 = d9 - (double)j1 + doubleValue6;
                double d12 = d10 - (double)k1 + doubleValue6;
                double d13 = d9 - 1.0D + 2.0D * doubleValue6;
                double d14 = d10 - 1.0D + 2.0D * doubleValue6;
                int l1 = l & 255;
                int i2 = i1 & 255;
                int j2 = this.intValueArray2[l1 + this.intValueArray2[i2]] % 12;
                int k2 = this.intValueArray2[l1 + j1 + this.intValueArray2[i2 + k1]] % 12;
                int l2 = this.intValueArray2[l1 + 1 + this.intValueArray2[i2 + 1]] % 12;
                double d15 = 0.5D - d9 * d9 - d10 * d10;
                double d2;

                if (d15 < 0.0D)
                {
                    d2 = 0.0D;
                }
                else
                {
                    d15 = d15 * d15;
                    d2 = d15 * d15 * computeDoubleFromIntArray(intValueArray[j2], d9, d10);
                }

                double d16 = 0.5D - d11 * d11 - d12 * d12;
                double d3;

                if (d16 < 0.0D)
                {
                    d3 = 0.0D;
                }
                else
                {
                    d16 = d16 * d16;
                    d3 = d16 * d16 * computeDoubleFromIntArray(intValueArray[k2], d11, d12);
                }

                double d17 = 0.5D - d13 * d13 - d14 * d14;
                double d4;

                if (d17 < 0.0D)
                {
                    d4 = 0.0D;
                }
                else
                {
                    d17 = d17 * d17;
                    d4 = d17 * d17 * computeDoubleFromIntArray(intValueArray[l2], d13, d14);
                }

                int i3 = i++;
                amountDArray[i3] += 70.0D * (d2 + d3 + d4) * posZ;
            }
        }
    }
}
