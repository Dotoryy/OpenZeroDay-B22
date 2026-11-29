package baritone.api.movement;

import java.util.HashMap;
import java.util.Map;

public final class MovementState {
   private transient Map<BaritoneInput, Boolean> lookupMap;
   private transient MovementTarget movementTarget = new MovementTarget();
   private transient MovementStatus movementStatus;

   public MovementState resolveMovementState(MovementTarget movementTarget) {
      this.movementTarget = movementTarget;
      return this;
   }

   public MovementStatus getMovementStatus() {
      return this.movementStatus;
   }

   public MovementState resolveMovementState2(BaritoneInput baritoneInput, boolean enabled) {
      this.lookupMap.put(baritoneInput, enabled);
      return this;
   }

   public MovementTarget getMovementTarget() {
      return this.movementTarget;
   }

   public Map<BaritoneInput, Boolean> getLookupMap() {
      return this.lookupMap;
   }

   public MovementState() {
      this.lookupMap = new HashMap<>();
   }

   public MovementState resolveMovementState3(MovementStatus movementStatus) {
      this.movementStatus = movementStatus;
      return this;
   }
}
