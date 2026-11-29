package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;

public final class ControllerCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "controller";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "controller set <player> | controller <remove/master/worker>";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      if (textArr[0].equalsIgnoreCase("set")) {
         enabled = true;
         CommandManager.helpCommandBlurHelper.controllerStringSetting.updateString(textArr[1]);
         ZeroDayClient.updateString2("Set " + CommandManager.helpCommandBlurHelper.controllerStringSetting.getValue() + " as Controller");
      }

      if (textArr[0].equalsIgnoreCase("remove")) {
         enabled = true;
         
         CommandManager.helpCommandBlurHelper.controllerStringSetting.updateString("");
         
         ZeroDayClient.updateString2("Removed Controller");
      }

      if (textArr[0].equalsIgnoreCase("master")) {
         enabled = true;
         CommandManager.helpCommandBlurHelper.masterModeSetting.cycle();
         if (CommandManager.helpCommandBlurHelper.masterModeSetting.getMode().equals("Master")) {
            ZeroDayClient.updateString2("You are now a Master of HiveMind");
         } else {
            ZeroDayClient.updateString2("You are no longer a Master of HiveMind");
         }
      }

      if (textArr[0].equalsIgnoreCase("worker")) {
         enabled = true;
         CommandManager.helpCommandBlurHelper.masterModeSetting.cycle();
         if (CommandManager.helpCommandBlurHelper.masterModeSetting.getMode().equals("Worker")) {
            ZeroDayClient.updateString2("You are now a Worker of HiveMind");
         } else {
            ZeroDayClient.updateString2("You are no longer a Worker of HiveMind");
         }
      }

      if (!enabled) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "controller set <player> | controller <remove/master/worker>"
         );
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "controller set <player> | controller <remove/master/worker>"
         );
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change RemoteControl Settings";
   }

   


   
}
