package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.StreamerMode;

public final class StreamermodeCommand extends Command {
   
   
   

   

   


   

   @Override
   public String getName() {
      return "streamermode";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("name");
      boolean enabled3;
      if (enabled2) {
            enabled = true;
            StreamerMode.getStringSetting().updateString(textArr[1]);
            ZeroDayClient.updateString2("StreamerMode Name: " + textArr[1]);
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("all");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            enabled = true;
            ZeroDayClient.computeObjectFromClass(StreamerMode.class).allSetting.cycle();
            ZeroDayClient.updateString2("StreamerMode Names: " + ZeroDayClient.computeObjectFromClass(StreamerMode.class).allSetting.getMode());
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("scoreboard");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            enabled = true;
            ZeroDayClient.computeObjectFromClass(StreamerMode.class).scoreboardSetting.toggle();
            ZeroDayClient.updateString2(
               "StreamerMode Scoreboard: " + (ZeroDayClient.computeObjectFromClass(StreamerMode.class).scoreboardSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled7 = textArr[0].equalsIgnoreCase("skinSpoof");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            enabled = true;
            ZeroDayClient.computeObjectFromClass(StreamerMode.class).skinSpoofSetting.toggle();
            ZeroDayClient.updateString2(
               "StreamerMode Skin Spoof: " + (ZeroDayClient.computeObjectFromClass(StreamerMode.class).skinSpoofSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled9 = enabled;

      boolean enabled10 = enabled9;
      if (!enabled10) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "streamermode name <fakename> | <all/scoreboard>");
         }

         textArr[0].equalsIgnoreCase("help");
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change StreamerMode Settings";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "streamermode name <fakename> | <all/scoreboard>";
   }
}
