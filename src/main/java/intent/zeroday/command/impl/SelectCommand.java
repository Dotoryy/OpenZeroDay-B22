package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class SelectCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "select";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("vanilla");
      boolean enabled3;
      if (enabled2) {
            CommandManager.helpCommandBlurHelper.espModeSetting.canAcceptString("Vanilla");
            
            enabled = true;
            
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Select Block: Vanilla");
         }

         enabled3 = textArr[0].equalsIgnoreCase("esp");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            CommandManager.helpCommandBlurHelper.espModeSetting.canAcceptString("ESP");
            
            enabled = true;
            
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Select Block: ESP");
         }

         enabled5 = enabled;

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (!enabled6) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "select <Vanilla/ESP>");
         }

         enabled7 = textArr[0].equalsIgnoreCase("help");

      if (enabled7) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "select <Vanilla/ESP>");
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Block Highlight";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "select <Vanilla/ESP>";
   }

   

   
}
