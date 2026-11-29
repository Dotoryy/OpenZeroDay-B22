package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.ESP;

public final class ESPCommand extends Command {
   
   
   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change ESP Settings";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "ESP <team/rainbow> <true/false> | .ESP <box/outline>";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("rainbow");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("true")) {
               ((ESP)ZeroDayClient.resolveModule("ESP")).customSetting.setMode("Rainbow");
               
               enabled = true;
               
               ZeroDayClient.updateString2("ESP Rainbow: True | Distance: False");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("false")) {
               ((ESP)ZeroDayClient.resolveModule("ESP")).customSetting.setMode("Distance");
               
               enabled = true;
               
               ZeroDayClient.updateString2("ESP Rainbow: False | Distance: True");
               CommandManager.updateState2();
            }
         }

         enabled3 = textArr[0].equalsIgnoreCase("outline");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            enabled = true;
            
            
            ((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.canAcceptString("Outline");
            
            CommandManager.updateState2();
            
            ZeroDayClient.updateString2("ESP Outline: True | Box: False");
         }

         enabled5 = textArr[0].equalsIgnoreCase("box");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            enabled = true;
            
            
            ((ESP)ZeroDayClient.resolveModule("ESP")).hollowSetting.canAcceptString("Box");
            
            CommandManager.updateState2();
            
            ZeroDayClient.updateString2("ESP Box: True | Outline: False");
         }

         enabled7 = enabled;

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (!enabled8) {
            ZeroDayClient.updateString2(
               "Usage: "
                  + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
                  + "ESP <team/rainbow> <true/false> | "
                  + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
                  + "ESP <box/outline>"
            );
         }

         enabled9 = textArr[0].equalsIgnoreCase("help");

      if (enabled9) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "ESP <team/rainbow> <true/false> | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "ESP <box/outline>"
         );
      }
   }

   @Override
   public String getName() {
      return "ESP";
   }

   

   


   
}
