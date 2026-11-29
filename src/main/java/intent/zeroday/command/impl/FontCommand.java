package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.gui.Gui;

public final class FontCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Font";
   }

   

   @Override
   public String getName() {
      return "font";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "font <Custom/Default>";
   }

   


   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("custom");
      boolean enabled3;
      if (enabled2) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.canAcceptString("Custom");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Font: Custom");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("default");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.canAcceptString("Default");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Font: Default");
            CommandManager.updateState2();
         }

         enabled5 = enabled;

      if (!enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "font <Custom/Default>");
      }
   }
}
