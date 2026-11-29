package intent.zeroday.util;

public enum ShaderPackParserExt {
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") STATE_1("<="),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") STATE_2(">"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") STATE_3("=>"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") STATE_4("<"),
   @com.google.gson.annotations.SerializedName("AMwtKG") STATE_5("=");

   public transient String nameText;

   ShaderPackParserExt(String nameText) {
      this.nameText = nameText;
   }

   static {
      String[] textArr = new String[]{"<=", "LESSEQUAL", "EQUAL", "=>", "GREATEREQUAL", "LESS", "GREATER"};
   }
}
