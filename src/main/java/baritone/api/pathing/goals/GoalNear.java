package baritone.api.pathing.goals;

import baritone.pathing.GoalBlock;
import net.minecraft.util.BlockPos;

public final class GoalNear implements IGoal, BlockPosApiEntry {
   private transient int goalX;
   private transient int goalY;
   private transient int goalZ;
   private transient int rangeSq;

   @Override
   public BlockPos getBlockPos() {
      return new BlockPos(this.rangeSq, this.goalZ, this.goalY);
   }

   @Override
   public String toString() {
      return "GoalNear{x=" + this.rangeSq + ", y=" + this.goalZ + ", z=" + this.goalY + ", rangeSq=" + this.goalX + "}";
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      int value = posX - this.rangeSq;
      int value2 = posY - this.goalZ;
      int value3 = posZ - this.goalY;
      return GoalBlock.transformDistance((double)value, value2, (double)value3);
   }

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      int value = posX - this.rangeSq;
      
      int value2 = posY - this.goalZ;
      int value3 = posZ - this.goalY;
      int value4 = value * value + value2 * value2 + value3 * value3;
      if (value4 <= this.goalX) {
            return true;
         }

         value4 = 0;

      return (((value4) & 1) != 0);
   }

   public GoalNear(BlockPos pos, int value) {
      this.rangeSq = pos.getX();
      this.goalZ = pos.getY();
      this.goalY = pos.getZ();
      this.goalX = value * value;
   }
}
