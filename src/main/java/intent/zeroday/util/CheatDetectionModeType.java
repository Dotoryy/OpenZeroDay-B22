package intent.zeroday.util;

public enum CheatDetectionModeType {
   @com.google.gson.annotations.SerializedName("wY1IDyjPF62jednNIZZa") NOSLOW("NOSLOW"),
   @com.google.gson.annotations.SerializedName("wY1IDyjPF") SPEED("SPEED"),
   @com.google.gson.annotations.SerializedName("vjtezyoukohweoard") CHATSPAM("CHATSPAM"),
   @com.google.gson.annotations.SerializedName("vjtez") VELOCITY("VELOCITY"),
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO2") CRITICALS_A("CRITICALS_A"),
   @com.google.gson.annotations.SerializedName("AMwtKG") KILLAURA_C("KILLAURA-C"),
   @com.google.gson.annotations.SerializedName("hrmikrlnmnhyj") FLY_C("FLY-C"),
   @com.google.gson.annotations.SerializedName("ucelufvugnx") AUTOARMOR("AUTOARMOR"),
   @com.google.gson.annotations.SerializedName("jwvoxjbsxaajht") SNEAK("SNEAK"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") FLY_A("FLY-A"),
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") FLY_B("FLY-B"),
   @com.google.gson.annotations.SerializedName("PJBpSG3xmzdDO25134669") CRITICALS_B("CRITICALS_B"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") KILLAURA_B("KILLAURA-B"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") KILLAURA_HEURISTICS("KILLAURA-HEURISTICS"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") KILLAURA_A("KILLAURA-A"),
   @com.google.gson.annotations.SerializedName("jwvoxjbsxaajhtezDAfq9vYpVttEd") NOFALL("NOFALL");

   public transient String nameText;

   static {
      String[] textArr = new String[]{
         "SNEAK",
         "CRITICALS_A",
         "NOSLOW",
         "AUTOARMOR",
         "KILLAURA_A",
         "FLY-C",
         "VELOCITY",
         "AUTOARMOR",
         "CRITICALS_B",
         "CRITICALS_A",
         "NOSLOW",
         "FLY_A",
         "FLY-A",
         "CHATSPAM",
         "SNEAK",
         "VELOCITY",
         "FLY_C",
         "SPEED",
         "KILLAURA_HEURISTICS",
         "KILLAURA-B",
         "NOFALL",
         "KILLAURA_B",
         "CHATSPAM",
         "KILLAURA_C",
         "KILLAURA-C",
         "FLY-B",
         "SPEED",
         "KILLAURA-HEURISTICS",
         "KILLAURA-A",
         "FLY_B",
         "CRITICALS_B",
         "NOFALL"
      };
   }

   CheatDetectionModeType(String nameText) {
      this.nameText = nameText;
   }
}
