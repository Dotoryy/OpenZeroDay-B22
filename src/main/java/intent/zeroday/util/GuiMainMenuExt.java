package intent.zeroday.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;

public final class GuiMainMenuExt {
   
   public transient String[] minecraftcompatiBleField;
   
   public transient String minecraftText;
   public transient GuiUpdateReleaseHelper guiUpdateReleaseHelper;
   public transient String loaderText;
   
   public transient String postText;
   public transient RelativeToHelper[] hashesField;

   

   private GuiMainMenuExt(GuiUpdateReleaseHelper guiUpdateReleaseHelper2, JsonObject jsonObject) {
      
      
      
      this.guiUpdateReleaseHelper = guiUpdateReleaseHelper2;
      

      this.minecraftText = jsonObject.get("Minecraft").getAsString();
      JsonArray jsonArray = jsonObject.get("MinecraftCompatible").getAsJsonArray();
      this.minecraftcompatiBleField = new String[jsonArray.size()];

      for (int idx = 0; idx < jsonArray.size(); idx++) {
         this.minecraftcompatiBleField[idx] = jsonArray.get(idx).getAsString();
      }

      this.loaderText = jsonObject.get("Loader").getAsString();
      JsonElement jsonElement = jsonObject.get("Post");
      if (jsonElement.isJsonNull()) {
         this.postText = null;
      } else {
         this.postText = jsonElement.getAsString();
      }

      JsonArray jsonArray2 = jsonObject.get("Hashes").getAsJsonArray();
      this.hashesField = new RelativeToHelper[jsonArray2.size()];

      for (int idx2 = 0; idx2 < jsonArray2.size(); idx2++) {
         this.hashesField[idx2] = new RelativeToHelper(guiUpdateReleaseHelper2, jsonArray2.get(idx2).getAsJsonObject());
      }
   }

   public GuiMainMenuExt(GuiUpdateReleaseHelper guiUpdateReleaseHelper3, JsonObject jsonObject2, GuiMainMenuExt guiMainMenuExt) {
      this(guiUpdateReleaseHelper3, jsonObject2);
      
      
   }

   


   

   @Override
   public String toString() {
      return "HiddenInfo [mainMinecraftVersion="
         + this.minecraftText
         + ", supportedMinecraftVersions="
         + Arrays.toString(this.minecraftcompatiBleField)
         + ", loader="
         + this.loaderText
         + ", post="
         + this.postText
         + ", hashes="
         + Arrays.toString(this.hashesField)
         + "]";
   }

   
}
