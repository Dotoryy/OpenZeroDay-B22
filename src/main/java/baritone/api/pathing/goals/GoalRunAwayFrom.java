package baritone.api.pathing.goals;

import java.util.Arrays;
import net.minecraft.util.BlockPos;

public class GoalRunAwayFrom implements IGoal {
   private transient double coordVal;
   private transient BlockPos[] blockPosArray;
   private transient Integer integer;

   public GoalRunAwayFrom(double amountD, Integer integer2, BlockPos... posArr) {
      if (posArr.length == 0) {
         throw new IllegalArgumentException();
      }

      this.blockPosArray = posArr;
      this.coordVal = amountD * amountD;
      this.integer = integer2;
   }

   public GoalRunAwayFrom(double amountD, BlockPos... posArr2) {
      this(amountD, null, posArr2);
   }

   @Override
   public String toString() {
      return this.integer != null
         ? "GoalRunAwayFromMaintainY y=" + this.integer + ", " + Arrays.<BlockPos>asList(this.blockPosArray)
         : "GoalRunAwayFrom" + Arrays.<BlockPos>asList(this.blockPosArray);
   }

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      if (this.integer != null && this.integer != posY) {
         return false;
      }

      BlockPos[] posArr3 = this.blockPosArray;
      int length = this.blockPosArray.length;

      for (int idx = 0; idx < length; idx++) {
         BlockPos pos = posArr3[idx];
         int deltaX = posX - pos.getX();
         int deltaZ = posZ - pos.getZ();
         double amountD = deltaX * deltaX + deltaZ * deltaZ;
         if (amountD < this.coordVal) {
            return false;
         }
      }

      return true;
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      
      double amountD = (Double.MAX_VALUE) - 1.967933436E9;
      BlockPos[] posArr4 = this.blockPosArray;
      int length = this.blockPosArray.length;

      for (int idx = 0; idx < length; idx++) {
         BlockPos pos2 = posArr4[idx];
         double amountD2 = GoalXZ.transformDistance(pos2.getX() - posX, pos2.getZ() - posZ);
         if (amountD2 < amountD) {
            amountD = amountD2;
         }
      }

      amountD = -amountD;
      if (this.integer != null) {
         amountD = amountD * (0.6) + GoalYLevelHelper.resolveDistance2(this.integer, posY) * (1.5);
      }

      return amountD;
   }
}
