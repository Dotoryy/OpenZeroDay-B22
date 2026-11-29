package baritone.api.movement;
import baritone.api.event.PathCalcResult;
import baritone.api.pathing.goals.IGoal;
import baritone.api.utils.BaritoneApi;


import java.util.Optional;

public interface GuiClientBlockHelper {
   Optional getOptional();

   PathCalcResult resolvePathCalcResult(long timestampMs, long timestampMs2);

   IGoal getGuiClientBlockPos();

   boolean isHasGuiClientBlockPos();

   Optional<BaritoneApi> getOptional2();
}
