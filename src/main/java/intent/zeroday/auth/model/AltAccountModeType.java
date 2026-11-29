package intent.zeroday.auth.model;


public enum AltAccountModeType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") ACCOUNT_SECURITY_ALERT(3, "Account Security Alert", "COMPROMISED"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") STAFF(1, "Staff", "STAFF"),
   @com.google.gson.annotations.SerializedName("AMwtKG") ANTI_CHEAT(2, "AntiCheat", "ANTICHEAT");

   public transient String nameText;
   public transient int count;
   public transient String nameText2;

   static {
      String[] textArr = new String[]{"COMPROMISED", "Staff", "ANTICHEAT", "AntiCheat", "Account Security Alert", "STAFF", "STAFF", "COMPROMISED", "ANTICHEAT"};
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final AltAccountModeType resolveAltAccountModeType(String str) {
      intent.zeroday.auth.model.AltAccountModeType altAccountModeType;
      
      AltAccountModeType[] altAccountModeTypeArr;
      int length = (altAccountModeTypeArr = values()).length;
      
      int value = 0;
      if ((value >= length)) {
         return null;
      }

      while (true) {
         AltAccountModeType altAccountModeType2 = altAccountModeTypeArr[value];
         altAccountModeType = altAccountModeType2;
         

         if (altAccountModeType2.nameText2.equalsIgnoreCase(str)) {
            altAccountModeType = altAccountModeType2;
            break;
         }

         if (++value >= length) {
            return null;
         }
      }

      return altAccountModeType;
   }

   AltAccountModeType(int count, String nameText, String nameText2) {
      this.count = count;
      this.nameText = nameText;
      this.nameText2 = nameText2;
   }
}
