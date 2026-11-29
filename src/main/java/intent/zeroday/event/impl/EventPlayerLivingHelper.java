package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventPlayerLivingHelper extends Event<EventPlayerLivingHelper> {
   public transient float factor;
   public transient float factor2;
   public transient boolean active;
   public transient double coordVal;

   public void setFactor2(float factor2) {
      this.factor2 = factor2;
   }

   public float getFactor2() {
      return this.factor2;
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   public float getFactor() {
      return this.factor;
   }

   public void setCoordVal(double coordVal) {
      this.coordVal = coordVal;
   }

   public void handleDistance(double coordVal, float factor, float factor2, boolean active) {
      this.factor = factor;
      this.factor2 = factor2;
      this.coordVal = coordVal;
      this.active = active;
   }

   public boolean isActive() {
      return this.active;
   }

   public void setFactor(float factor) {
      this.factor = factor;
   }

   public double getCoordVal() {
      return this.coordVal;
   }
}
