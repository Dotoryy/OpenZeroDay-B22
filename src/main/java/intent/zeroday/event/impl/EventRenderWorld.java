package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventRenderWorld extends Event<EventRenderWorld> {
   public transient float partialTicks;

   public EventRenderWorld(float partialTicks) {
      this.partialTicks = partialTicks;
   }

   public float getPartialTicks() {
      return this.partialTicks;
   }
}
