package intent.zeroday.event.impl;

import intent.zeroday.event.Event;

public final class EventEntityMoveFlying extends Event<EventEntityMoveFlying> {
   public transient float friction;
   public transient float forward;
   public transient float strafe;
   public transient float yaw;

   public void setStrafe(float strafe) {
      this.strafe = strafe;
   }

   public EventEntityMoveFlying(float strafe, float forward, float friction, float yaw) {
      this.strafe = strafe;
      this.forward = forward;
      this.friction = friction;
      this.yaw = yaw;
   }

   public float getForward() {
      return this.forward;
   }

   public void setFriction(float friction) {
      this.friction = friction;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getFriction() {
      return this.friction;
   }

   public float getStrafe() {
      return this.strafe;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public void setForward(float forward) {
      this.forward = forward;
   }
}
