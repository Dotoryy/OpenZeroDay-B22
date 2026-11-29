package baritone.api.utils;
import baritone.api.movement.BaritoneApiHelper;
import baritone.api.pathing.goals.IGoal;


import baritone.api.utils.BetterBlockPos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

public final class BaritoneGuiClientBlock extends BaritoneHelper {
   private transient List<BetterBlockPos> entries;
   private transient int offsetPx;
   private transient IGoal goal;
   private transient List<BaritoneApiHelper> entries2;

   @Override
   public List<BetterBlockPos> getList2() {
      return Collections.unmodifiableList(this.entries);
   }

   private BaritoneGuiClientBlock(List list, List list2, int offsetPx, IGoal goal) {
      super();
      
      
      this.entries = list;
      this.entries2 = list2;
      this.offsetPx = offsetPx;
      this.goal = goal;
      this.updateState();
   }

   public static final Optional resolveOptional(BaritoneApi baritoneApi, BaritoneApi baritoneApi2, boolean enabled) {
      
      
      
      if (baritoneApi2 != null && baritoneApi != null) {
         if (!baritoneApi.getBetterBlockPos2().equals(baritoneApi2.getBetterBlockPos())) {
            return Optional.empty();
         }

         HashSet set = new HashSet<>(baritoneApi2.getList2());
         int value = -1;

         for (int idx = 0; idx < baritoneApi.getIndex() - 1; idx++) {
            if (set.contains(baritoneApi.getList2().get(idx))) {
               value = idx;
               break;
            }
         }

         if (value != -1) {
            if (!enabled) {
               return Optional.empty();
            }
         } else {
            value = baritoneApi.getIndex() - 1;
         }

         int value2 = baritoneApi2.getList2().indexOf(baritoneApi.getList2().get(value));
         if (!enabled && value2 != 0) {
            throw new IllegalStateException();
         }

         ArrayList list = new ArrayList();
         ArrayList list2 = new ArrayList();
         list.addAll(baritoneApi.getList2().subList(0, value + 1));
         list2.addAll(baritoneApi.getList().subList(0, value));
         list.addAll(baritoneApi2.getList2().subList(value2 + 1, baritoneApi2.getIndex()));
         list2.addAll(baritoneApi2.getList().subList(value2, baritoneApi2.getIndex() - 1));
         return Optional.of(new BaritoneGuiClientBlock(list, list2, baritoneApi.getCount() + baritoneApi2.getCount(), baritoneApi.getGuiClientBlockPos()));
      } else {
         return Optional.empty();
      }
   }

   @Override
   public int getIndex() {
      return this.entries.size();
   }

   @Override
   public IGoal getGuiClientBlockPos() {
      return this.goal;
   }

   @Override
   public int getCount() {
      return this.offsetPx;
   }

   @Override
   public List<BaritoneApiHelper> getList() {
      return Collections.unmodifiableList(this.entries2);
   }
}
