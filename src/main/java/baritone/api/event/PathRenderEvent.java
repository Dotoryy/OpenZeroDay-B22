package baritone.api.event;

public final class PathRenderEvent {
   private transient float factor;

   public PathRenderEvent(float factor) {
      this.factor = factor;
   }

   public final float getFactor() {
      return this.factor;
   }
}
