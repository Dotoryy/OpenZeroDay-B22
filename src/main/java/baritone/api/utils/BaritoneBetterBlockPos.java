package baritone.api.utils;
import baritone.api.movement.BaritoneApiHelper;
import baritone.api.movement.CalculationContext;
import baritone.api.pathing.goals.IGoal;


import baritone.api.utils.BetterBlockPos;
import baritone.pathing.Moves;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.MovementBase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public final class BaritoneBetterBlockPos extends BaritoneHelper {
   
   private transient List<BetterBlockPos> entries;
   private transient CalculationContext calculationContext;
   private transient IGoal goal;
   private transient BetterBlockPos betterBlockPos;
   private transient BetterBlockPos betterBlockPos2;
   private transient int count;
   private transient volatile boolean active;
   private transient List<BaritoneHelperUtil> entries2;
   private transient List<MovementBase> entries3;

   @Override
   public int getCount() {
      return this.count;
   }

   @Override
   public BetterBlockPos getBetterBlockPos2() {
      return this.betterBlockPos2;
   }

   private void updateMovementBase(MovementBase movementBase) {
      movementBase.updateCalculationContext(this.calculationContext);
   }

   

   @Override
   public IGoal getGuiClientBlockPos() {
      return this.goal;
   }

   @Override
   public BaritoneApi getBaritoneApi() {
      
      
      
      if (this.active) {
         throw new IllegalStateException();
      }

      this.active = true;
      boolean active = this.isActive();
      this.entries3.forEach((java.util.function.Consumer<baritone.pathing.MovementBase>) this::updateMovementBase);
      if (active) {
         BaritoneHelperEntry baritoneHelperEntry = new BaritoneHelperEntry(this, this.getList().size());
         if (baritoneHelperEntry.getList().size() != this.entries3.size()) {
            throw new IllegalStateException();
         } else {
            return baritoneHelperEntry;
         }
      } else {
         this.updateState();
         return this;
      }
   }

   public BaritoneBetterBlockPos(BaritoneHelperUtil baritoneHelperUtil2, BaritoneHelperUtil baritoneHelperUtil3, int count, IGoal goal, CalculationContext calculationContext) {
      this.betterBlockPos = new BetterBlockPos(baritoneHelperUtil2.count, baritoneHelperUtil2.count3, baritoneHelperUtil2.count2);
      this.betterBlockPos2 = new BetterBlockPos(baritoneHelperUtil3.count, baritoneHelperUtil3.count3, baritoneHelperUtil3.count2);
      this.count = count;
      this.entries = new ArrayList<>();
      this.entries3 = new ArrayList<>();
      this.entries2 = new ArrayList<>();
      this.goal = goal;
      this.calculationContext = calculationContext;
      this.updateBaritoneHelperUtil(baritoneHelperUtil3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean isActive() {
      
      
      
      byte byteData = ((byte) ((this.entries.isEmpty()) ? 1 : 0));
      byte byteData2;
      if (byteData != 0) {
            throw new IllegalStateException();
         }

         byteData2 = ((byte) ((this.entries3.isEmpty()) ? 1 : 0));

      byte byteData3 = byteData2;
      if (byteData3 == 0) {
            throw new IllegalStateException();
         }

         byteData2 = 0;

      int value = byteData2;
      if ((value >= this.entries.size() - 1)) {
         return false;
      }

      do {
         double amountD = this.entries2.get(value + 1).coordVal2 - this.entries2.get(value).coordVal2;
         MovementBase movementBase = this.resolveMovementBase(this.entries.get(value), this.entries.get(value + 1), amountD);
         if (movementBase == null) {
               return true;
            }

            this.entries3.add(movementBase);
      } while (++value < this.entries.size() - 1);

      return false;
   }

   @Override
   public List<BetterBlockPos> getList2() {
      return Collections.unmodifiableList(this.entries);
   }

   

   @Override
   public BetterBlockPos getBetterBlockPos() {
      return this.betterBlockPos;
   }

   private MovementBase resolveMovementBase(BetterBlockPos pos, BetterBlockPos pos2, double amountD) {
      
      
      
      Moves[] movesArray;
      int length = (movesArray = Moves.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Moves moves = movesArray[idx];
         MovementBase movementBase = moves.resolveMovementBase(this.calculationContext, pos);
         if (movementBase.getBetterBlockPos3().equals(pos2)) {
            movementBase.updateDistance(Math.min(movementBase.resolveDistance4(this.calculationContext), amountD));
            return movementBase;
         }
      }

      BaritoneHelperCore.a_.updateString("Movement became impossible during calculation " + pos + " " + pos2 + " " + pos2.subtract(pos));
      return null;
   }

   @Override
   public List<BaritoneApiHelper> getList() {
      if (!this.active) {
         throw new IllegalStateException();
      } else {
         return Collections.unmodifiableList(this.entries3);
      }
   }

   private void updateBaritoneHelperUtil(BaritoneHelperUtil baritoneHelperUtil4) {
      if (this.entries.isEmpty() && this.entries3.isEmpty()) {
         BaritoneHelperUtil baritoneHelperUtil5 = baritoneHelperUtil4;
         LinkedList list = new LinkedList();
         LinkedList list2 = new LinkedList();

         while (baritoneHelperUtil5 != null) {
            list2.addFirst(baritoneHelperUtil5);
            list.addFirst(new BetterBlockPos(baritoneHelperUtil5.count, baritoneHelperUtil5.count3, baritoneHelperUtil5.count2));
            baritoneHelperUtil5 = baritoneHelperUtil5.baritoneHelperUtil;
         }

         this.entries.addAll(list);
         this.entries2.addAll(list2);
      } else {
         throw new IllegalStateException();
      }
   }
}
