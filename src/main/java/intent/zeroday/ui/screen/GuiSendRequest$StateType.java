package intent.zeroday.ui.screen;

// $VF: synthetic class
public enum GuiSendRequest$StateType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") PANNING(0, 128),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") REQUESTING(16, 128),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") MOVING(48, 128),
   @com.google.gson.annotations.SerializedName("AMwtKG") ERASING(32, 128);

   public transient int offsetPx;
   public transient int offsetPx2;

   static {
      String[] textArr = new String[]{"ERASING", "REQUESTING", "PANNING", "MOVING"};
   }

   GuiSendRequest$StateType(int offsetPx, int offsetPx2) {
      this.offsetPx = offsetPx;
      this.offsetPx2 = offsetPx2;
   }
}
