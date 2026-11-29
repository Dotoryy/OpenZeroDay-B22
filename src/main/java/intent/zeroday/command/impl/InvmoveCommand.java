package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.movement.InvMove;

public final class InvmoveCommand extends Command {
   
   
   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("rotate");
      if (enabled2) {
            ((InvMove)ZeroDayClient.resolveModule("InvMove")).rotateSetting.toggle();
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("InvMove Rotate: " + (((InvMove)ZeroDayClient.resolveModule("InvMove")).rotateSetting.isEnabled() ? "True" : "False"));
         }

         enabled2 = enabled;

      if (!enabled2) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "invmove rotate");
      }
   }

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "invmove rotate";
   }

   @Override
   public String getName() {
      return "invmove";
   }

   

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change InvMove Settings";
   }
}
