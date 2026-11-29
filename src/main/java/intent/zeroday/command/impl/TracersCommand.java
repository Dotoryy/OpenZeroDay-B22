package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.Tracers;

public final class TracersCommand extends Command {
   
   
   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("solid");
      boolean enabled3;
      if (enabled2) {
            ((Tracers)ZeroDayClient.resolveModule("Tracers")).solidSetting.setMode("Solid");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Tracers Solid: True");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("distance");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((Tracers)ZeroDayClient.resolveModule("Tracers")).solidSetting.setMode("Distance");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Tracers Distance: True");
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("rainbow");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ((Tracers)ZeroDayClient.resolveModule("Tracers")).solidSetting.setMode("Rainbow");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Tracers Rainbow: True");
            CommandManager.updateState2();
         }

         enabled7 = enabled;

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (!enabled8) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "tracers <solid/distance/rainbow> | Toggles Settings");
         }

         enabled9 = textArr[0].equalsIgnoreCase("help");

      if (enabled9) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "tracers <solid/distance/rainbow> | Toggles Settings");
      }
   }

   

   @Override
   public String getName() {
      return "tracers";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "tracers teams <true/false> | <solid/distance/rainbow>";
   }

   


   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Tracers Settings";
   }
}
