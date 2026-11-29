package intent.zeroday.util;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import intent.zeroday.auth.model.GuiApiAnimationTimer;
import intent.zeroday.util.HiddenUtil;
import intent.zeroday.util.module.KillAuraMapEntry;
import intent.zeroday.util.ServerUtil;
import intent.zeroday.auth.model.AltAccountModeType;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;

import intent.zeroday.ZeroDayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public final class TelemetryHelper {
   public transient int count;
   public transient String v125565Text;
   public transient String username;
   public transient boolean active;
   public transient int session;
   public transient String nameText;
   public transient String nameText2;
   public transient long lastTimeMs;
   public transient String playerID;

   private void updateState() {
        JsonElement jsonElement;
        
        
        try {
            String transformString4 = GuiCustomHttpPipeline.transformString4(String.format("telemetry/ban?sessionStart=%s&sessionDuration=%s&type=%s&server=%s&expiration=%s&uuid=%s&username=%s&wasPlaying=%s&client=%s&version=%s", ZeroDayClient.timestampMs, ZeroDayClient.timestampMs2, this.session, this.v125565Text, this.lastTimeMs, this.playerID, this.username, this.active, this.count, this.nameText2), new KillAuraMapEntry<String, String>("config", this.nameText));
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

   public TelemetryHelper(GuiApiAnimationTimer guiApiAnimationTimer, boolean active) {
      java.lang.String v125565Text;
      
      
      Session session;
      int session2;
      label25: {
         
         
         
         this.count = 3;
         
         this.nameText2 = "b" + String.valueOf(ZeroDayClient.clientBuildVersion);
         session = Minecraft.getMinecraft().getSession();
         AltAccountModeType altAccountModeType2 = guiApiAnimationTimer.altAccountModeType;
         if (guiApiAnimationTimer.altAccountModeType == null) {
               session2 = AltAccountModeType.STAFF.count;
               break label25;
            }

            altAccountModeType2 = guiApiAnimationTimer.altAccountModeType;

         session2 = altAccountModeType2.count;
      }

      label19: {
         this.session = session2;
         this.lastTimeMs = guiApiAnimationTimer.getLastTimeMs();
         String v125565Text2 = ServerUtil.getV125565Text();
         String str = v125565Text2;
         String str2 = ":";
         if (!v125565Text2.contains(":")) {
               v125565Text = v125565Text2;
               break label19;
            }

            str = v125565Text2;
            str2 = ":";

         v125565Text = str.split(str2)[0];
      }

      this.v125565Text = v125565Text;
      this.playerID = session.getPlayerID();
      this.username = session.getUsername();
      this.nameText = HiddenUtil.resolveString(false);
      this.active = active;
   }

   public void updateState2() {
      if (ZeroDayClient.nameText != null && !ZeroDayClient.nameText.isEmpty()) {
         new Thread(this::updateState).start();
      }
   }
}
