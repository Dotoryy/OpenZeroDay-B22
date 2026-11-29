package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.BlockBush;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class GeneratorBushFeature extends WorldGenerator
{
    private BlockBush blockBush;

    public GeneratorBushFeature(BlockBush blockBush)
    {
        this.blockBush = blockBush;
    }

    public boolean generate(World worldIn, Random rand, BlockPos position)
    {
        for (int i = 0; i < 64; ++i)
        {
            BlockPos blockpos = position.add(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));

            if (worldIn.isAirBlock(blockpos) && (!worldIn.provider.getHasNoSky() || blockpos.getY() < 255) && this.blockBush.canBlockStay(worldIn, blockpos, this.blockBush.getDefaultState()))
            {
                worldIn.setBlockState(blockpos, this.blockBush.getDefaultState(), 2);
            }
        }

        return true;
    }
}
