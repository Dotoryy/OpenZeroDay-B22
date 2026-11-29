package intent.zeroday.ui.component;

public enum GuiConfigModeType {
   gMZV3AYRhqbSBWJxcl1LZ("10M"),
   XpM2HEd1Jguzpujkrqgvzajwxtd("2W"),
   AMwtKG("1H"),
   XpM2HEd1Jg("1W"),
   AMwtKGfvzgdobtjmjc("1D"),
   hrmikrlnmnhyj("1M"),
   gMZV3AYRhqbS("N");

   private transient String labelText;

   GuiConfigModeType(String labelText) {
      this.labelText = labelText;
   }

   public String getLabelText() {
      return this.labelText;
   }

   static {
      String[] textArr = new String[]{"1W", "1D", "1M", "10M", "ONE_MONTH", "NEVER", "ONE_DAY", "ONE_HOUR", "TEN_MINUTES", "ONE_WEEK", "2W", "1H", "TWO_WEEKS"};
   }
}
