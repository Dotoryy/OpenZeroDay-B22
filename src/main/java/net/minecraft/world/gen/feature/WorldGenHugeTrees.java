package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class WorldGenHugeTrees extends WorldGenAbstractTree
{
    protected final int baseHeight;
    protected final IBlockState woodMetadata;
    protected final IBlockState leavesMetadata;
    protected int extraRandomHeight;

    public WorldGenHugeTrees(boolean enabled, int baseHeight, int extraRandomHeight, IBlockState woodMetadata, IBlockState leavesMetadata)
    {
        super(enabled);
        this.baseHeight = baseHeight;
        this.extraRandomHeight = extraRandomHeight;
        this.woodMetadata = woodMetadata;
        this.leavesMetadata = leavesMetadata;
    }

    protected int computeIntFromRandom(Random random)
    {
        int i = random.nextInt(3) + this.baseHeight;

        if (this.extraRandomHeight > 1)
        {
            i += random.nextInt(this.extraRandomHeight);
        }

        return i;
    }

    private boolean checkWorld(World worldIn, BlockPos blockPos, int value)
    {
        boolean flag = true;

        if (blockPos.getY() >= 1 && blockPos.getY() + value + 1 <= 256)
        {
            for (int i = 0; i <= 1 + value; ++i)
            {
                int j = 2;

                if (i == 0)
                {
                    j = 1;
                }
                else if (i >= 1 + value - 2)
                {
                    j = 2;
                }

                for (int k = -j; k <= j && flag; ++k)
                {
                    for (int l = -j; l <= j && flag; ++l)
                    {
                        if (blockPos.getY() + i < 0 || blockPos.getY() + i >= 256 || !this.checkBlock(worldIn.getBlockState(blockPos.add(k, i, l)).getBlock()))
                        {
                            flag = false;
                        }
                    }
                }
            }

            return flag;
        }
        else
        {
            return false;
        }
    }

    private boolean checkBlockPos(BlockPos blockPos, World worldIn)
    {
        BlockPos blockpos = blockPos.down();
        Block block = worldIn.getBlockState(blockpos).getBlock();

        if ((block == Blocks.grass || block == Blocks.dirt) && blockPos.getY() >= 2)
        {
            this.processWorld2(worldIn, blockpos);
            this.processWorld2(worldIn, blockpos.east());
            this.processWorld2(worldIn, blockpos.south());
            this.processWorld2(worldIn, blockpos.south().east());
            return true;
        }
        else
        {
            return false;
        }
    }

    protected boolean checkWorld2(World worldIn, Random random, BlockPos blockPos, int value)
    {
        return this.checkWorld(worldIn, blockPos, value) && this.checkBlockPos(blockPos, worldIn);
    }

    protected void processWorld3(World worldIn, BlockPos blockPos, int value)
    {
        int i = value * value;

        for (int j = -value; j <= value + 1; ++j)
        {
            for (int k = -value; k <= value + 1; ++k)
            {
                int l = j - 1;
                int i1 = k - 1;

                if (j * j + k * k <= i || l * l + i1 * i1 <= i || j * j + i1 * i1 <= i || l * l + k * k <= i)
                {
                    BlockPos blockpos = blockPos.add(j, 0, k);
                    Material material = worldIn.getBlockState(blockpos).getBlock().getMaterial();

                    if (material == Material.air || material == Material.leaves)
                    {
                        this.setBlockAndNotifyAdequately(worldIn, blockpos, this.leavesMetadata);
                    }
                }
            }
        }
    }

    protected void processWorld4(World worldIn, BlockPos blockPos, int value)
    {
        int i = value * value;

        for (int j = -value; j <= value; ++j)
        {
            for (int k = -value; k <= value; ++k)
            {
                if (j * j + k * k <= i)
                {
                    BlockPos blockpos = blockPos.add(j, 0, k);
                    Material material = worldIn.getBlockState(blockpos).getBlock().getMaterial();

                    if (material == Material.air || material == Material.leaves)
                    {
                        this.setBlockAndNotifyAdequately(worldIn, blockpos, this.leavesMetadata);
                    }
                }
            }
        }
    }
}
