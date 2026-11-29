package intent.zeroday.module.impl.player;

import com.google.gson.JsonElement;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.module.AutoBypassTelemetryHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public final class AutoBypass extends Module {
   public static boolean activeState = false;

   private static final void updateJsonElement(JsonElement jsonElement) {
      
      
      boolean jsonObject = jsonElement.getAsJsonObject().get("detections").isJsonObject();
         if (jsonObject && jsonElement.getAsJsonObject().get("detections").getAsJsonObject().entrySet().size() > 0) {
            GuiZeroCustomUtil.handleString(
               "AutoBypass Analysis",
               String.format(
                  "Issues were found with your configuration.\n%s",
                  "Disabling "
                     + jsonElement.getAsJsonObject()
                        .get("detections")
                        .getAsJsonObject()
                        .entrySet()
                        .stream()
                        .map((java.util.function.Function<java.util.Map.Entry, java.lang.String>) AutoBypass::resolveString)
                        .collect(Collectors.joining(", "))
                     + "."
               ),
               5000L,
               GuiZeroModeType.IMPORTANT
            );

            for (Entry mapEntry : jsonElement.getAsJsonObject().get("detections").getAsJsonObject().entrySet()) {
               boolean active6 = ZeroDayClient.resolveModule((String)mapEntry.getKey()).isActive6();
               if (active6) {
                  ZeroDayClient.resolveModule((String)mapEntry.getKey()).setEnabled(false);
               }
            }
         }
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      if (mc.thePlayer != null && !mc.isSingleplayer() && mc.thePlayer.ticksExisted % 80 == 1) {
         new AutoBypassTelemetryHelper().updateConsumer2((java.util.function.Consumer<com.google.gson.JsonElement>) AutoBypass::updateJsonElement);
      }
   }

   public AutoBypass() {
      super("AutoBypass", "Ensures you are not flagging. (Expiramental)", 0, -597760, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   private static final String resolveString(Entry mapEntry) {
      return (String)mapEntry.getKey();
   }
}
