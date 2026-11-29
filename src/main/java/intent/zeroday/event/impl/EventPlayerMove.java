package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventPlayerMove extends Event<EventPlayerMove> {
   public transient double z;
   public transient double x;
   public transient double y;

   public void setY(double amountD) {
      this.y = amountD;
   }

   public double getZ() {
      return this.z;
   }

   public void setZ(double amountD) {
      this.z = amountD;
   }

   public EventPlayerMove(double posX, double posY, double posZ) {
      this.x = posX;
      this.y = posY;
      this.z = posZ;
   }

   public void setX(double amountD) {
      this.x = amountD;
   }

   public double getY() {
      return this.y;
   }

   public double getX() {
      return this.x;
   }
}
