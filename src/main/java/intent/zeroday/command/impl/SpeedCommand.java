package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.movement.Speed;

public final class SpeedCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "speed";
   }

   


   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("lowhop");
      boolean enabled3;
      if (enabled2) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("LowHop");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: LowHop");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("aac3hop");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("AAC3Hop");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: AAC3Hop");
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("godhop");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("GodHop");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: GodHop");
            CommandManager.updateState2();
         }

         enabled7 = textArr[0].equalsIgnoreCase("guardian");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("Guardian");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: Guardian");
            CommandManager.updateState2();
         }

         enabled9 = textArr[0].equalsIgnoreCase("ncp");

      boolean enabled10 = enabled9;
      boolean enabled11;
      if (enabled10) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("NCP");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: NCP");
            CommandManager.updateState2();
         }

         enabled11 = textArr[0].equalsIgnoreCase("bhop");

      boolean enabled12 = enabled11;
      boolean enabled13;
      if (enabled12) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("Bhop");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: Bhop");
            CommandManager.updateState2();
         }

         enabled13 = textArr[0].equalsIgnoreCase("Mineplex");

      boolean enabled14 = enabled13;
      boolean enabled15;
      if (enabled14) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("Mineplex");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: Mineplex");
            CommandManager.updateState2();
         }

         enabled15 = textArr[0].equalsIgnoreCase("safehop");

      boolean enabled16 = enabled15;
      boolean enabled17;
      if (enabled16) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("SafeHop");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: SafeHop");
            CommandManager.updateState2();
         }

         enabled17 = textArr[0].equalsIgnoreCase("godport");

      boolean enabled18 = enabled17;
      boolean enabled19;
      if (enabled18) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("GodPort");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: GodPort");
            CommandManager.updateState2();
         }

         enabled19 = textArr[0].equalsIgnoreCase("minetime");

      boolean enabled20 = enabled19;
      boolean enabled21;
      if (enabled20) {
            ((Speed)ZeroDayClient.resolveModule("Speed")).lowHopSetting.canAcceptString("Mineplex");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Speed Mode: Minetime");
            CommandManager.updateState2();
         }

         enabled21 = enabled;

      if (!enabled21) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "speed <godhop/godport/ncp/Mineplex/safehop/lowhop/bhop/velt/aac3hop/minetime>"
         );
      }
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "speed <godhop/godport/ncp/Mineplex/safehop/lowhop/bhop/velt/aac3hop/minetime>";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Speed Settings";
   }

   
}
