package baritone.api.movement;

public enum BaritoneInput {
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") CLICK_LEFT,
   @com.google.gson.annotations.SerializedName("AMwtKG") MOVE_LEFT,
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO2") SNEAK,
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") MOVE_RIGHT,
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO25134669") SPRINT,
   @com.google.gson.annotations.SerializedName("hrmikrlnmnhyj") JUMP,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") MOVE_BACK,
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") CLICK_RIGHT,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") MOVE_FORWARD;

   static {
      String[] textArr = new String[]{"MOVE_RIGHT", "CLICK_RIGHT", "SPRINT", "JUMP", "MOVE_BACK", "CLICK_LEFT", "SNEAK", "MOVE_FORWARD", "MOVE_LEFT"};
   }
}
