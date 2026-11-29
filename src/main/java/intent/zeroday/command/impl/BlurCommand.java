package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public final class BlurCommand extends Command {
   
   
   

   @Override
   public String getDescription(long timestampMs) {
      return "Change Blur";
   }

   


   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "blur <true/false>";
   }

   @Override
   public String getName() {
      return "blur";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("true");
      boolean enabled3;
      if (enabled2) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.setEnabled(true);
            
            Minecraft.getMinecraft().gameSettings.ofFastMath = false;
            
            enabled = true;
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Gui Blur: True");
         }

         enabled3 = textArr[0].equalsIgnoreCase("false");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.setEnabled(false);
            
            enabled = true;
            
            CommandManager.updateState2();
            ZeroDayClient.updateString2("Gui Blur: False");
         }

         enabled5 = enabled;

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (!enabled6) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "blur <true/false>");
         }

         enabled7 = textArr[0].equalsIgnoreCase("help");

      if (enabled7) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "blur <true/false>");
      }
   }

   
}
