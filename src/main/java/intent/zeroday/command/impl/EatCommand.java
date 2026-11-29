package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class EatCommand extends Command {
   
   
   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("animation");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("zeroday")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting3.canAcceptString("ZeroDay");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Eat Animation: ZeroDay");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("1.8")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting3.canAcceptString("1.8");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Eat Animation: 1.8");
               CommandManager.updateState2();
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "eat animation <ZeroDay/1.8>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "eat animation <ZeroDay/1.8>");
      }
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Eat Animation";
   }

   @Override
   public String getName() {
      return "eat";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "eat animation <ZeroDay/1.8>";
   }

   


   

   
}
