package baritone.api.process;
import baritone.api.pathing.goals.IGoal;


public interface ICustomGoalProcess extends IBaritoneProcess {
   void updateGoal(IGoal goal);

   void resetState2();

   IGoal getGuiClientBlockPos();

   default void updateGoal2(IGoal goal) {
      this.updateGoal(goal);
      this.resetState2();
   }
}
