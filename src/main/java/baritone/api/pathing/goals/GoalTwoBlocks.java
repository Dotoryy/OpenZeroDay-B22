package baritone.api.pathing.goals;

import baritone.pathing.GoalBlock;
import net.minecraft.util.BlockPos;

public class GoalTwoBlocks implements BlockPosApiEntry, IGoal {
   public transient int offsetPx;
   public transient int offsetPx2;
   public transient int offsetPx3;

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      int value = posX;
      if (posX == this.offsetPx3 && (posY == this.offsetPx2 || posY == this.offsetPx2 - 1) && posZ == this.offsetPx) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public GoalTwoBlocks(int offsetPx3, int offsetPx2, int offsetPx) {
      this.offsetPx3 = offsetPx3;
      this.offsetPx2 = offsetPx2;
      this.offsetPx = offsetPx;
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      int value = posX - this.offsetPx3;
      
      int value2 = posY - this.offsetPx2;
      
      int value3 = posZ - this.offsetPx;
      double amountD = value;
      int value4 = value2;
      value4 = value2 < 0 ? value2 + 1 : value2;

      return GoalBlock.transformDistance(amountD, value4, value3);
   }

   public GoalTwoBlocks(BlockPos pos) {
      this(pos.getX(), pos.getY(), pos.getZ());
   }

   @Override
   public BlockPos getBlockPos() {
      return new BlockPos(this.offsetPx3, this.offsetPx2, this.offsetPx);
   }

   @Override
   public String toString() {
      return "GoalTwoBlocks{x=" + this.offsetPx3 + ",y=" + this.offsetPx2 + ",z=" + this.offsetPx + "}";
   }
}
