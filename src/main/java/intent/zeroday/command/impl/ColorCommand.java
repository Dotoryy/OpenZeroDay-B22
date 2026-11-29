package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.gui.Gui;

public final class ColorCommand extends Command {
   public static boolean activeState = true;
   
   
   

   @Override
   public String getName() {
      return "color";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Gui Color";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("rainbow");
      boolean enabled3;
      if (enabled2) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.canAcceptString("Rainbow");
            enabled = true;
            if (textArr[1].equals("nosave")) {
               return;
            }

            ZeroDayClient.updateString2("Gui Color: Rainbow");
            CommandManager.updateState2();
         }

         enabled3 = textArr[0].equalsIgnoreCase("chill");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.canAcceptString("Chill");
            enabled = true;
            if (textArr[1].equals("nosave")) {
               return;
            }

            ZeroDayClient.updateString2("Gui Color: Chill");
            CommandManager.updateState2();
         }

         enabled5 = enabled;

      if (!enabled5) {
         ZeroDayClient.updateString2(
            "Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "color <red/orange/yellow/green/blue/purple/pink/white/rainbow/chill>"
         );
      }
   }

   

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "color <red/orange/yellow/green/blue/purple/pink/white/rainbow/chill>";
   }
}
