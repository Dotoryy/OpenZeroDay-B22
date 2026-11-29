package intent.zeroday.util;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import intent.zeroday.util.HiddenUtil;
import intent.zeroday.util.module.KillAuraMapEntry;
import intent.zeroday.util.ServerUtil;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;

import intent.zeroday.ZeroDayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public final class TelemetryHelperUtil {
   public transient String nameText;
   public transient int count;
   public transient boolean active;
   public transient String v125565Text;
   public transient String username;
   public transient String nameText2;
   public transient String playerID;

   public TelemetryHelperUtil(boolean active) {
      
      Session session;
      String v125565Text;
      label14: {
         
         
         
         this.count = 3;
         this.nameText2 = "b" + String.valueOf(ZeroDayClient.clientBuildVersion);
         
         session = Minecraft.getMinecraft().getSession();
         String v125565Text2 = ServerUtil.getV125565Text();
         v125565Text = v125565Text2;
         String str = ":";
         if (!v125565Text2.contains(":")) {
               v125565Text = v125565Text2;
               break label14;
            }

            v125565Text = v125565Text2;
            str = ":";

         v125565Text = v125565Text.split(str)[0];
      }

      this.v125565Text = v125565Text;
      this.playerID = session.getPlayerID();
      this.username = session.getUsername();
      this.nameText = HiddenUtil.resolveString(false);
      this.active = active;
   }

   private void updateState() {
        JsonElement jsonElement;
        
        
        try {
            String transformString4 = GuiCustomHttpPipeline.transformString4(String.format("telemetry/working_config?sessionStart=%s&sessionDuration=%s&server=%s&uuid=%s&username=%s&wasPlaying=%s&client=%s&version=%s", ZeroDayClient.timestampMs, ZeroDayClient.timestampMs2, this.v125565Text, this.playerID, this.username, this.active, this.count, this.nameText2), new KillAuraMapEntry<String, String>("config", this.nameText));
            jsonElement = new JsonParser().parse(transformString4);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        {
            if (!jsonElement.getAsJsonObject().has("error")) return;
            String asString = jsonElement.getAsJsonObject().get("error").getAsString();
            return;
        }
    }

   public void updateState2() {
      if (ZeroDayClient.nameText != null && !ZeroDayClient.nameText.isEmpty()) {
         new Thread(this::updateState).start();
      }
   }
}
