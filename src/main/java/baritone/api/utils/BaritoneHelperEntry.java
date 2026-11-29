package baritone.api.utils;
import baritone.api.movement.BaritoneApiHelper;
import baritone.api.pathing.goals.IGoal;


import baritone.api.utils.BetterBlockPos;
import java.util.Collections;
import java.util.List;

public final class BaritoneHelperEntry extends BaritoneHelper {
   private transient int count;
   private transient IGoal goal;
   private transient List<BetterBlockPos> entries;
   private transient List<BaritoneApiHelper> entries2;

   @Override
   public IGoal getGuiClientBlockPos() {
      return this.goal;
   }

   public BaritoneHelperEntry(BaritoneApi baritoneApi, int value) {
      this(baritoneApi, 0, value);
      
      
   }

   public BaritoneHelperEntry(BaritoneApi baritoneApi2, int value, int value2) {
      super();
      
      
      this.entries = baritoneApi2.getList2().subList(value, value2 + 1);
      this.entries2 = baritoneApi2.getList().subList(value, value2);
      this.count = baritoneApi2.getCount();
      this.goal = baritoneApi2.getGuiClientBlockPos();
      this.updateState();
   }

   @Override
   public List<BaritoneApiHelper> getList() {
      return Collections.unmodifiableList(this.entries2);
   }

   @Override
   public int getCount() {
      return this.count;
   }

   @Override
   public List<BetterBlockPos> getList2() {
      return Collections.unmodifiableList(this.entries);
   }
}
