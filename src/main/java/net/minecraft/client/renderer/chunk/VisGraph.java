package net.minecraft.client.renderer.chunk;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.Xray;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Queue;
import java.util.Set;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IntegerCache;

public class VisGraph
{
    private static final int intValue = (int)Math.pow(16.0D, 0.0D);
    private static final int intValue2 = (int)Math.pow(16.0D, 1.0D);
    private static final int intValue3 = (int)Math.pow(16.0D, 2.0D);
    private final BitSet bitSet = new BitSet(4096);
    private static final int[] intValueArray = new int[1352];
    private int intValue4 = 4096;

    public void applyBlockPos(BlockPos pos)
    {
        if (!Xray.hasGameSettings || !ZeroDayClient.computeObjectFromClass(Xray.class).cavesSetting.is("Xray") && !ZeroDayClient.computeObjectFromClass(Xray.class).cavesSetting.is("Caves"))
        {
            this.bitSet.set(getIndex(pos), true);
            --this.intValue4;
        }
    }

    private static int getIndex(BlockPos pos)
    {
        return getIndex(pos.getX() & 15, pos.getY() & 15, pos.getZ() & 15);
    }

    private static int getIndex(int x, int y, int z)
    {
        return x << 0 | y << 8 | z << 4;
    }

    public SetVisibility computeVisibility()
    {
        SetVisibility setvisibility = new SetVisibility();

        if (4096 - this.intValue4 < 256)
        {
            setvisibility.setAllVisible(true);
        }
        else if (this.intValue4 == 0)
        {
            setvisibility.setAllVisible(false);
        }
        else
        {
            for (int i : intValueArray)
            {
                if (!this.bitSet.get(i))
                {
                    setvisibility.setManyVisible(this.computeSetFromInt(i));
                }
            }
        }

        return setvisibility;
    }

    public Set<EnumFacing> computeSetFromBlockPos(BlockPos pos)
    {
        return this.computeSetFromInt(getIndex(pos));
    }

    private Set<EnumFacing> computeSetFromInt(int value)
    {
        Set<EnumFacing> set = EnumSet.<EnumFacing>noneOf(EnumFacing.class);
        Queue<Integer> queue = new ArrayDeque(384);
        queue.add(IntegerCache.getInteger(value));
        this.bitSet.set(value, true);

        while (!((Queue)queue).isEmpty())
        {
            int i = ((Integer)queue.poll()).intValue();
            this.processInt(i, set);

            for (EnumFacing enumfacing : EnumFacing.VALUES)
            {
                int j = this.computeIntFromInt(i, enumfacing);

                if (j >= 0 && !this.bitSet.get(j))
                {
                    this.bitSet.set(j, true);
                    queue.add(IntegerCache.getInteger(j));
                }
            }
        }

        return set;
    }

    private void processInt(int value, Set<EnumFacing> set)
    {
        int i = value >> 0 & 15;

        if (i == 0)
        {
            set.add(EnumFacing.WEST);
        }
        else if (i == 15)
        {
            set.add(EnumFacing.EAST);
        }

        int j = value >> 8 & 15;

        if (j == 0)
        {
            set.add(EnumFacing.DOWN);
        }
        else if (j == 15)
        {
            set.add(EnumFacing.UP);
        }

        int k = value >> 4 & 15;

        if (k == 0)
        {
            set.add(EnumFacing.NORTH);
        }
        else if (k == 15)
        {
            set.add(EnumFacing.SOUTH);
        }
    }

    private int computeIntFromInt(int value, EnumFacing facing)
    {
        switch (facing)
        {
            case DOWN:
                if ((value >> 8 & 15) == 0)
                {
                    return -1;
                }

                return value - intValue3;

            case UP:
                if ((value >> 8 & 15) == 15)
                {
                    return -1;
                }

                return value + intValue3;

            case NORTH:
                if ((value >> 4 & 15) == 0)
                {
                    return -1;
                }

                return value - intValue2;

            case SOUTH:
                if ((value >> 4 & 15) == 15)
                {
                    return -1;
                }

                return value + intValue2;

            case WEST:
                if ((value >> 0 & 15) == 0)
                {
                    return -1;
                }

                return value - intValue;

            case EAST:
                if ((value >> 0 & 15) == 15)
                {
                    return -1;
                }

                return value + intValue;

            default:
                return -1;
        }
    }

    static
    {
        int i = 0;
        int j = 15;
        int k = 0;

        for (int l = 0; l < 16; ++l)
        {
            for (int i1 = 0; i1 < 16; ++i1)
            {
                for (int j1 = 0; j1 < 16; ++j1)
                {
                    if (l == 0 || l == 15 || i1 == 0 || i1 == 15 || j1 == 0 || j1 == 15)
                    {
                        intValueArray[k++] = getIndex(l, i1, j1);
                    }
                }
            }
        }
    }
}
