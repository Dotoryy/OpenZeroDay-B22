package baritone.api.event;

public class CancelableBaritoneEvent implements ICancelableBaritoneEvent {
   private transient boolean active;

   @Override
   public final boolean isActive() {
      return this.active;
   }

   @Override
   public final void resetState() {
      this.active = true;
   }
}
