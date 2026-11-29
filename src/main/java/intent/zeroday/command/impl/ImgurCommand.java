package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class ImgurCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "imgur";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "imgur upload <true/false>";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("upload");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("true")) {
               CommandManager.helpCommandBlurHelper.imgurUploadBooleanSetting.setEnabled(true);
               
               enabled = true;
               
               ZeroDayClient.updateString2("Imgur Upload: Enabled");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("false")) {
               CommandManager.helpCommandBlurHelper.imgurUploadBooleanSetting.setEnabled(false);
               
               enabled = true;
               
               ZeroDayClient.updateString2("Imgur Upload: Disabled");
               CommandManager.updateState2();
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "imgur upload <true/false>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "imgur upload <true/false>");
      }
   }

   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Imgur Settings";
   }

   
}
