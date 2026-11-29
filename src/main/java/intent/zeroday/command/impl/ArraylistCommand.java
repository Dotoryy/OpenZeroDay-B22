package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.ArrayList;

public final class ArraylistCommand extends Command {
   
   
   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Arraylist Settings";
   }

   @Override
   public String getName() {
      return "arraylist";
   }

   

   


   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "arraylist color <rainbow/german/category/solid/chill/boxes> | "
         + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "arraylist background | "
         + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "arraylist background chill";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      ArrayList list = ZeroDayClient.computeObjectFromClass(ArrayList.class);
      boolean enabled2 = textArr[0].equalsIgnoreCase("rainbow");
      boolean enabled3;
      if (enabled2) {
            enabled = true;
            list.candySetting.canAcceptString("Rainbow");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("german");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            enabled = true;
            list.candySetting.canAcceptString("German");
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("solid");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            enabled = true;
            list.candySetting.canAcceptString("Solid");
            CommandManager.updateState2();
         }

         enabled7 = textArr[0].equalsIgnoreCase("category");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            enabled = true;
            list.candySetting.canAcceptString("Category");
            CommandManager.updateState2();
         }

         enabled9 = textArr[0].equalsIgnoreCase("chill");

      boolean enabled10 = enabled9;
      boolean enabled11;
      if (enabled10) {
            enabled = true;
            list.candySetting.canAcceptString("Chill");
            CommandManager.updateState2();
         }

         enabled11 = textArr[0].equalsIgnoreCase("candy");

      boolean enabled12 = enabled11;
      boolean enabled13;
      if (enabled12) {
            enabled = true;
            list.candySetting.canAcceptString("Candy");
            CommandManager.updateState2();
         }

         enabled13 = textArr[0].equalsIgnoreCase("background");

      boolean enabled14 = enabled13;
      boolean enabled15;
      if (enabled14) {
            enabled = true;
            list.offSetting.cycle();
            ZeroDayClient.updateString2("Arraylist Background: " + list.offSetting.getMode());
            CommandManager.updateState2();
         }

         enabled15 = textArr[0].equalsIgnoreCase("boxes");

      boolean enabled16 = enabled15;
      boolean enabled17;
      if (enabled16) {
            enabled = true;
            list.arraylistBoxesSetting.toggle();
            CommandManager.updateState2();
         }

         enabled17 = enabled;

      if (!enabled17) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "arraylist color <rainbow/german/category/solid/chill/boxes> | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "arraylist background | "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "arraylist background chill"
         );
      }
   }
}
