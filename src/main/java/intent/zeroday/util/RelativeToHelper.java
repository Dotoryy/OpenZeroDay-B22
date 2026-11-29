package intent.zeroday.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Arrays;

public final class RelativeToHelper {
   public transient String fileText;
   
   public transient GuiUpdateReleaseHelper guiUpdateReleaseHelper;
   public transient String[] hashField;
   
   public transient String relativetoText;
   

   

   public RelativeToHelper(GuiUpdateReleaseHelper guiUpdateReleaseHelper2, JsonObject jsonObject) {
      
      this.guiUpdateReleaseHelper = guiUpdateReleaseHelper2;
      this.relativetoText = jsonObject.get("RelativeTo").getAsString();
      this.fileText = jsonObject.get("File").getAsString();
      JsonArray jsonArray = jsonObject.get("Hash").getAsJsonArray();
      this.hashField = new String[jsonArray.size()];

      for (int idx = 0; idx < this.hashField.length; idx++) {
         this.hashField[idx] = jsonArray.get(idx).getAsString();
      }
   }

   

   private GuiUpdateReleaseHelper getGuiUpdateReleaseHelper() {
      return this.guiUpdateReleaseHelper;
   }

   @Override
   public int hashCode() {
      int value = 1;
      value = 31 * value + this.getGuiUpdateReleaseHelper().hashCode();
      value = 31 * value + (this.fileText == null ? 0 : this.fileText.hashCode());
      return 31 * value + (this.relativetoText == null ? 0 : this.relativetoText.hashCode());
   }

   @Override
   public boolean equals(Object target) {
      

      RelativeToHelper relativeToHelper = this;
      if (relativeToHelper == target) {
         return true;
      }

      Object target2 = target;
      if (target2 == null) {
         return false;
      }

      Object target3 = target;
      if (!(target3 instanceof RelativeToHelper)) {
         return false;
      }

      RelativeToHelper relativeToHelper2 = (RelativeToHelper)target;
      RelativeToHelper relativeToHelper3 = this;
      if (!relativeToHelper3.getGuiUpdateReleaseHelper().equals(relativeToHelper2.getGuiUpdateReleaseHelper())) {
         return false;
      }

      String fileText = this.fileText;
      if (fileText == null) {
         if (relativeToHelper2.fileText != null) {
            return false;
         }
      } else {
         String fileText2 = this.fileText;
         if (!fileText2.equals(relativeToHelper2.fileText)) {
            return false;
         }
      }

      String relativetoText = this.relativetoText;
      if (relativetoText == null) {
         if (relativeToHelper2.relativetoText != null) {
            return false;
         }
      } else {
         boolean enabled = this.relativetoText.equals(relativeToHelper2.relativetoText);
         if (!enabled) {
            return false;
         }
      }

      return true;
   }

   

   @Override
   public String toString() {
      return "HashData [relativeTo=" + this.relativetoText + ", file=" + this.fileText + ", validHashes=" + Arrays.toString(this.hashField) + "]";
   }
}
