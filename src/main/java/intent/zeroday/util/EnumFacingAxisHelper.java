package intent.zeroday.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public final class EnumFacingAxisHelper implements EnumFacingAxisApi {
   private transient int count;
   private transient int count2;
   private transient int count3;

   public EnumFacingAxisHelper(int count2, int count, int count3) {
      this.count2 = count2;
      this.count = count;
      this.count3 = count3;
   }

   @Override
   public int getIndex2() {
      return this.count2;
   }

   @Override
   public int getIndex3() {
      return this.count;
   }

   @Override
   public IBlockState resolveBlockState(int posX, int posY, int posZ) {
      return Blocks.air.getDefaultState();
   }

   @Override
   public int getIndex() {
      return this.count3;
   }
}
