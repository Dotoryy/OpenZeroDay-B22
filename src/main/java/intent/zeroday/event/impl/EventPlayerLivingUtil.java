package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventPlayerLivingUtil extends Event<EventPlayerLivingUtil> {
   public transient float factor;
   public transient double coordVal;
   public transient float factor2;

   public double getCoordVal() {
      return this.coordVal;
   }

   public float getFactor2() {
      return this.factor2;
   }

   public EventPlayerLivingUtil(float factor2, float factor) {
      this.factor2 = factor2;
      this.factor = factor;
   }

   public void setFactor(float factor) {
      this.factor = factor;
   }

   public float getFactor() {
      return this.factor;
   }

   public void setCoordVal(double coordVal) {
      this.coordVal = coordVal;
   }

   public void setFactor2(float factor2) {
      this.factor2 = factor2;
   }
}
