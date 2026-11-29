package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class BarCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Bar Shape";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bar <default/german>";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("default");
      boolean enabled3;
      if (enabled2) {
            enabled = true;
            ZeroDayClient.hotbar.zeroDaySetting.canAcceptString("Default");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("german");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            enabled = true;
            ZeroDayClient.hotbar.zeroDaySetting.canAcceptString("German");
            CommandManager.updateState2();
         }

         enabled5 = enabled;

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (!enabled6) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bar <default/german>");
         }

         enabled7 = textArr[0].equalsIgnoreCase("help");

      if (enabled7) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "bar <default/german>");
      }
   }

   

   @Override
   public String getName() {
      return "bar";
   }
}
