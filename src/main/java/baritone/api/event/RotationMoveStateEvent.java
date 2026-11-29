package baritone.api.event;

public final class RotationMoveStateEvent {
   private transient RotationMovePhase rotationMovePhase;
   private transient float factor;

   public final void setFactor(float factor) {
      this.factor = factor;
   }

   public final float getFactor() {
      return this.factor;
   }

   public RotationMoveStateEvent(RotationMovePhase rotationMovePhase, float factor) {
      this.rotationMovePhase = rotationMovePhase;
      this.factor = factor;
   }

   public final RotationMovePhase getRotationMovePhase() {
      return this.rotationMovePhase;
   }
}
