package baritone.api.pathing.goals;

import baritone.pathing.GoalBlock;
import net.minecraft.util.BlockPos;

public class GoalGetToBlock implements IGoal, BlockPosApiEntry {
   public transient int goalX;
   public transient int goalY;
   public transient int goalZ;

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      int value = posX - this.goalZ;
      
      int value2 = posY - this.goalY;
      int value3 = posZ - this.goalX;
         int absVal = Math.abs(value);
         int value4 = value2;
         int value5 = absVal;
         int value6 = value5 + Math.abs(value4 < 0 ? value2 + 1 : value2) + Math.abs(value3);
         return value6 <= 1;
   }

   public GoalGetToBlock(BlockPos pos) {
      this.goalZ = pos.getX();
      this.goalY = pos.getY();
      this.goalX = pos.getZ();
   }

   @Override
   public BlockPos getBlockPos() {
      return new BlockPos(this.goalZ, this.goalY, this.goalX);
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      
      int value = posX - this.goalZ;
      
      int value2 = posY - this.goalY;
      int value3 = posZ - this.goalX;
      double amountD = value;
      int value4 = value2;
      value4 = value2 < 0 ? value2 + 1 : value2;

      return GoalBlock.transformDistance(amountD, value4, value3);
   }

   @Override
   public String toString() {
      return "GoalGetToBlock{x=" + this.goalZ + ",y=" + this.goalY + ",z=" + this.goalX + "}";
   }
}
