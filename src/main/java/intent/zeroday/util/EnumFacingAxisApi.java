package intent.zeroday.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing.Axis;

public interface EnumFacingAxisApi {
   final class SwitchHolder { public static int[] table; }

   default int resolveIndex(Axis axis) {
      
      int value = getIndexArray()[axis.ordinal()];
      switch (value) {
            case 1:
               value = this.getIndex2();
               break;
            case 2:
               return this.getIndex3();
            case 3:
               return this.getIndex();
            default:
               throw new UnsupportedOperationException("" + axis);
         }

      return value;
   }

   int getIndex2();

   IBlockState resolveBlockState(int posX, int posY, int posZ);

   int getIndex3();

   static int[] getIndexArray() {
      if (SwitchHolder.table != null) {
         return SwitchHolder.table;
      }
      
      

      int[] intValArr = new int[Axis.values().length];

      try {
         intValArr[Axis.X.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[Axis.Y.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[Axis.Z.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      SwitchHolder.table = intValArr;
      return intValArr;
   }

   int getIndex();

   default boolean canAcceptIndex2(int posX, int posY, int posZ) {
      
      int value = posX;
      if (posX >= 0 && posX < this.getIndex2() && posY >= 0 && posY < this.getIndex3() && posZ >= 0 && posZ < this.getIndex()) {
            return true;
         }

         value = 0;

      return value != 0;
   }
}
