package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class HurtCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "hurt";
   }

   


   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Hurt Animation";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("color");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("zeroday")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting.canAcceptString("ZeroDay");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("Hurt Color: ZeroDay");
            }

            if (textArr[1].equalsIgnoreCase("1.8")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting.canAcceptString("1.8");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("Hurt Color: 1.8");
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hurt color <ZeroDay/1.8>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hurt color <ZeroDay/1.8>");
      }
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hurt color <ZeroDay/1.8>";
   }
}
