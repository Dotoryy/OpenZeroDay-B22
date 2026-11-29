package baritone.api.event;

public enum PathCalcResultType {
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") CANCELLATION,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") SUCCESS_TO_GOAL,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") SUCCESS_SEGMENT,
   @com.google.gson.annotations.SerializedName("AMwtKG") FAILURE,
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") EXCEPTION;

   static {
      String[] textArr = new String[]{"CANCELLATION", "FAILURE", "SUCCESS_TO_GOAL", "EXCEPTION", "SUCCESS_SEGMENT"};
   }
}
