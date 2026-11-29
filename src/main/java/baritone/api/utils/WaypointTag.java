package baritone.api.utils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.ArrayUtils;

public enum WaypointTag {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") HOME("home", "base"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") DEATH("death"),
   @com.google.gson.annotations.SerializedName("AMwtKG") BED("bed", "spawn"),
   @com.google.gson.annotations.SerializedName("AMwtKGfvzgdobtjmjc") USER("user");

   private transient String[] textValueArray;
   private static List<WaypointTag> entries = Collections.unmodifiableList(Arrays.asList(values()));

   WaypointTag(String... textArr) {
      this.textValueArray = textArr;
   }


   public static final WaypointTag resolveWaypointTag(String str) {
      return entries.stream().filter(((waypointTag) -> WaypointTag.canAcceptString(str, waypointTag))).findFirst().orElse(null);
   }

   private static final boolean canAcceptString(String str, WaypointTag waypointTag) {
      return ArrayUtils.contains(waypointTag.textValueArray, str.toLowerCase());
   }
}
