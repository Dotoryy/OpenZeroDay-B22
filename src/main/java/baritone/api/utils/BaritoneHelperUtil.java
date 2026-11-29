package baritone.api.utils;
import baritone.api.pathing.goals.IGoal;


import baritone.api.utils.BetterBlockPos;

public final class BaritoneHelperUtil {
   public transient double coordVal;
   public transient int calculatedImplausibleField;
   public transient int count;
   public transient BaritoneHelperUtil baritoneHelperUtil;
   
   public transient int count2;
   public transient double coordVal2;
   public transient double coordVal3;
   public transient int count3;

   @Override
   public int hashCode() {
      return (int)BetterBlockPos.longHash(this.count, this.count3, this.count2);
   }

   public BaritoneHelperUtil(int count, int count3, int posZ, IGoal goal) {
      
      
      this.baritoneHelperUtil = null;
      this.coordVal2 = 1000000.0;
      
      this.coordVal3 = goal.resolveDistance(count, count3, posZ);
      BaritoneHelperUtil baritoneHelperUtil2 = this;
      if (Double.isNaN(this.coordVal3)) {
            throw new IllegalStateException(goal + " calculated implausible heuristic");
         }

         this.calculatedImplausibleField = -1;
         this.count = count;
         this.count3 = count3;
         baritoneHelperUtil2 = this;

      baritoneHelperUtil2.count2 = posZ;
   }

   public boolean isActive() {
      return this.calculatedImplausibleField != -1;
   }

   

   

   @Override
   public boolean equals(Object target) {
      
      BaritoneHelperUtil baritoneHelperUtil3 = (BaritoneHelperUtil)target;
      
      int count = this.count;
      if (this.count == baritoneHelperUtil3.count && this.count3 == baritoneHelperUtil3.count3 && this.count2 == baritoneHelperUtil3.count2) {
            return true;
         }

         count = 0;

      return (((count) & 1) != 0);
   }
}
