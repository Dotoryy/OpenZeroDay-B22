package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaJungle extends WorldGenHugeTrees
{
    public WorldGenMegaJungle(boolean enabled, int value, int value2, IBlockState blockState, IBlockState blockState2)
    {
        super(enabled, value, value2, blockState, blockState2);
    }

    public boolean generate(World worldIn, Random rand, BlockPos position)
    {
        int i = this.computeIntFromRandom(rand);

        if (!this.checkWorld2(worldIn, rand, position, i))
        {
            return false;
        }
        else
        {
            this.processWorld6(worldIn, position.up(i), 2);

            for (int j = position.getY() + i - 2 - rand.nextInt(4); j > position.getY() + i / 2; j -= 2 + rand.nextInt(4))
            {
                float f = rand.nextFloat() * (float)Math.PI * 2.0F;
                int k = position.getX() + (int)(0.5F + MathHelper.cos(f) * 4.0F);
                int l = position.getZ() + (int)(0.5F + MathHelper.sin(f) * 4.0F);

                for (int i1 = 0; i1 < 5; ++i1)
                {
                    k = position.getX() + (int)(1.5F + MathHelper.cos(f) * (float)i1);
                    l = position.getZ() + (int)(1.5F + MathHelper.sin(f) * (float)i1);
                    this.setBlockAndNotifyAdequately(worldIn, new BlockPos(k, j - 3 + i1 / 2, l), this.woodMetadata);
                }

                int j2 = 1 + rand.nextInt(2);
                int j1 = j;

                for (int k1 = j - j2; k1 <= j1; ++k1)
                {
                    int l1 = k1 - j1;
                    this.processWorld4(worldIn, new BlockPos(k, k1, l), 1 - l1);
                }
            }

            for (int i2 = 0; i2 < i; ++i2)
            {
                BlockPos blockpos = position.up(i2);

                if (this.checkBlock(worldIn.getBlockState(blockpos).getBlock()))
                {
                    this.setBlockAndNotifyAdequately(worldIn, blockpos, this.woodMetadata);

                    if (i2 > 0)
                    {
                        this.processWorld5(worldIn, rand, blockpos.west(), BlockVine.EAST);
                        this.processWorld5(worldIn, rand, blockpos.north(), BlockVine.SOUTH);
                    }
                }

                if (i2 < i - 1)
                {
                    BlockPos blockpos1 = blockpos.east();

                    if (this.checkBlock(worldIn.getBlockState(blockpos1).getBlock()))
                    {
                        this.setBlockAndNotifyAdequately(worldIn, blockpos1, this.woodMetadata);

                        if (i2 > 0)
                        {
                            this.processWorld5(worldIn, rand, blockpos1.east(), BlockVine.WEST);
                            this.processWorld5(worldIn, rand, blockpos1.north(), BlockVine.SOUTH);
                        }
                    }

                    BlockPos blockpos2 = blockpos.south().east();

                    if (this.checkBlock(worldIn.getBlockState(blockpos2).getBlock()))
                    {
                        this.setBlockAndNotifyAdequately(worldIn, blockpos2, this.woodMetadata);

                        if (i2 > 0)
                        {
                            this.processWorld5(worldIn, rand, blockpos2.east(), BlockVine.WEST);
                            this.processWorld5(worldIn, rand, blockpos2.south(), BlockVine.NORTH);
                        }
                    }

                    BlockPos blockpos3 = blockpos.south();

                    if (this.checkBlock(worldIn.getBlockState(blockpos3).getBlock()))
                    {
                        this.setBlockAndNotifyAdequately(worldIn, blockpos3, this.woodMetadata);

                        if (i2 > 0)
                        {
                            this.processWorld5(worldIn, rand, blockpos3.west(), BlockVine.EAST);
                            this.processWorld5(worldIn, rand, blockpos3.south(), BlockVine.NORTH);
                        }
                    }
                }
            }

            return true;
        }
    }

    private void processWorld5(World world, Random random, BlockPos blockPos, PropertyBool propertyBool)
    {
        if (random.nextInt(3) > 0 && world.isAirBlock(blockPos))
        {
            this.setBlockAndNotifyAdequately(world, blockPos, Blocks.vine.getDefaultState().withProperty(propertyBool, Boolean.valueOf(true)));
        }
    }

    private void processWorld6(World worldIn, BlockPos blockPos, int value)
    {
        int i = 2;

        for (int j = -i; j <= 0; ++j)
        {
            this.processWorld3(worldIn, blockPos.up(j), value + 1 - j);
        }
    }
}
