package baritone.api.event;

public enum ChunkEventAction {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") UNLOAD,
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") POPULATE_PARTIAL,
   @com.google.gson.annotations.SerializedName("AMwtKG") POPULATE_FULL,
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") LOAD;

   static {
      String[] textArr = new String[]{"LOAD", "UNLOAD", "POPULATE_PARTIAL", "POPULATE_FULL"};
   }
}
