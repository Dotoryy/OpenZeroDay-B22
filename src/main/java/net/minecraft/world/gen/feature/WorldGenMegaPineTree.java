package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaPineTree extends WorldGenHugeTrees
{
    private static final IBlockState iBlockState = Blocks.log.getDefaultState().withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.SPRUCE);
    private static final IBlockState iBlockState2 = Blocks.leaves.getDefaultState().withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE).withProperty(BlockLeaves.CHECK_DECAY, Boolean.valueOf(false));
    private static final IBlockState iBlockState3 = Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.PODZOL);
    private boolean useBaseHeight;

    public WorldGenMegaPineTree(boolean enabled, boolean useBaseHeight)
    {
        super(enabled, 13, 15, iBlockState, iBlockState2);
        this.useBaseHeight = useBaseHeight;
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
            this.processWorld5(worldIn, position.getX(), position.getZ(), position.getY() + i, 0, rand);

            for (int j = 0; j < i; ++j)
            {
                Block block = worldIn.getBlockState(position.up(j)).getBlock();

                if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves)
                {
                    this.setBlockAndNotifyAdequately(worldIn, position.up(j), this.woodMetadata);
                }

                if (j < i - 1)
                {
                    block = worldIn.getBlockState(position.add(1, j, 0)).getBlock();

                    if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves)
                    {
                        this.setBlockAndNotifyAdequately(worldIn, position.add(1, j, 0), this.woodMetadata);
                    }

                    block = worldIn.getBlockState(position.add(1, j, 1)).getBlock();

                    if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves)
                    {
                        this.setBlockAndNotifyAdequately(worldIn, position.add(1, j, 1), this.woodMetadata);
                    }

                    block = worldIn.getBlockState(position.add(0, j, 1)).getBlock();

                    if (block.getMaterial() == Material.air || block.getMaterial() == Material.leaves)
                    {
                        this.setBlockAndNotifyAdequately(worldIn, position.add(0, j, 1), this.woodMetadata);
                    }
                }
            }

            return true;
        }
    }

    private void processWorld5(World worldIn, int value, int value2, int value3, int value4, Random random)
    {
        int i = random.nextInt(5) + (this.useBaseHeight ? this.baseHeight : 3);
        int j = 0;

        for (int k = value3 - i; k <= value3; ++k)
        {
            int l = value3 - k;
            int i1 = value4 + MathHelper.floor_float((float)l / (float)i * 3.5F);
            this.processWorld3(worldIn, new BlockPos(value, k, value2), i1 + (l > 0 && i1 == j && (k & 1) == 0 ? 1 : 0));
            j = i1;
        }
    }

    public void processWorld(World worldIn, Random random, BlockPos blockPos)
    {
        this.processWorld6(worldIn, blockPos.west().north());
        this.processWorld6(worldIn, blockPos.east(2).north());
        this.processWorld6(worldIn, blockPos.west().south(2));
        this.processWorld6(worldIn, blockPos.east(2).south(2));

        for (int i = 0; i < 5; ++i)
        {
            int j = random.nextInt(64);
            int k = j % 8;
            int l = j / 8;

            if (k == 0 || k == 7 || l == 0 || l == 7)
            {
                this.processWorld6(worldIn, blockPos.add(-3 + k, 0, -3 + l));
            }
        }
    }

    private void processWorld6(World worldIn, BlockPos blockPos)
    {
        for (int i = -2; i <= 2; ++i)
        {
            for (int j = -2; j <= 2; ++j)
            {
                if (Math.abs(i) != 2 || Math.abs(j) != 2)
                {
                    this.processWorld7(worldIn, blockPos.add(i, 0, j));
                }
            }
        }
    }

    private void processWorld7(World worldIn, BlockPos blockPos)
    {
        for (int i = 2; i >= -3; --i)
        {
            BlockPos blockpos = blockPos.up(i);
            Block block = worldIn.getBlockState(blockpos).getBlock();

            if (block == Blocks.grass || block == Blocks.dirt)
            {
                this.setBlockAndNotifyAdequately(worldIn, blockpos, iBlockState3);
                break;
            }

            if (block.getMaterial() != Material.air && i < 0)
            {
                break;
            }
        }
    }
}
