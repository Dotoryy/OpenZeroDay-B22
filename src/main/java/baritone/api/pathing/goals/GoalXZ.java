package baritone.api.pathing.goals;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import intent.zeroday.util.MathHelperExt;


import net.minecraft.util.Vec3;

public class GoalXZ implements IGoal {
   private transient int goalX;
   private transient int goalZ;
   private static double coordVal = Math.sqrt(2.0);

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      int value = posX;
      if (posX == this.goalX && posZ == this.goalZ) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public static final double transformDistance(double amountD, double amountD2) {
      double amountD3;
      double amountD4;
      label14: {
         
         double absVal = Math.abs(amountD);
         
         double absVal2 = Math.abs(amountD2);
         double amountD5 = absVal;
         double amountD6 = absVal2;
         if (absVal < absVal2) {
               amountD3 = absVal2 - absVal;
               amountD4 = absVal;
               break label14;
            }

            amountD5 = absVal;
            amountD6 = absVal2;

         amountD3 = amountD5 - amountD6;
         amountD4 = absVal2;
      }

      amountD4 *= coordVal;
      return (amountD4 + amountD3) * BaritoneBaritoneSettingsUtil.getBaritoneSettings().costHeuristic.value;
   }

   public static final GoalXZ resolveGoalXZ(Vec3 vec, float amountF, double amountD) {
      float radians = (float)Math.toRadians(amountF);
      double amountD2 = vec.xCoord - MathHelperExt.transformAngle6(radians) * amountD;
      double amountD3 = vec.zCoord + MathHelperExt.transformAngle(radians) * amountD;
      return new GoalXZ((int)amountD2, (int)amountD3);
   }

   public int getGoalX() {
      return this.goalX;
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      int value = posX - this.goalX;
      int value2 = posZ - this.goalZ;
      return transformDistance(value, value2);
   }

   public GoalXZ(int goalX, int goalZ) {
      this.goalX = goalX;
      this.goalZ = goalZ;
   }

   @Override
   public String toString() {
      return "GoalXZ{x=" + this.goalX + ",z=" + this.goalZ + "}";
   }

   public int getGoalZ() {
      return this.goalZ;
   }
}
