package baritone.api.movement;
import baritone.api.utils.PlayerRotation;


import java.util.Optional;

public final class MovementTarget {
   public transient PlayerRotation playerRotation;
   private transient boolean active;

   public MovementTarget(PlayerRotation playerRotation, boolean active) {
      this.playerRotation = playerRotation;
      this.active = active;
   }

   public boolean isActive() {
      return this.active;
   }

   public final Optional<PlayerRotation> getOptional() {
      return Optional.ofNullable(this.playerRotation);
   }

   public MovementTarget() {
      this(null, false);
   }
}
