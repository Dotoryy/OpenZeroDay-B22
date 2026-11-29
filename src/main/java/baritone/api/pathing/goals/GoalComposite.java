package baritone.api.pathing.goals;

import java.util.Arrays;

public final class GoalComposite implements IGoal {
   
   private transient IGoal[] goalArray;

   

   public IGoal[] getGuiClientBlockPosArray() {
      return this.goalArray;
   }

   

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public double resolveDistance(int posX, int posY, int posZ) {
      
      double amountD = (Double.MAX_VALUE) + 7.24523636E8;
      IGoal[] goalArray = this.goalArray;
      int length = this.goalArray.length;
      
      int value = 0;
      if ((value >= length)) {
         return amountD;
      }

      do {
         IGoal goal = goalArray[value];
         amountD = Math.min(amountD, goal.resolveDistance(posX, posY, posZ));
      } while (++value < length);

      return amountD;
   }

   @Override
   public String toString() {
      return "GoalComposite" + Arrays.toString(this.goalArray);
   }

   public GoalComposite(IGoal... goalArray) {
      this.goalArray = goalArray;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      boolean enabled;
      
      IGoal[] goalArray = this.goalArray;
      int length = this.goalArray.length;
      
      int value = 0;
      if ((value >= length)) {
         return false;
      }

      while (true) {
         IGoal goal = goalArray[value];
         enabled = goal.canAcceptIndex(posX, posY, posZ);
         

         if (enabled) {
            enabled = true;
            break;
         }

         if (++value >= length) {
            return false;
         }
      }

      return enabled;
   }
}
