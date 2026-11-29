package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.combat.Reach;

public final class ReachCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Reach settings";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      ((Reach)ZeroDayClient.resolveModule("Reach")).distanceSetting.setValue(Float.parseFloat(textArr[0]));
      enabled = true;
      ZeroDayClient.updateString2("Reach Distance: " + Float.parseFloat(textArr[0]));
      CommandManager.updateState2();
      boolean enabled2 = enabled;
      if (!enabled) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "reach <distance>");
         }

         enabled2 = textArr[0].equalsIgnoreCase("help");

      if (enabled2) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "reach <distance>");
      }
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "reach <distance>";
   }

   

   

   @Override
   public String getName() {
      return "reach";
   }

   
}
