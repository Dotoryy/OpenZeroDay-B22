package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class PrefixCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Prefix settings";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "prefix <commandprefix>";
   }

   @Override
   public String getName() {
      return "prefix";
   }

   


   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      boolean enabled = false;
      if (!textArr[0].isEmpty() && textArr[0].length() == 1) {
         CommandManager.helpCommandBlurHelper.prefixStringSetting.updateString(textArr[0]);
         enabled = true;
         ZeroDayClient.updateString2("Command Prefix: " + textArr[0]);
         CommandManager.updateState2();
      } else if (textArr[0].length() != 1) {
         ZeroDayClient.updateString2("Prefix must be 1 character long");
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "prefix <commandprefix>");
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "prefix <commandprefix>");
      }
   }

   
}
