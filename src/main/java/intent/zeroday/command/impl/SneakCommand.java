package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.movement.KeepSneak;

public final class SneakCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "sneak mode <legit/packet>";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change KeepSneak Settings";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("mode");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("packet")) {
               ((KeepSneak)ZeroDayClient.resolveModule("KeepSneak")).packetSetting.canAcceptString("Packet");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Sneak Mode: Packet");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("legit")) {
               ((KeepSneak)ZeroDayClient.resolveModule("KeepSneak")).packetSetting.canAcceptString("Legit");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Sneak Mode: Legit");
               CommandManager.updateState2();
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "sneak mode <legit/packet>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "sneak mode <legit/packet>");
      }
   }

   @Override
   public String getName() {
      return "sneak";
   }

   

   

   
}
