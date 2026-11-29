package intent.zeroday.util.module;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;
import intent.zeroday.util.HiddenUtil;
import intent.zeroday.util.ServerUtil;


import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import intent.zeroday.ZeroDayClient;
import java.util.function.Consumer;

public final class AutoBypassTelemetryHelper {
   public transient String nameText;
   public transient String nameText2;
   public transient int count;
   public transient String v125565Text;

   private void updateConsumer(Consumer consumer) {
      
      

      try {
         String transformString4 = GuiCustomHttpPipeline.transformString4(
            String.format("telemetry/analyze?server=%s&client=%s&version=%s&query=%s", this.v125565Text, this.count, this.nameText, "predict"),
            new KillAuraMapEntry<>("config", this.nameText2)
         );
         JsonElement jsonElement = new JsonParser().parse(transformString4);

         label35: {
            try {
               

               if (jsonElement.getAsJsonObject().has("error")) {
                  break label35;
               }
            } catch (Exception ex) {
               throw ex;
            }

            try {
               consumer.accept(jsonElement);
               return;
            } catch (Exception ex2) {
               throw ex2;
            }
         }

         String asString = jsonElement.getAsJsonObject().get("error").getAsString();
      } catch (Exception ex3) {
         ex3.printStackTrace();
      }
   }

   public AutoBypassTelemetryHelper() {
      
      
      this.count = 3;
      this.nameText = "b" + String.valueOf(ZeroDayClient.clientBuildVersion);
      String v125565Text = ServerUtil.getV125565Text();
      this.v125565Text = v125565Text.contains(":") ? v125565Text.split(":")[0] : v125565Text;
      this.nameText2 = HiddenUtil.resolveString(false);
   }

   public void updateConsumer2(Consumer<JsonElement> consumer2) {
      if (ZeroDayClient.nameText != null && !ZeroDayClient.nameText.isEmpty()) {
         new Thread(() -> this.updateConsumer(consumer2)).start();
      }
   }
}
