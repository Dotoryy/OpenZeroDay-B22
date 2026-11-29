package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.player.Timer;

public final class TimerCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "timer speed <amount>";
   }

   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Timer Speed";
   }

   @Override
   public String getName() {
      return "timer";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      if (textArr[0].equalsIgnoreCase("speed")) {
         enabled = true;
         if (!textArr[1].isEmpty() && Integer.valueOf(textArr[1]) > 0) {
            ZeroDayClient.computeObjectFromClass(Timer.class).speedSetting.updateDistance2(Float.parseFloat(textArr[1]));
            ZeroDayClient.computeObjectFromClass(Timer.class).speedSetting.updateDistance(Float.parseFloat(textArr[1]));
            ZeroDayClient.updateString2("Timer Speed: " + Float.parseFloat(textArr[1]));
            CommandManager.updateState2();
         } else if (Integer.valueOf(textArr[1]) <= 0) {
            enabled = true;
            
            
            ZeroDayClient.updateString2("Timer speed must be greater than 0!");
         }
      }

      if (!enabled) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "timer speed <amount>");
      }

      if (textArr[0].equalsIgnoreCase("help")) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "timer speed <amount>");
      }
   }
}
