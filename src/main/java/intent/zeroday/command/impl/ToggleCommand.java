package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;

public final class ToggleCommand extends Command {
   
   
   

   @Override
   public String getName() {
      return "toggle";
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "toggle <Module>";
   }

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;

      for (Module module2 : ZeroDayClient.getModules()) {
         if (textArr[0].equalsIgnoreCase(module2.getName())) {
            module2.toggle();
            enabled = true;
            if (!module2.isEnabled()) {
               ZeroDayClient.updateString2(module2.getName() + " was \u00a7cdisabled!");
            } else {
               ZeroDayClient.updateString2(module2.getName() + " was \u00a7aenabled!");
            }
         }
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Targeted Module was not found!");
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "toggle <Module>");
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Toggles a mod though the console";
   }
}
