package baritone.api.movement;

public interface IInputOverrideHandler extends IBehavior {
   void updateState2();

   void handleBaritoneInput(BaritoneInput baritoneInput, boolean enabled);

   boolean canAcceptBaritoneInput(BaritoneInput baritoneInput);
}
