package intent.zeroday.auth.model;


public enum GuiApiModeType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") USERNAME("Username"),
   @com.google.gson.annotations.SerializedName("AMwtKG") EMAIL("Email"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") DATE_ADDED("Date Added"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") LAST_LOGIN("Last Login"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") BANS("Bans");

   public transient String labelText;

   static {
      String[] textArr = new String[]{"Bans", "LAST_LOGIN", "Username", "Email", "Last Login", "Date Added", "EMAIL", "DATE_ADDED", "USERNAME", "BANS"};
   }

   GuiApiModeType(String labelText) {
      this.labelText = labelText;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final GuiApiModeType resolveGuiApiModeType(String str) {
      intent.zeroday.auth.model.GuiApiModeType guiApiModeType;
      
      GuiApiModeType[] guiApiModeTypeArr;
      int length = (guiApiModeTypeArr = values()).length;
      
      int value = 0;
      if ((value >= length)) {
         return null;
      }

      while (true) {
         GuiApiModeType guiApiModeType2 = guiApiModeTypeArr[value];
         guiApiModeType = guiApiModeType2;
         

         if (guiApiModeType2.labelText.equals(str)) {
            guiApiModeType = guiApiModeType2;
            break;
         }

         if (++value >= length) {
            return null;
         }
      }

      return guiApiModeType;
   }
}
