package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;

public class MapGenCavesHell extends MapGenBase
{
    protected void processLong(long timestampMs, int value, int value2, ChunkPrimer chunkPrimer, double posX, double posY, double posZ)
    {
        this.processLong2(timestampMs, value, value2, chunkPrimer, posX, posY, posZ, 1.0F + this.rand.nextFloat() * 6.0F, 0.0F, 0.0F, -1, -1, 0.5D);
    }

    protected void processLong2(long timestampMs, int value, int value2, ChunkPrimer chunkPrimer, double posX, double posY, double posZ, float amountF, float amountF2, float amountF3, int value3, int value4, double amountD)
    {
        double d0 = (double)(value * 16 + 8);
        double d1 = (double)(value2 * 16 + 8);
        float f = 0.0F;
        float f1 = 0.0F;
        Random random = new Random(timestampMs);

        if (value4 <= 0)
        {
            int i = this.range * 16 - 16;
            value4 = i - random.nextInt(i / 4);
        }

        boolean flag1 = false;

        if (value3 == -1)
        {
            value3 = value4 / 2;
            flag1 = true;
        }

        int j = random.nextInt(value4 / 2) + value4 / 4;

        for (boolean flag = random.nextInt(6) == 0; value3 < value4; ++value3)
        {
            double d2 = 1.5D + (double)(MathHelper.sin((float)value3 * (float)Math.PI / (float)value4) * amountF * 1.0F);
            double d3 = d2 * amountD;
            float f2 = MathHelper.cos(amountF3);
            float f3 = MathHelper.sin(amountF3);
            posX += (double)(MathHelper.cos(amountF2) * f2);
            posY += (double)f3;
            posZ += (double)(MathHelper.sin(amountF2) * f2);

            if (flag)
            {
                amountF3 = amountF3 * 0.92F;
            }
            else
            {
                amountF3 = amountF3 * 0.7F;
            }

            amountF3 = amountF3 + f1 * 0.1F;
            amountF2 += f * 0.1F;
            f1 = f1 * 0.9F;
            f = f * 0.75F;
            f1 = f1 + (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
            f = f + (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;

            if (!flag1 && value3 == j && amountF > 1.0F)
            {
                this.processLong2(random.nextLong(), value, value2, chunkPrimer, posX, posY, posZ, random.nextFloat() * 0.5F + 0.5F, amountF2 - ((float)Math.PI / 2F), amountF3 / 3.0F, value3, value4, 1.0D);
                this.processLong2(random.nextLong(), value, value2, chunkPrimer, posX, posY, posZ, random.nextFloat() * 0.5F + 0.5F, amountF2 + ((float)Math.PI / 2F), amountF3 / 3.0F, value3, value4, 1.0D);
                return;
            }

            if (flag1 || random.nextInt(4) != 0)
            {
                double d4 = posX - d0;
                double d5 = posZ - d1;
                double d6 = (double)(value4 - value3);
                double d7 = (double)(amountF + 2.0F + 16.0F);

                if (d4 * d4 + d5 * d5 - d6 * d6 > d7 * d7)
                {
                    return;
                }

                if (posX >= d0 - 16.0D - d2 * 2.0D && posZ >= d1 - 16.0D - d2 * 2.0D && posX <= d0 + 16.0D + d2 * 2.0D && posZ <= d1 + 16.0D + d2 * 2.0D)
                {
                    int j2 = MathHelper.floor_double(posX - d2) - value * 16 - 1;
                    int k = MathHelper.floor_double(posX + d2) - value * 16 + 1;
                    int k2 = MathHelper.floor_double(posY - d3) - 1;
                    int l = MathHelper.floor_double(posY + d3) + 1;
                    int l2 = MathHelper.floor_double(posZ - d2) - value2 * 16 - 1;
                    int i1 = MathHelper.floor_double(posZ + d2) - value2 * 16 + 1;

                    if (j2 < 0)
                    {
                        j2 = 0;
                    }

                    if (k > 16)
                    {
                        k = 16;
                    }

                    if (k2 < 1)
                    {
                        k2 = 1;
                    }

                    if (l > 120)
                    {
                        l = 120;
                    }

                    if (l2 < 0)
                    {
                        l2 = 0;
                    }

                    if (i1 > 16)
                    {
                        i1 = 16;
                    }

                    boolean flag2 = false;

                    for (int j1 = j2; !flag2 && j1 < k; ++j1)
                    {
                        for (int k1 = l2; !flag2 && k1 < i1; ++k1)
                        {
                            for (int l1 = l + 1; !flag2 && l1 >= k2 - 1; --l1)
                            {
                                if (l1 >= 0 && l1 < 128)
                                {
                                    IBlockState iblockstate = chunkPrimer.getBlockState(j1, l1, k1);

                                    if (iblockstate.getBlock() == Blocks.flowing_lava || iblockstate.getBlock() == Blocks.lava)
                                    {
                                        flag2 = true;
                                    }

                                    if (l1 != k2 - 1 && j1 != j2 && j1 != k - 1 && k1 != l2 && k1 != i1 - 1)
                                    {
                                        l1 = k2;
                                    }
                                }
                            }
                        }
                    }

                    if (!flag2)
                    {
                        for (int i3 = j2; i3 < k; ++i3)
                        {
                            double d10 = ((double)(i3 + value * 16) + 0.5D - posX) / d2;

                            for (int j3 = l2; j3 < i1; ++j3)
                            {
                                double d8 = ((double)(j3 + value2 * 16) + 0.5D - posZ) / d2;

                                for (int i2 = l; i2 > k2; --i2)
                                {
                                    double d9 = ((double)(i2 - 1) + 0.5D - posY) / d3;

                                    if (d9 > -0.7D && d10 * d10 + d9 * d9 + d8 * d8 < 1.0D)
                                    {
                                        IBlockState iblockstate1 = chunkPrimer.getBlockState(i3, i2, j3);

                                        if (iblockstate1.getBlock() == Blocks.netherrack || iblockstate1.getBlock() == Blocks.dirt || iblockstate1.getBlock() == Blocks.grass)
                                        {
                                            chunkPrimer.setBlockState(i3, i2, j3, Blocks.air.getDefaultState());
                                        }
                                    }
                                }
                            }
                        }

                        if (flag1)
                        {
                            break;
                        }
                    }
                }
            }
        }
    }

    protected void recursiveGenerate(World worldIn, int chunkX, int chunkZ, int value, int value2, ChunkPrimer chunkPrimerIn)
    {
        int i = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(10) + 1) + 1);

        if (this.rand.nextInt(5) != 0)
        {
            i = 0;
        }

        for (int j = 0; j < i; ++j)
        {
            double d0 = (double)(chunkX * 16 + this.rand.nextInt(16));
            double d1 = (double)this.rand.nextInt(128);
            double d2 = (double)(chunkZ * 16 + this.rand.nextInt(16));
            int k = 1;

            if (this.rand.nextInt(4) == 0)
            {
                this.processLong(this.rand.nextLong(), value, value2, chunkPrimerIn, d0, d1, d2);
                k += this.rand.nextInt(4);
            }

            for (int l = 0; l < k; ++l)
            {
                float f = this.rand.nextFloat() * (float)Math.PI * 2.0F;
                float f1 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float f2 = this.rand.nextFloat() * 2.0F + this.rand.nextFloat();
                this.processLong2(this.rand.nextLong(), value, value2, chunkPrimerIn, d0, d1, d2, f2 * 2.0F, f, f1, 0, 0, 0.5D);
            }
        }
    }
}
