package baritone.api.movement;

import baritone.pathing.InputOverrideHandler;
import net.minecraft.util.MovementInput;

public final class BaritoneMovementInput extends MovementInput {
   private transient InputOverrideHandler inputOverrideHandler;

   @Override
   public void updatePlayerMoveState() {
      moveStrafe = 0.0F;
      
      moveForward = 0.0F;
      this.jump = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.JUMP);
      boolean enabled = this.enabledFlag = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.MOVE_FORWARD);
         if (enabled) {
            moveForward++;
         }

         boolean enabled2 = this.enabledFlag2 = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.MOVE_BACK);
         if (enabled2) {
            moveForward--;
         }

         boolean enabled3 = this.enabledFlag3 = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.MOVE_LEFT);
         if (enabled3) {
            moveStrafe++;
         }

         boolean enabled4 = this.enabledFlag4 = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.MOVE_RIGHT);
         if (enabled4) {
            moveStrafe--;
         }

         if (this.sneak = this.inputOverrideHandler.canAcceptBaritoneInput(BaritoneInput.SNEAK)) {
            moveStrafe = (float)(moveStrafe * (0.3));
            moveForward = (float)(moveForward * (0.3));
         }
   }

   public BaritoneMovementInput(InputOverrideHandler inputOverrideHandler) {
      this.inputOverrideHandler = inputOverrideHandler;
   }
}
