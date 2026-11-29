package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import intent.zeroday.util.EventMotionBlockPos;

public final class EventMotion extends Event<EventMotion> {
   public transient double posY;
   public transient double posX;
   private transient boolean rotating;
   public transient double posZ;
   private transient EventMotionBlockPos eventMotionBlockPos;
   private transient boolean onGround;
   private transient float yaw;
   private transient float pitch;

   public float getYaw() {
      return this.yaw;
   }

   public void setPitch(float pitch) {
      this.pitch = pitch;
   }

   public void setRotating(boolean rotating) {
      this.rotating = rotating;
   }

   public void onMotionBlockPos(EventMotionBlockPos eventMotionBlockPos2) {
      this.eventMotionBlockPos = eventMotionBlockPos2;
   }

   public boolean isRotating() {
      return this.rotating;
   }

   public void setOnGround(boolean onGround) {
      this.onGround = onGround;
   }

   public void setPosY(double posY) {
      this.posY = posY;
   }

   public EventMotion(EventMotionBlockPos eventMotionBlockPos3, boolean onGround, float yaw, float pitch) {
      this.eventMotionBlockPos = eventMotionBlockPos3;
      this.posY = eventMotionBlockPos3.coordVal;
      this.onGround = onGround;
      this.yaw = yaw;
      this.pitch = pitch;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public double getPosY() {
      return this.posY;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public EventMotionBlockPos getEventMotionBlockPos() {
      return this.eventMotionBlockPos;
   }

   public float getPitch() {
      return this.pitch;
   }
}
