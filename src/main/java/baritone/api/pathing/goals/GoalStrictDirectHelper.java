package baritone.api.pathing.goals;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class GoalStrictDirectHelper implements IGoal {
   public transient int frontOffsetZ;
   public transient int frontOffsetX;
   public transient int posY;
   public transient int posX;
   public transient int posZ;

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      int value = (posX - this.posX) * this.frontOffsetX + (posZ - this.posZ) * this.frontOffsetZ;
      int value2 = Math.abs((posX - this.posX) * this.frontOffsetZ) + Math.abs((posZ - this.posZ) * this.frontOffsetX);
      int absDeltaY = Math.abs(posY - this.posY);
      double amountD = -value * 100;
      amountD += value2 * 1000;
      return amountD + absDeltaY * 1000;
   }

   public GoalStrictDirectHelper(BlockPos pos, EnumFacing enumFacing) {
      
      this.posX = pos.getX();
      this.posY = pos.getY();
      this.posZ = pos.getZ();
      
      this.frontOffsetX = enumFacing.getFrontOffsetX();
      this.frontOffsetZ = enumFacing.getFrontOffsetZ();
      int frontOffsetX = this.frontOffsetX;
      if (this.frontOffsetX != 0) {
            return;
         }

         frontOffsetX = this.frontOffsetZ;

      if (frontOffsetX == 0) {
         throw new IllegalArgumentException("" + enumFacing);
      }
   }

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      return false;
   }

   @Override
   public String toString() {
      return "GoalStrictDirection{x="
         + this.posX
         + ", y="
         + this.posY
         + ", z="
         + this.posZ
         + ", dx="
         + this.frontOffsetX
         + ", dz="
         + this.frontOffsetZ
         + "}";
   }
}
