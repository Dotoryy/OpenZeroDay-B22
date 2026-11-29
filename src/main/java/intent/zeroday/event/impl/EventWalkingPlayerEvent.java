package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventWalkingPlayerEvent extends Event<EventWalkingPlayerEvent> {
   public transient boolean active;
   public transient float factor;
   public transient float factor2;
   public transient double coordVal;

   public void handleDistance(double coordVal, float factor2, float factor, boolean active) {
      this.factor2 = factor2;
      this.factor = factor;
      this.coordVal = coordVal;
      this.active = active;
   }
}
