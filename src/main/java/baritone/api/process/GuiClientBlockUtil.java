package baritone.api.process;
import baritone.api.pathing.goals.IGoal;


import java.util.Objects;

public class GuiClientBlockUtil {
   public transient IGoal goal;
   public transient PathingCommandType pathingCommandType;

   @Override
   public String toString() {
      return this.pathingCommandType + " " + this.goal;
   }

   public GuiClientBlockUtil(IGoal goal, PathingCommandType pathingCommandType) {
      Objects.requireNonNull(pathingCommandType);
      this.goal = goal;
      this.pathingCommandType = pathingCommandType;
   }
}
