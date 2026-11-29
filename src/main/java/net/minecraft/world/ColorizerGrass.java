package net.minecraft.world;

public class ColorizerGrass
{
    private static int[] grassBuffer = new int[65536];

    public static void setGrassBiomeColorizer(int[] grassBiomeColorizer)
    {
        grassBuffer = grassBiomeColorizer;
    }

    public static int getGrassColor(double amountD, double amountD2)
    {
        amountD2 = amountD2 * amountD;
        int i = (int)((1.0D - amountD) * 255.0D);
        int j = (int)((1.0D - amountD2) * 255.0D);
        int k = j << 8 | i;
        return k > grassBuffer.length ? -65281 : grassBuffer[k];
    }
}
