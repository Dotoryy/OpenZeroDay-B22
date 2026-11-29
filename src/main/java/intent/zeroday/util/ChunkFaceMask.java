package intent.zeroday.util;


public enum ChunkFaceMask {
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") SOLID(3),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") WATER(1),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") AIR(0),
   @com.google.gson.annotations.SerializedName("AMwtKG") AVOID(2);

   private transient boolean[] enabledFlagArray;

   public static final ChunkFaceMask resolveChunkFaceMask(boolean enabled, boolean enabled2) {
      
      boolean enabled3 = enabled;
      if (enabled) {
            return enabled2 ? SOLID : AVOID;
         }

         enabled3 = enabled2;

      return enabled3 ? WATER : AIR;
   }

   public final boolean[] getEnabledFlagArray() {
      return this.enabledFlagArray;
   }

   static {
      String[] textArr = new String[]{"AIR", "AVOID", "SOLID", "WATER"};
   }

   ChunkFaceMask(int value) {
      this.enabledFlagArray = new boolean[]{(value & 2) != 0, (value & 1) != 0};
   }
}
