package baritone.api.event;

public interface ICancelableBaritoneEvent {
   void resetState();

   boolean isActive();
}
