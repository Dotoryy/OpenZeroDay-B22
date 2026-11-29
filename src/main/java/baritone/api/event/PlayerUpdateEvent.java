package baritone.api.event;

public final class PlayerUpdateEvent {
   private transient BaritoneEventState baritoneEventState;

   public PlayerUpdateEvent(BaritoneEventState baritoneEventState) {
      this.baritoneEventState = baritoneEventState;
   }

   public final BaritoneEventState getBaritoneEventState() {
      return this.baritoneEventState;
   }
}
