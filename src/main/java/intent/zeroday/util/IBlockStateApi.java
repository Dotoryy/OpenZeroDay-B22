package intent.zeroday.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;

public interface IBlockStateApi {
   default IBlockState resolveBlockState2(BlockPos pos) {
      return this.resolveBlockState(pos.getX(), pos.getY(), pos.getZ());
   }

   IBlockState resolveBlockState(int posX, int posY, int posZ);
}
