package baritone.api.movement;

public enum MovementStatus {
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") UNREACHABLE(true),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") WAITING(false),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") FAILED(true),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") PREPPING(false),
   @com.google.gson.annotations.SerializedName("hrmikrlnmnhyj") CANCELED(true),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") SUCCESS(true),
   @com.google.gson.annotations.SerializedName("AMwtKG") RUNNING(false);

   private transient boolean active;

   static {
      String[] textArr = new String[]{"RUNNING", "PREPPING", "WAITING", "CANCELED", "SUCCESS", "FAILED", "UNREACHABLE"};
   }

   public final boolean isActive() {
      return this.active;
   }

   MovementStatus(boolean active) {
      this.active = active;
   }
}
