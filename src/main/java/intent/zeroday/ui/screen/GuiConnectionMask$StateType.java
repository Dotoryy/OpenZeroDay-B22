package intent.zeroday.ui.screen;

// $VF: synthetic class
public enum GuiConnectionMask$StateType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") SOCKS4("SOCKS4"),
   @com.google.gson.annotations.SerializedName("AMwtKG") HTTP("HTTP"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") SOCKS5("SOCKS5");

   public transient String labelText;

   static {
      String[] textArr = new String[]{"SOCKS5", "HTTP", "SOCKS5", "HTTP", "SOCKS4", "SOCKS4"};
   }

   GuiConnectionMask$StateType(String labelText) {
      this.labelText = labelText;
   }
}
