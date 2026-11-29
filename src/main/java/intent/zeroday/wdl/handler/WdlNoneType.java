package intent.zeroday.wdl.handler;

import net.minecraft.client.resources.I18n;

public enum WdlNoneType {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") NONE("wdl.backup.none", ""),
   @com.google.gson.annotations.SerializedName("AMwtKG") ZIP("wdl.backup.zip", "wdl.saveProgress.backingUp.title.zip"),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") FOLDER("wdl.backup.folder", "wdl.saveProgress.backingUp.title.folder");

   public transient String nameText;
   public transient String nameText2;

   public String getString() {
      
      
      return I18n.format(this.nameText, new Object[0]);
   }

   public static final WdlNoneType resolveWdlNoneType(String str) {
      
      WdlNoneType[] wdlNoneTypeArr;
      int length = (wdlNoneTypeArr = values()).length;

      for (int idx = 0; idx < length; idx++) {
         WdlNoneType wdlNoneType = wdlNoneTypeArr[idx];
         if (wdlNoneType.name().equalsIgnoreCase(str)) {
            return wdlNoneType;
         }
      }

      return NONE;
   }

   WdlNoneType(String nameText, String nameText2) {
      this.nameText = nameText;
      this.nameText2 = nameText2;
   }

   public String getString2() {
      
      
      return I18n.format(this.nameText2, new Object[0]);
   }

   static {
      String[] textArr = new String[]{
         "ZIP",
         "wdl.saveProgress.backingUp.title.zip",
         "FOLDER",
         "wdl.backup.none",
         "wdl.backup.folder",
         "NONE",
         "wdl.saveProgress.backingUp.title.folder",
         "wdl.backup.zip"
      };
   }
}
