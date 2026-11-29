package baritone.api.event;

public final class SprintStateEvent {
   private transient Boolean valueRef;

   public final void updateFlag(boolean valueRef) {
      this.valueRef = valueRef;
   }

   public final Boolean getValueRef() {
      return this.valueRef;
   }
}
