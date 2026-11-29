package baritone.api.process;

public enum PathingCommandType {
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jg") FORCE_REVALIDATE_GOAL_AND_PATH,
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") REVALIDATE_GOAL_AND_PATH,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") REQUEST_PAUSE,
   @com.google.gson.annotations.SerializedName("XpM2HEd1Jguzpujkrqgvzajwxtd") DEFER,
   @com.google.gson.annotations.SerializedName("AMwtKG") CANCEL_AND_SET_GOAL,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") SET_GOAL_AND_PATH;

   static {
      String[] textArr = new String[]{
         "FORCE_REVALIDATE_GOAL_AND_PATH", "REVALIDATE_GOAL_AND_PATH", "REQUEST_PAUSE", "SET_GOAL_AND_PATH", "CANCEL_AND_SET_GOAL", "DEFER"
      };
   }
}
