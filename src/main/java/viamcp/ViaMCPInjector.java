package viamcp;

import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.libs.gson.JsonObject;

public final class ViaMCPInjector implements ViaInjector {
   @Override
   public void inject() {
   }

   @Override
   public String getDecoderName() {
      return "via-decoder";
   }

   @Override
   public JsonObject getDump() {
      return new JsonObject();
   }

   @Override
   public String getEncoderName() {
      return "via-encoder";
   }

   @Override
   public void uninject() {
   }

   @Override
   public int getServerProtocolVersion() {
      return 47;
   }
}
