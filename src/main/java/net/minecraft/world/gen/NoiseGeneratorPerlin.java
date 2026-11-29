package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorPerlin extends NoiseGenerator
{
    private NoiseGeneratorSimplex[] noiseGeneratorSimplexArray;
    private int intValue;

    public NoiseGeneratorPerlin(Random random, int intValue)
    {
        this.intValue = intValue;
        this.noiseGeneratorSimplexArray = new NoiseGeneratorSimplex[intValue];

        for (int i = 0; i < intValue; ++i)
        {
            this.noiseGeneratorSimplexArray[i] = new NoiseGeneratorSimplex(random);
        }
    }

    public double computeDoubleFromDouble(double amountD, double amountD2)
    {
        double d0 = 0.0D;
        double d1 = 1.0D;

        for (int i = 0; i < this.intValue; ++i)
        {
            d0 += this.noiseGeneratorSimplexArray[i].computeDoubleFromDouble(amountD * d1, amountD2 * d1) / d1;
            d1 /= 2.0D;
        }

        return d0;
    }

    public double[] computeDoubleArrayFromDoubleArray(double[] amountDArray, double amountD, double amountD2, int value, int value2, double posX, double posY, double posZ)
    {
        return this.computeDoubleArrayFromDoubleArray2(amountDArray, amountD, amountD2, value, value2, posX, posY, posZ, 0.5D);
    }

    public double[] computeDoubleArrayFromDoubleArray2(double[] amountDArray, double amountD, double amountD2, int value, int value2, double amountD3, double amountD4, double amountD5, double amountD6)
    {
        if (amountDArray != null && amountDArray.length >= value * value2)
        {
            for (int i = 0; i < amountDArray.length; ++i)
            {
                amountDArray[i] = 0.0D;
            }
        }
        else
        {
            amountDArray = new double[value * value2];
        }

        double d1 = 1.0D;
        double d0 = 1.0D;

        for (int j = 0; j < this.intValue; ++j)
        {
            this.noiseGeneratorSimplexArray[j].processDoubleArray(amountDArray, amountD, amountD2, value, value2, amountD3 * d0 * d1, amountD4 * d0 * d1, 0.55D / d1);
            d0 *= amountD5;
            d1 *= amountD6;
        }

        return amountDArray;
    }
}
