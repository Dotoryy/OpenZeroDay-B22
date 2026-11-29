package net.minecraft.world.gen.layer;

public class GenLayerEdge extends GenLayer
{
    private final GenLayerEdge.Mode mode;

    public GenLayerEdge(long timestampMs, GenLayer parent, GenLayerEdge.Mode mode)
    {
        super(timestampMs);
        this.parent = parent;
        this.mode = mode;
    }

    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight)
    {
        switch (this.mode)
        {
            case COOL_WARM:
            default:
                return this.getIntsCoolWarm(areaX, areaY, areaWidth, areaHeight);

            case HEAT_ICE:
                return this.getIntsHeatIce(areaX, areaY, areaWidth, areaHeight);

            case SPECIAL:
                return this.getIntsSpecial(areaX, areaY, areaWidth, areaHeight);
        }
    }

    private int[] getIntsCoolWarm(int value, int value2, int value3, int value4)
    {
        int i = value - 1;
        int j = value2 - 1;
        int k = 1 + value3 + 1;
        int l = 1 + value4 + 1;
        int[] aint = this.parent.getInts(i, j, k, l);
        int[] aint1 = IntCache.getIntCache(value3 * value4);

        for (int i1 = 0; i1 < value4; ++i1)
        {
            for (int j1 = 0; j1 < value3; ++j1)
            {
                this.initChunkSeed((long)(j1 + value), (long)(i1 + value2));
                int k1 = aint[j1 + 1 + (i1 + 1) * k];

                if (k1 == 1)
                {
                    int l1 = aint[j1 + 1 + (i1 + 1 - 1) * k];
                    int i2 = aint[j1 + 1 + 1 + (i1 + 1) * k];
                    int j2 = aint[j1 + 1 - 1 + (i1 + 1) * k];
                    int k2 = aint[j1 + 1 + (i1 + 1 + 1) * k];
                    boolean flag = l1 == 3 || i2 == 3 || j2 == 3 || k2 == 3;
                    boolean flag1 = l1 == 4 || i2 == 4 || j2 == 4 || k2 == 4;

                    if (flag || flag1)
                    {
                        k1 = 2;
                    }
                }

                aint1[j1 + i1 * value3] = k1;
            }
        }

        return aint1;
    }

    private int[] getIntsHeatIce(int value, int value2, int value3, int value4)
    {
        int i = value - 1;
        int j = value2 - 1;
        int k = 1 + value3 + 1;
        int l = 1 + value4 + 1;
        int[] aint = this.parent.getInts(i, j, k, l);
        int[] aint1 = IntCache.getIntCache(value3 * value4);

        for (int i1 = 0; i1 < value4; ++i1)
        {
            for (int j1 = 0; j1 < value3; ++j1)
            {
                int k1 = aint[j1 + 1 + (i1 + 1) * k];

                if (k1 == 4)
                {
                    int l1 = aint[j1 + 1 + (i1 + 1 - 1) * k];
                    int i2 = aint[j1 + 1 + 1 + (i1 + 1) * k];
                    int j2 = aint[j1 + 1 - 1 + (i1 + 1) * k];
                    int k2 = aint[j1 + 1 + (i1 + 1 + 1) * k];
                    boolean flag = l1 == 2 || i2 == 2 || j2 == 2 || k2 == 2;
                    boolean flag1 = l1 == 1 || i2 == 1 || j2 == 1 || k2 == 1;

                    if (flag1 || flag)
                    {
                        k1 = 3;
                    }
                }

                aint1[j1 + i1 * value3] = k1;
            }
        }

        return aint1;
    }

    private int[] getIntsSpecial(int value, int value2, int value3, int value4)
    {
        int[] aint = this.parent.getInts(value, value2, value3, value4);
        int[] aint1 = IntCache.getIntCache(value3 * value4);

        for (int i = 0; i < value4; ++i)
        {
            for (int j = 0; j < value3; ++j)
            {
                this.initChunkSeed((long)(j + value), (long)(i + value2));
                int k = aint[j + i * value3];

                if (k != 0 && this.nextInt(13) == 0)
                {
                    k |= 1 + this.nextInt(15) << 8 & 3840;
                }

                aint1[j + i * value3] = k;
            }
        }

        return aint1;
    }

    public static enum Mode
    {
        COOL_WARM,
        HEAT_ICE,
        SPECIAL;
    }
}
