package baritone.api.pathing.goals;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;



public final class GoalAxis implements IGoal {
   private static double coordVal;
   

   static {
      coordVal = Math.sqrt(2.0) / (2.0);
   }

   @Override
   public String toString() {
      return "GoalAxis";
   }

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      int value = posY;
      if (posY == BaritoneBaritoneSettingsUtil.getBaritoneSettings().axisHeight.value && (posX == 0 || posZ == 0 || Math.abs(posX) == Math.abs(posZ))) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      int absVal = Math.abs(posX);
      int absVal2 = Math.abs(posZ);
      int minVal = Math.min(absVal, absVal2);
      int maxVal = Math.max(absVal, absVal2);
      int value = maxVal - minVal;
      double minVal2 = Math.min(absVal, Math.min(absVal2, value * coordVal));
      return minVal2 * BaritoneBaritoneSettingsUtil.getBaritoneSettings().costHeuristic.value
         + GoalYLevelHelper.resolveDistance2(BaritoneBaritoneSettingsUtil.getBaritoneSettings().axisHeight.value, posY);
   }

   
}
