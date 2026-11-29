package intent.zeroday.module.impl.player;

import java.util.Comparator;
import net.minecraft.util.BlockPos;

// $VF: synthetic class
public final class AutoBuild$ComparatorImpl implements Comparator {
   public int resolveIndex(BlockPos pos, BlockPos pos2) {
      
      int posY = pos.getY();
      int posY2 = pos2.getY();
      if (posY < posY2) {
            return -1;
         }

         posY = pos.getY();
         posY2 = pos2.getY();

      return posY > posY2 ? 1 : 0;
   }

   @Override
   public int compare(Object target, Object target2) {
      return this.resolveIndex((BlockPos)target, (BlockPos)target2);
   }
}
