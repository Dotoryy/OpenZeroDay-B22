package baritone.api.movement;
import baritone.api.pathing.goals.IGoal;
import baritone.api.utils.BaritoneApi;


import java.util.Optional;

public interface IPathingBehavior extends IBehavior {
   default boolean isActive4() {
      return this.getBaritoneApiEntry2() != null;
   }

   Optional<? extends GuiClientBlockHelper> getOptional();

   boolean isActive();

   BaritoneApiEntry getBaritoneApiEntry();

   default Optional<BaritoneApi> getOptional2() {
      return Optional.ofNullable(this.getBaritoneApiEntry2()).map((java.util.function.Function<baritone.api.movement.BaritoneApiEntry, baritone.api.utils.BaritoneApi>) BaritoneApiEntry::getBaritoneApi);
   }

   BaritoneApiEntry getBaritoneApiEntry2();

   IGoal getGuiClientBlockPos();

   default Optional<Double> resolveOptional(boolean enabled) {
      int baritoneApi2;
      
      BaritoneApiEntry baritoneApiEntry = this.getBaritoneApiEntry2();
      
      if (baritoneApiEntry == null) {
         return Optional.empty();
      }

      label17: {
         int value = ((enabled) ? 1 : 0);
         if (((enabled) ? 1 : 0) != 0) {
               baritoneApi2 = baritoneApiEntry.getBaritoneApi2();
               break label17;
            }

            value = baritoneApiEntry.getBaritoneApi2();

         baritoneApi2 = value + 1;
      }

      int value2 = baritoneApi2;
      return Optional.of(baritoneApiEntry.getBaritoneApi().resolveDistance(value2));
   }

   void updateState2();

   default Optional<Double> getOptional3() {
      return this.resolveOptional(true);
   }
}
