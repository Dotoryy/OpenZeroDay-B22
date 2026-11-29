package intent.zeroday.auth.model;


public enum AltAccountModeHelper {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") MINEPLEX("Mineplex"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") HYPIXEL("Hypixel"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") GOMME_HD("GommeHD"),
   @com.google.gson.annotations.SerializedName("AMwtKG") CUBE_CRAFT("CubeCraft"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") MINEMEN("Minemen"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") MC_CENTRAL("MCCentral");

   public transient String nameText;

   AltAccountModeHelper(String nameText) {
      this.nameText = nameText;
   }

   static {
      String[] textArr = new String[]{
         "Hypixel", "GommeHD", "CUBECRAFT", "MINEPLEX", "MCCENTRAL", "Minemen", "HYPIXEL", "MINEMEN", "MCCentral", "Mineplex", "GOMMEHD", "CubeCraft"
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final AltAccountModeHelper resolveAltAccountModeHelper(String str) {
      
      AltAccountModeHelper[] altAccountModeHelperArr;
      int length = (altAccountModeHelperArr = values()).length;
      
      int value = 0;
      if ((value >= length)) {
         return null;
      }

      do {
         AltAccountModeHelper altAccountModeHelper = altAccountModeHelperArr[value];
         if (str.toLowerCase().contains(altAccountModeHelper.nameText.toLowerCase())) {
            return altAccountModeHelper;
         }
      } while (++value < length);

      return null;
   }
}
