package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class BowCommand extends Command {
   
   
   

   


   

   @Override
   public String getName() {
      return "bow";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("animation");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("zeroday")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting2.canAcceptString("ZeroDay");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("Bow Animation: ZeroDay");
            }

            if (textArr[1].equalsIgnoreCase("1.8")) {
               CommandManager.helpCommandBlurHelper.zerodayModeSetting2.canAcceptString("1.8");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("Bow Animation: 1.8");
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bow animation <ZeroDay/1.8>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bow animation <ZeroDay/1.8>");
      }
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bow animation <ZeroDay/1.8>";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Bow Animation";
   }

   
}
