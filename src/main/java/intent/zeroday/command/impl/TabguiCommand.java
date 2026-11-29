package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.Gui;
import java.util.HashMap;
import java.util.Map;

public final class TabguiCommand extends Command {
   
   
   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Toggles the onscreen tabgui";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      ((Gui)ZeroDayClient.resolveModule("Gui")).offSetting.cycle();
      ZeroDayClient.updateString2("TabGui: " + ((Gui)ZeroDayClient.resolveModule("Gui")).offSetting.getMode());
      CommandManager.updateState2();
   }

   @Override
   public String getName() {
      return "tabgui";
   }

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "tabgui";
   }
}
