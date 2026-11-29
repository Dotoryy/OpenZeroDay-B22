package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.combat.AntiBot;

public final class AntibotCommand extends Command {
   
   
   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("mode");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("old")) {
               ((AntiBot)ZeroDayClient.resolveModule("AntiBot")).oldSetting.setMode("Old");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("AntiBot Mode: Old");
            }

            if (textArr[1].equalsIgnoreCase("gwen")) {
               ((AntiBot)ZeroDayClient.resolveModule("AntiBot")).oldSetting.setMode("Gwen");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("AntiBot Mode: Gwen");
            }

            if (textArr[1].equalsIgnoreCase("hypixel")) {
               ((AntiBot)ZeroDayClient.resolveModule("AntiBot")).oldSetting.setMode("Hypixel");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("AntiBot Mode: Hypixel");
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "antibot mode <old/gwen/hypixel>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "antibot mode <old/gwen/hypixel>");
      }
   }

   

   

   @Override
   public String getName() {
      return "antibot";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change AntiBot Settings";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "antibot mode <old/gwen/hypixel>";
   }
}
