package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.gui.Gui;

public final class ThemeCommand extends Command {
   
   
   

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "theme <ZeroDay/Zues/Flux>";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("zeroday");
      boolean enabled3;
      if (enabled2) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).astolfodaySetting.setMode("ZeroDay");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Gui Theme: ZeroDay");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("zues");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).astolfodaySetting.setMode("Zues");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Gui Theme: Zues");
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("flux");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).astolfodaySetting.setMode("Flux");
            
            enabled = true;
            
            ZeroDayClient.updateString2("Gui Theme: Flux");
            CommandManager.updateState2();
         }

         enabled7 = enabled;

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (!enabled8) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "theme <ZeroDay/Zues/Flux>");
         }

         enabled9 = textArr[0].equalsIgnoreCase("help");

      if (enabled9) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "theme <ZeroDay/Zues/Flux>");
      }
   }

   @Override
   public String getName() {
      return "theme";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Gui Theme";
   }
}
