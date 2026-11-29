package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public final class InfoCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "info";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      ZeroDayClient.updateString2("b" + ZeroDayClient.clientBuildVersion + " Developed by Nefarious Intent | Copyright " + Calendar.getInstance().get(1));
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Tells you the client info";
   }

   @Override
   public String getName() {
      return "info";
   }

   

   
}
