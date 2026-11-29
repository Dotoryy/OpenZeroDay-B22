package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import java.util.HashMap;
import java.util.Map;

public final class KillauraCommand extends Command {
   
   
   
   public static boolean activeState;

   static {
      activeState = true;
   }




   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "killaura";
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Toggles KillAura Settings";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      ZeroDayClient.updateString2("Use \u00a7a" + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "ka \u00a7fto access \u00a7aKillAura\u00a7f settings");
      CommandManager.updateState2();
   }

   @Override
   public String getName() {
      return "killaura";
   }
}
