package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenFlowers extends WorldGenerator
{
    private BlockFlower flower;
    private IBlockState iBlockState;

    public WorldGenFlowers(BlockFlower blockFlower, BlockFlower.EnumFlowerType enumFlowerType)
    {
        this.setGeneratedBlock(blockFlower, enumFlowerType);
    }

    public void setGeneratedBlock(BlockFlower flower, BlockFlower.EnumFlowerType enumFlowerType)
    {
        this.flower = flower;
        this.iBlockState = flower.getDefaultState().withProperty(flower.getTypeProperty(), enumFlowerType);
    }

    public boolean generate(World worldIn, Random rand, BlockPos position)
    {
        for (int i = 0; i < 64; ++i)
        {
            BlockPos blockpos = position.add(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));

            if (worldIn.isAirBlock(blockpos) && (!worldIn.provider.getHasNoSky() || blockpos.getY() < 255) && this.flower.canBlockStay(worldIn, blockpos, this.iBlockState))
            {
                worldIn.setBlockState(blockpos, this.iBlockState, 2);
            }
        }

        return true;
    }
}
