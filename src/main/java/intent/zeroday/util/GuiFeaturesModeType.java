package intent.zeroday.util;

public enum GuiFeaturesModeType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") COMING("COMING"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") SPECIAL("SPECIAL"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") UPDATED("UPDATED"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") REMOVED("REMOVED"),
   @com.google.gson.annotations.SerializedName("AMwtKG") MOVED("MOVED"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") NEW_MODE("NEW");

   public transient String labelText;

   static {
      String[] textArr = new String[]{"COMING", "UPDATED", "SPECIAL", "NEW", "REMOVED", "MOVED", "NEW", "COMING", "UPDATED", "MOVED", "SPECIAL", "REMOVED"};
   }

   GuiFeaturesModeType(String labelText) {
      this.labelText = labelText;
   }
}
