package baritone.api.utils;
import baritone.api.event.AbstractGameListener;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.PathingCommandType;


import baritone.api.utils.BetterBlockPos;
import baritone.pathing.PathExecutor;
import baritone.pathing.PathingBehavior;
import baritone.pathing.BaritoneCore;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class BaritoneGuiClientHelper implements ISelectionManager {
   private transient GuiClientBlockUtil guiClientBlockUtil;
   private transient IBaritoneProcess baritoneProcess;
   private transient IBaritoneProcess baritoneProcess2;
   private transient List<IBaritoneProcess> entries;
   
   private transient BaritoneCore baritoneCore;
   private static int[] intValueArray;
   private transient HashSet<IBaritoneProcess> visitedSet;

   public boolean canAcceptGoal(IGoal goal) {
      PathExecutor pathExecutor = this.baritoneCore.getPathingBehavior().getPathExecutor();
      if (pathExecutor != null) {
         return goal.canAcceptBlockPos(pathExecutor.getBaritoneApi().getBetterBlockPos2()) ? false : !goal.toString().equals(pathExecutor.getBaritoneApi().getGuiClientBlockPos().toString());
      } else {
         return false;
      }
   }

   @Override
   public Optional<IBaritoneProcess> getOptional() {
      return Optional.ofNullable(this.baritoneProcess2);
   }

   public BaritoneGuiClientHelper(BaritoneCore baritoneCore) {
      this.baritoneCore = baritoneCore;
      this.visitedSet = new HashSet<>();
      this.entries = new ArrayList<>();
      baritoneCore.getGameEventHandler().updateGameEventNotifier(new AbstractGameListener(this));
   }

   public void updateState() {
      
      
      
      
      
      this.baritoneProcess = null;
      this.baritoneProcess2 = null;
      this.guiClientBlockUtil = null;
      this.entries.clear();

      for (IBaritoneProcess inactiveApi3 : this.visitedSet) {
         inactiveApi3.resetState();
         if (inactiveApi3.isActive2() && !inactiveApi3.isActive()) {
            throw new IllegalStateException(inactiveApi3.getString2());
         }
      }
   }

   public boolean canAcceptGoal2(IGoal goal) {
      PathExecutor pathExecutor = this.baritoneCore.getPathingBehavior().getPathExecutor();
      if (pathExecutor != null) {
         IGoal goal2 = pathExecutor.getBaritoneApi().getGuiClientBlockPos();
         BetterBlockPos pos = pathExecutor.getBaritoneApi().getBetterBlockPos2();
         if (goal2.canAcceptBlockPos(pos) && !goal.canAcceptBlockPos(pos)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public Optional<GuiClientBlockUtil> getOptional2() {
      return Optional.ofNullable(this.guiClientBlockUtil);
   }

   

   

   public static final void updateBaritoneGuiClientHelper(BaritoneGuiClientHelper baritoneGuiClientHelper) {
      
      
      baritoneGuiClientHelper.updateState2();
   }

   public GuiClientBlockUtil getGuiClientBlockUtil() {
      
      
      
      
      
      

      for (IBaritoneProcess inactiveApi4 : this.visitedSet) {
         if (inactiveApi4.isActive2()) {
            if (!this.entries.contains(inactiveApi4)) {
               this.entries.add(0, inactiveApi4);
            }
         } else {
            this.entries.remove(inactiveApi4);
         }
      }

      this.entries.sort(Comparator.comparingDouble((java.util.function.ToDoubleFunction<baritone.api.process.IBaritoneProcess>) IBaritoneProcess::getDistance).reversed());
      Iterator iter = this.entries.iterator();

      while (iter.hasNext()) {
         IBaritoneProcess inactiveApi5 = (IBaritoneProcess)iter.next();
         GuiClientBlockUtil guiClientBlockUtil2 = inactiveApi5.resolveGuiClientBlockUtil(
            Objects.equals(inactiveApi5, this.baritoneProcess) && this.baritoneCore.getPathingBehavior().isHasLinkedBlockingQueue(),
            this.baritoneCore.getPathingBehavior().isActive2()
         );
         if (guiClientBlockUtil2 == null) {
            if (inactiveApi5.isActive2()) {
               throw new IllegalStateException(inactiveApi5.getString2() + " actively returned null PathingCommand");
            }
         } else if (guiClientBlockUtil2.pathingCommandType != PathingCommandType.DEFER) {
            this.baritoneProcess2 = inactiveApi5;
            if (!inactiveApi5.isActive()) {
               iter.forEachRemaining((java.util.function.Consumer<baritone.api.process.IBaritoneProcess>) IBaritoneProcess::resetState);
            }

            return guiClientBlockUtil2;
         }
      }

      return null;
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[PathingCommandType.values().length];

      try {
         intValArr[PathingCommandType.CANCEL_AND_SET_GOAL.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[PathingCommandType.DEFER.ordinal()] = 6;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[PathingCommandType.REQUEST_PAUSE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         intValArr[PathingCommandType.REVALIDATE_GOAL_AND_PATH.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      try {
         intValArr[PathingCommandType.SET_GOAL_AND_PATH.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError6) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   @Override
   public void updateBaritoneProcess(IBaritoneProcess inactiveApi6) {
      inactiveApi6.resetState();
      this.visitedSet.add(inactiveApi6);
   }

   private void updateState2() {
      
      
      if (this.guiClientBlockUtil != null) {
         PathingBehavior pathingBehavior = this.baritoneCore.getPathingBehavior();
         switch (getIndexArray()[this.guiClientBlockUtil.pathingCommandType.ordinal()]) {
            case 4:
               if (BaritoneCore.getBaritoneSettings().cancelOnGoalInvalidation.value
                  && (this.guiClientBlockUtil.goal == null || this.canAcceptGoal2(this.guiClientBlockUtil.goal))) {
                  pathingBehavior.updateState4();
               }

               pathingBehavior.canAcceptGuiClientBlockUtil(this.guiClientBlockUtil);
               break;
            case 5:
               if (this.guiClientBlockUtil.goal == null
                  || this.canAcceptGoal(this.guiClientBlockUtil.goal)
                  || this.canAcceptGoal2(this.guiClientBlockUtil.goal)) {
                  pathingBehavior.updateState4();
               }

               pathingBehavior.canAcceptGuiClientBlockUtil(this.guiClientBlockUtil);
         }
      }
   }

   public void updateState3() {
      
      
      
      
      
      this.baritoneProcess = this.baritoneProcess2;
      this.baritoneProcess2 = null;
      PathingBehavior pathingBehavior = this.baritoneCore.getPathingBehavior();
      this.guiClientBlockUtil = this.getGuiClientBlockUtil();
      if (this.guiClientBlockUtil == null) {
         pathingBehavior.isActive3();
         pathingBehavior.setGoal((IGoal)null);
      } else {
         if (!Objects.equals(this.baritoneProcess2, this.baritoneProcess)
            && this.guiClientBlockUtil.pathingCommandType != PathingCommandType.REQUEST_PAUSE
            && this.baritoneProcess != null
            && !this.baritoneProcess.isActive()) {
            pathingBehavior.isActive3();
         }

         switch (getIndexArray()[this.guiClientBlockUtil.pathingCommandType.ordinal()]) {
            case 1:
               if (this.guiClientBlockUtil.goal != null) {
                  this.baritoneCore.getPathingBehavior().canAcceptGuiClientBlockUtil(this.guiClientBlockUtil);
               }
               break;
            case 2:
               pathingBehavior.resetState();
               break;
            case 3:
               pathingBehavior.setGoal(this.guiClientBlockUtil.goal);
               pathingBehavior.isActive3();
               break;
            case 4:
               if (!pathingBehavior.isActive4() && !pathingBehavior.getOptional().isPresent()) {
                  pathingBehavior.canAcceptGuiClientBlockUtil(this.guiClientBlockUtil);
               }
               break;
            case 5:
               if (!pathingBehavior.isActive4() && !pathingBehavior.getOptional().isPresent()) {
                  pathingBehavior.canAcceptGuiClientBlockUtil(this.guiClientBlockUtil);
               }
               break;
            default:
               throw new IllegalStateException();
         }
      }
   }
}
