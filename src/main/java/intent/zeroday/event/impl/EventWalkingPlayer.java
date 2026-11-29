package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import intent.zeroday.util.EventMotionBlockPos;

public final class EventWalkingPlayer extends Event<EventWalkingPlayer> {
   private transient EventMotionBlockPos eventMotionBlockPos;
   public transient float pitch;
   public transient boolean onGround;
   public transient float yaw;

   public void onMotionBlockPos(EventMotionBlockPos eventMotionBlockPos2) {
      this.eventMotionBlockPos = eventMotionBlockPos2;
   }

   public float getPitch() {
      return this.pitch;
   }

   public EventMotionBlockPos getEventMotionBlockPos() {
      return this.eventMotionBlockPos;
   }

   public void setPitch(float pitch) {
      this.pitch = pitch;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public float getYaw() {
      return this.yaw;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public EventWalkingPlayer(EventMotionBlockPos eventMotionBlockPos3, boolean onGround, float yaw, float pitch) {
      this.yaw = yaw;
      this.pitch = pitch;
      this.onGround = onGround;
      this.eventMotionBlockPos = eventMotionBlockPos3;
   }
}
