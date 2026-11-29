package baritone.api.pathing.goals;
import baritone.api.movement.ActionCostValues;



public final class GoalYLevelHelper implements ActionCostValues, IGoal {
   public transient int count;
   

   

   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      
      int value = posY;
      if (posY == this.count) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public GoalYLevelHelper(int count) {
      this.count = count;
   }

   public static final double resolveDistance2(int value, int value2) {
      

      int value3 = value;
      int value4 = value2;
      if (value4 > value3) {
         return doubleValueArray[2] / (2.0) * (value2 - value);
      }

      int value5 = value;
      int value6 = value2;
      return value6 < value5 ? (value - value2) * coordVal14 : 0.0;
   }

   @Override
   public String toString() {
      return "GoalYLevel{y=" + this.count + "}";
   }

   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      return resolveDistance2(this.count, posY);
   }

   
}
