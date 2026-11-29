package intent.zeroday.api;

import intent.zeroday.ZeroDayClient;
import store.intent.zerodevelop.api.Client;

public final class ZeroDevelopClientBridge implements Client {
   

   public void enable(String str) {
      
      ZeroDayClient.resolveModule(str).setEnabled(true);
   }

   public boolean isEnabled(String str) {
      return ZeroDayClient.resolveModule(str).isEnabled();
   }

   public String getName() {
      return "ZeroDay";
   }

   public void disable(String str) {
      
      ZeroDayClient.resolveModule(str).setEnabled(false);
   }

   public void toggle(String str) {
      
      ZeroDayClient.resolveModule(str).toggle();
   }

   

   public String getVersion() {
      return "b" + ZeroDayClient.clientBuildVersion;
   }

   
}
