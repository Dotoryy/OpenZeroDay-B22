package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.Gui;
import java.util.HashMap;
import java.util.Map;

public final class GuiCommand extends Command {
   
   
   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      ((Gui)ZeroDayClient.resolveModule("Gui")).showGUISetting.toggle();
      CommandManager.updateState2();
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Toggles the onscreen gui";
   }

   @Override
   public String getName() {
      return "gui";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "gui";
   }

   

   
}
