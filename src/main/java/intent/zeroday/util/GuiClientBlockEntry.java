package intent.zeroday.util;
import baritone.api.movement.CalculationContext;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.PathingCommandType;


public final class GuiClientBlockEntry extends GuiClientBlockUtil {
   public transient CalculationContext calculationContext;

   public GuiClientBlockEntry(IGoal goal, PathingCommandType pathingCommandType, CalculationContext calculationContext) {
      super(goal, pathingCommandType);
      this.calculationContext = calculationContext;
   }
}
