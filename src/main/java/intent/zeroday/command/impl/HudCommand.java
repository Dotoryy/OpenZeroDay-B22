package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class HudCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "hud";
   }

   


   

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("armor");
      boolean enabled3;
      if (enabled2) {
            ZeroDayClient.hotbar.armorSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Armor: " + ZeroDayClient.hotbar.armorSetting.isEnabled());
         }

         enabled3 = textArr[0].equalsIgnoreCase("fps");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ZeroDayClient.hotbar.fPSSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Fps: " + ZeroDayClient.hotbar.fPSSetting.isEnabled());
         }

         enabled5 = textArr[0].equalsIgnoreCase("coords");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ZeroDayClient.hotbar.coordsSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Coords: " + ZeroDayClient.hotbar.coordsSetting.isEnabled());
         }

         enabled7 = textArr[0].equalsIgnoreCase("chunk");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            ZeroDayClient.hotbar.chunkSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Chunk: " + ZeroDayClient.hotbar.chunkSetting.isEnabled());
         }

         enabled9 = textArr[0].equalsIgnoreCase("tps");

      boolean enabled10 = enabled9;
      boolean enabled11;
      if (enabled10) {
            ZeroDayClient.hotbar.tPSSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item TPS: " + ZeroDayClient.hotbar.tPSSetting.isEnabled());
         }

         enabled11 = textArr[0].equalsIgnoreCase("ping");

      boolean enabled12 = enabled11;
      boolean enabled13;
      if (enabled12) {
            ZeroDayClient.hotbar.pingSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Ping: " + ZeroDayClient.hotbar.pingSetting.isEnabled());
         }

         enabled13 = textArr[0].equalsIgnoreCase("time");

      boolean enabled14 = enabled13;
      boolean enabled15;
      if (enabled14) {
            ZeroDayClient.hotbar.timeSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Time: " + ZeroDayClient.hotbar.timeSetting.isEnabled());
         }

         enabled15 = textArr[0].equalsIgnoreCase("blur");

      boolean enabled16 = enabled15;
      boolean enabled17;
      if (enabled16) {
            CommandManager.helpCommandBlurHelper.blurBooleanSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Blur: " + CommandManager.helpCommandBlurHelper.blurBooleanSetting.isEnabled());
         }

         enabled17 = textArr[0].equalsIgnoreCase("animations");

      boolean enabled18 = enabled17;
      boolean enabled19;
      if (enabled18) {
            CommandManager.helpCommandBlurHelper.animationsBooleanSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Hud Item Animations: " + CommandManager.helpCommandBlurHelper.animationsBooleanSetting.isEnabled());
         }

         enabled19 = enabled;

      if (!enabled19) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "hud <default/german> | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "hud <fps/coords/ping/time/blur/armor/animations/chunk/tps>"
         );
      }
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "hud <default/german> | "
         + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "hud <fps/coords/ping/time/blur/armor/animations/chunk/tps>";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Hud Animation";
   }
}
