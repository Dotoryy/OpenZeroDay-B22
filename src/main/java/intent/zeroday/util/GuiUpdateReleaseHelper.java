package intent.zeroday.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class GuiUpdateReleaseHelper {
   public transient String bodyText;
   public transient JsonObject jsonObject;
   public transient boolean prereleaseField;
   private static Pattern pattern = Pattern.compile("^\\[\\]\\(# '(.+?)'\\)");
   public transient String htmlUrlText;
   public transient String tagNameText;
   
   private static JsonParser jsonParser = new JsonParser();
   
   public transient String bodyTextField;
   
   public transient String nameText;
   public transient GuiMainMenuExt guiMainMenuExt;
   public transient String publishedText;

   @Override
   public String toString() {
      return "Release [URL="
         + this.htmlUrlText
         + ", tag="
         + this.tagNameText
         + ", title="
         + this.nameText
         + ", date="
         + this.publishedText
         + ", prerelease="
         + this.prereleaseField
         + ", markdownBody="
         + this.bodyText
         + ", textOnlyBody="
         + this.bodyTextField
         + ", hiddenInfo="
         + this.guiMainMenuExt
         + "]";
   }

   

   

   

   public GuiUpdateReleaseHelper(JsonObject jsonObject2) {
      label11: {
         
         
         
         
         this.jsonObject = jsonObject2;
         this.bodyText = jsonObject2.get("body").getAsString();
         Matcher matcher2 = pattern.matcher(this.bodyText);
         if (matcher2.find()) {
            String substring = this.bodyText.substring(matcher2.start(1), matcher2.end(1));
            JsonObject jsonObject3 = jsonParser.parse(substring).getAsJsonObject();
            this.guiMainMenuExt = new GuiMainMenuExt(this, jsonObject3, null);
            break label11;
         }

         this.guiMainMenuExt = null;
      }

      this.htmlUrlText = jsonObject2.get("html_url").getAsString();
      this.bodyTextField = jsonObject2.get("body_text").getAsString();
      this.tagNameText = jsonObject2.get("tag_name").getAsString();
      this.nameText = jsonObject2.get("name").getAsString();
      this.publishedText = jsonObject2.get("published_at").getAsString();
      this.prereleaseField = jsonObject2.get("prerelease").getAsBoolean();
   }
}
