package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventMove extends Event<EventMove> {
   public transient double x;
   public transient double y;
   public transient double z;

   public EventMove(double posX, double posY, double posZ) {
      this.x = posX;
      this.y = posY;
      this.z = posZ;
   }
}
