package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventClientTick extends Event<EventClientTick> {
   private transient int tickCount;

   public EventClientTick(int tickCount) {
      this.tickCount = tickCount;
   }

   public int getTickCount() {
      return this.tickCount;
   }
}
