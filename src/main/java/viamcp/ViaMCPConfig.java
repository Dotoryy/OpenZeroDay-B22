package viamcp;

import com.viaversion.viaversion.configuration.AbstractViaConfig;
import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class ViaMCPConfig extends AbstractViaConfig {
   private static List<String> changeHitboxList = Arrays.asList(
      "anti-xray-patch",
      "bungee-ping-interval",
      "bungee-ping-save",
      "bungee-servers",
      "quick-move-action-fix",
      "nms-player-ticking",
      "velocity-ping-interval",
      "velocity-ping-save",
      "velocity-servers",
      "blockconnection-method",
      "change-1_9-hitbox",
      "change-1_14-hitbox"
   );

   @Override
   public URL getDefaultConfigURL() {
      return this.getClass().getClassLoader().getResource("assets/viaversion/config.yml");
   }

   @Override
   public String getBlockConnectionMethod() {
      return "packet";
   }

   @Override
   public List<String> getUnsupportedOptions() {
      return changeHitboxList;
   }

   @Override
   public boolean isNMSPlayerTicking() {
      return false;
   }

   @Override
   public boolean is1_14HitboxFix() {
      return false;
   }

   @Override
   protected void handleConfig(Map<String, Object> map) {
      
      Map map2 = map;
      String str = "checkforupdates";
      if (!map.containsKey("checkforupdates")) {
            return;
         }

         map2 = map;
         str = "checkforupdates";

      map2.put(str, false);
   }

   public ViaMCPConfig(File file) {
      super(file);
      this.reloadConfig();
   }

   @Override
   public boolean isAntiXRay() {
      return false;
   }

   @Override
   public boolean is1_12QuickMoveActionFix() {
      return false;
   }

   @Override
   public boolean is1_9HitboxFix() {
      return false;
   }
}
