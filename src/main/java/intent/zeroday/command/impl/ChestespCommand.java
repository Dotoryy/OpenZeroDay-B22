package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.ChestESP;

public final class ChestespCommand extends Command {
   
   
   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change ChestESP Settings";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("solid");
      boolean enabled3;
      if (enabled2) {
            ((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.setMode("Solid");
            
            enabled = true;
            
            ZeroDayClient.updateString2("ChestESP Color: Solid");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("rainbow");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.setMode("Rainbow");
            
            enabled = true;
            
            ZeroDayClient.updateString2("ChestESP Color: Rainbow");
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("box");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ((ChestESP)ZeroDayClient.resolveModule("ChestESP")).outlineSetting.canAcceptString("Box");
            
            enabled = true;
            
            ZeroDayClient.updateString2("ChestESP: Box");
            CommandManager.updateState2();
         }

         enabled7 = textArr[0].equalsIgnoreCase("outline");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            ((ChestESP)ZeroDayClient.resolveModule("ChestESP")).outlineSetting.canAcceptString("Outline");
            
            enabled = true;
            
            ZeroDayClient.updateString2("ChestESP: Outline");
            CommandManager.updateState2();
         }

         enabled9 = enabled;

      boolean enabled10 = enabled9;
      boolean enabled11;
      if (!enabled10) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "chestesp <solid/rainbow> | <box/outline>");
         }

         enabled11 = textArr[0].equalsIgnoreCase("help");

      if (enabled11) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "chestesp <solid/rainbow> | <box/outline>");
      }
   }

   

   

   @Override
   public String getName() {
      return "chestesp";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "chestesp <solid/rainbow> | <box/outline>";
   }
}
