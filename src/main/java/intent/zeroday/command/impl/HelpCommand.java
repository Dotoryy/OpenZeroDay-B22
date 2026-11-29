package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;
import org.lwjgl.input.Keyboard;

public final class HelpCommand extends Command {
   
   
   

   


   

   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Tells you the syntax for all mods and modes";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      if (textArr[0].isEmpty()) {
         ZeroDayClient.updateString3("\u00a76===================================================");
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahelp all \u00a7f| for ALL help");
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ainfo \u00a7f| for client info");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7asay \u00a7f| to say a message that would normally trigger ZeroDay"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7a<Module> \u00a7f| to see help for individual modules"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7a<ServerName> \u00a7f| set client to active server bypass standards"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aset <module> <valueName> <value> \u00a7f| to change module settings"
         );
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7agui \u00a7f| to toggle the client's gui");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aconfig \u00a7f| to save/load more configurations"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aprefix <prefix> \u00a7f| to change command prefix"
         );
         
         
         ZeroDayClient.updateString3("\u00a76===================================================");
      }

      if (textArr[0].equalsIgnoreCase("all")) {
         ZeroDayClient.updateString3("\u00a76===================================================");
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ainfo \u00a7f| for client info");
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7at <Module> \u00a7f| to toggle mods");
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7abind help \u00a7f| for help on keybinds");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7a<Module> \u00a7f| to see help for individual modules"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7acubecraft \u00a7f| to set all module settings to cubecraft standards"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahypixel \u00a7f| to set all module settings to hypixel standards"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7amineplex \u00a7f| to set all module settings to mineplex standards"
         );
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7agui \u00a7f| to toggle the client's gui");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aconfig \u00a7f| to save/load more configurations"
         );
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7avclip <amount> \u00a7f| to clip up/down");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahclip <x/z> <amount> \u00a7f| to clip on the horizontal axis"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aimgur upload <true/false> \u00a7f| to toggle imgur screenshot upload"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aplugins \u00a7f| attempts to find server plugins with multiple methods"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7atheme <zeroday/zues/flux> \u00a7f| to change tabgui theme"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ablur <true/false> \u00a7f| to toggle gui background blur"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ablock animation <zeroday/flux/1.8> \u00a7f| to change blockhit animation"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aeat animation <zeroday/1.8> \u00a7f| to change eating animation"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7abow animation <zeroday/1.8> \u00a7f| to change bow pullback animation"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahit animation <1.8/flux> \u00a7f| to change hit animation"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7abar <default/german> \u00a7f| to change hotbar look"
         );
         ZeroDayClient.updateString3(" " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahud \u00a7f| to change hud settings");
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7ahurt color <zeroday/1.8> \u00a7f| to change entity hurt colors"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aprefix <prefix> \u00a7f| to change command prefix"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7asneak mode <legit/packet> \u00a7f| to change keepsneak settings"
         );
         ZeroDayClient.updateString3(
            " " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "\u00a7aspeak <normal/global> \u00a7f| to change meme/banspeak settings"
         );
         ZeroDayClient.updateString3(
            " \u00a72 Press \u00a76" + Keyboard.getKeyName(ZeroDayClient.resolveModule("ClickGUI").getKeyBind()) + "\u00a72 to open the ClickGUI"
         );
         
         
         ZeroDayClient.updateString3("\u00a76===================================================");
      }

      if (textArr[0].equalsIgnoreCase("settings")) {
         ZeroDayClient.updateString3("\u00a76===================================================");

         for (Setting setting2 : CommandManager.entries) {
            if (setting2 instanceof NumberSetting) {
               NumberSetting numberSetting = (NumberSetting)setting2;
               ZeroDayClient.updateString3("\u00a7a" + numberSetting.getMode() + "\u00a7f: \u00a7a" + numberSetting.getValue());
            }

            if (setting2 instanceof BooleanSetting) {
               BooleanSetting booleanSetting = (BooleanSetting)setting2;
               ZeroDayClient.updateString3(
                  "\u00a7a" + booleanSetting.getMode() + "\u00a7f: " + (booleanSetting.isEnabled() ? "\u00a7a" : "\u00a7c") + booleanSetting.isEnabled()
               );
            }

            if (setting2 instanceof ModeSetting) {
               ModeSetting modeSetting = (ModeSetting)setting2;
               ZeroDayClient.updateString3("\u00a7a" + modeSetting.getNameText() + "\u00a7f: \u00a7a" + modeSetting.getMode());
            }

            if (setting2 instanceof StringSetting) {
               StringSetting stringSetting = (StringSetting)setting2;
               ZeroDayClient.updateString3("\u00a7a" + stringSetting.getMode() + "\u00a7f: \u00a7b" + stringSetting.getValue());
            }
         }

         ZeroDayClient.updateString3("\u00a76===================================================");
      }
   }

   @Override
   public String getName() {
      return "help";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "help";
   }
}
