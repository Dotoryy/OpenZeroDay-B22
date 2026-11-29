package baritone.api.utils;


public final class PlayerRotation {
   private transient float pitch;
   private transient float yaw;

   public static final float clampPitch(float amountF) {
      return Math.max(-90.0F, Math.min(90.0F, amountF));
   }

   public float getPitch() {
      return this.pitch;
   }

   public static final float normalizeYaw(float amountF) {
      float amountF2 = amountF % 360.0F;
      if (amountF2 < -180.0F) {
         amountF2 += 360.0F;
      }

      if (amountF2 > 180.0F) {
         amountF2 -= 360.0F;
      }

      return amountF2;
   }

   public float getYaw() {
      return this.yaw;
   }

   @Override
   public String toString() {
      return "Yaw: " + this.yaw + ", Pitch: " + this.pitch;
   }

   public boolean canAcceptPlayerRotation(PlayerRotation rotation) {
      
      float yawDiff = Math.abs(normalizeYaw(this.yaw) - normalizeYaw(rotation.yaw));
      
      double amountD;
      int value = (amountD = yawDiff - (0.01)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      if (value >= 0 && !(yawDiff > 359.99)) {
            return false;
         }

         value = 1;

      return (((value) & 1) != 0);
   }

   public PlayerRotation(float yaw, float pitch) {
      this.yaw = yaw;
      this.pitch = pitch;
   }

   public PlayerRotation withNormalizedYaw() {
      return new PlayerRotation(normalizeYaw(this.yaw), this.pitch);
   }

   public PlayerRotation clampAndNormalize() {
      return new PlayerRotation(normalizeYaw(this.yaw), clampPitch(this.pitch));
   }

   public PlayerRotation withClampedPitch() {
      return new PlayerRotation(this.yaw, clampPitch(this.pitch));
   }

   public PlayerRotation add(PlayerRotation rotation) {
      return new PlayerRotation(this.yaw + rotation.yaw, this.pitch + rotation.pitch);
   }

   public PlayerRotation subtract(PlayerRotation rotation) {
      return new PlayerRotation(this.yaw - rotation.yaw, this.pitch - rotation.pitch);
   }

   public boolean canAcceptPlayerRotation2(PlayerRotation rotation) {
      
      boolean enabled = this.canAcceptPlayerRotation(rotation);
      if (enabled && Math.abs(this.pitch - rotation.pitch) < 0.01) {
            return true;
         }

         enabled = false;

      return enabled;
   }
}
