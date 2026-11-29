package baritone.api.utils;
import baritone.api.movement.BlockStateInterface;
import baritone.api.pathing.goals.IGoal;


import baritone.pathing.BaritoneCore;
import net.minecraft.util.BlockPos;

public abstract class BaritoneHelper implements BaritoneApi {
   @Override
   public BaritoneApi resolveBaritoneApi2(IGoal goal) {
      
      return this.resolveBaritoneHelper2(goal);
   }

   public BaritoneHelper resolveBaritoneHelper(Object target) {
      
      
      
      if (!BaritoneCore.getBaritoneSettings().cutoffAtLoadBoundary.value) {
         return this;
      }

      BlockStateInterface blockStateInterface = (BlockStateInterface)target;

      for (int idx = 0; idx < this.getList2().size(); idx++) {
         BlockPos pos = this.getList2().get(idx);
         if (!blockStateInterface.canAcceptIndex2(pos.getX(), pos.getZ())) {
            return new BaritoneHelperEntry(this, idx);
         }
      }

      return this;
   }

   @Override
   public BaritoneApi resolveBaritoneApi(Object target) {
      
      return this.resolveBaritoneHelper(target);
   }

   public BaritoneHelper resolveBaritoneHelper2(IGoal goal) {
      
      
      int value = BaritoneBaritoneSettingsUtil.getBaritoneSettings().pathCutoffMinimumLength.value;
      if (this.getIndex() < value) {
         return this;
      } else if (goal != null && !goal.canAcceptBlockPos(this.getBetterBlockPos2())) {
         double value2 = BaritoneBaritoneSettingsUtil.getBaritoneSettings().pathCutoffFactor.value;
         int value3 = (int)((this.getIndex() - value) * value2) + value - 1;
         return new BaritoneHelperEntry(this, value3);
      } else {
         return this;
      }
   }
}
