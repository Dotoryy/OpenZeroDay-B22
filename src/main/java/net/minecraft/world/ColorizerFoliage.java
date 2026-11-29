package net.minecraft.world;

public class ColorizerFoliage
{
    private static int[] foliageBuffer = new int[65536];

    public static void setFoliageBiomeColorizer(int[] foliageBiomeColorizer)
    {
        foliageBuffer = foliageBiomeColorizer;
    }

    public static int getFoliageColor(double amountD, double amountD2)
    {
        amountD2 = amountD2 * amountD;
        int i = (int)((1.0D - amountD) * 255.0D);
        int j = (int)((1.0D - amountD2) * 255.0D);
        return foliageBuffer[j << 8 | i];
    }

    public static int getFoliageColorPine()
    {
        return 6396257;
    }

    public static int getFoliageColorBirch()
    {
        return 8431445;
    }

    public static int getFoliageColorBasic()
    {
        return 4764952;
    }
}
