package intent.zeroday.util;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.auth.model.GuiApiHourUtil;
import intent.zeroday.util.ServerUtil;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;
import net.minecraft.client.main.Main;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public final class TelemetryHelperEntry {
   public transient long asLong;
   public transient String asString;
   public transient String v125565Text;
   public transient boolean active;
   public transient String asString2;
   public transient String username;
   public transient String playerID;

   public boolean isActive() {
        JsonElement jsonElement;
        
        
        if (ZeroDayClient.nameText == null) return true;
        if (ZeroDayClient.nameText.isEmpty()) return true;
        if (this.playerID.equals(this.username)) {
            return true;
        }
        try {
            String transformString2 = GuiCustomHttpPipeline.transformString2(String.format("telemetry/prejoin?server=%s&uuid=%s&username=%s", this.v125565Text, this.playerID, this.username));
            jsonElement = new JsonParser().parse(transformString2);
            if (jsonElement.getAsJsonObject().has("error")) {
                String asString = jsonElement.getAsJsonObject().get("error").getAsString();
                if (!Main.AMwtKG) return true;
                System.out.println(jsonElement);
                return true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return true;
        }
        if (!jsonElement.getAsJsonObject().has("action")) return true;
        String asString2 = jsonElement.getAsJsonObject().get("action").getAsString();
        {
            if (jsonElement.getAsJsonObject().has("expiration")) {
                this.asLong = jsonElement.getAsJsonObject().get("expiration").getAsLong();
            }
            if (jsonElement.getAsJsonObject().has("type")) {
                this.asString2 = jsonElement.getAsJsonObject().get("type").getAsString();
            }
            if (jsonElement.getAsJsonObject().has("reason")) {
                this.asString = jsonElement.getAsJsonObject().get("reason").getAsString();
            }
            String str = asString2;
            switch (str.hashCode()) {
                case -567202649: {
                    if (str.equals("continue")) break;
                    return true;
                }
                case 3194945: {
                    if (!str.equals("halt")) {
                        return true;
                    }
                    this.active = true;
                    return false;
                }
            }
            this.active = false;
            return true;
        }
    }

   public String getString() {
      
      return this.asString2.equals("ip") ? "IP" : this.asString;
   }

   public TelemetryHelperEntry() {
      Session session = Minecraft.getMinecraft().getSession();
      String v125565Text = ServerUtil.getV125565Text();
      this.v125565Text = v125565Text.contains(":") ? v125565Text.split(":")[0] : v125565Text;
      this.playerID = session.getPlayerID();
      this.username = session.getUsername();
   }

   public String getString2() {
      
      
      if (!this.active) {
         return "Not Banned";
      } else if (this.asString2.equals("ip")) {
         return "Permanent";
      } else {
         return this.asLong > 0L ? "Expires in " + GuiApiHourUtil.resolveString2(this.asLong) : "Permanent";
      }
   }
}
