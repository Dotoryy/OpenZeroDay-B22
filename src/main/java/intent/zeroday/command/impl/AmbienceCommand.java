package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.Ambience;

public final class AmbienceCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Ambience";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("sunset");
      boolean enabled3;
      if (enabled2) {
            ((Ambience)ZeroDayClient.resolveModule("Ambience")).customSetting.canAcceptString("Sunset");
            
            enabled = true;
            
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Ambience: Sunset");
         }

         enabled3 = textArr[0].equalsIgnoreCase("dawn");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((Ambience)ZeroDayClient.resolveModule("Ambience")).customSetting.canAcceptString("Dawn");
            
            enabled = true;
            
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Ambience: Dawn");
         }

         enabled5 = enabled;

      if (!enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "ambience <sunset/dawn>");
      }
   }

   @Override
   public String getName() {
      return "ambience";
   }

   


   

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "ambience <sunset/dawn>";
   }
}
