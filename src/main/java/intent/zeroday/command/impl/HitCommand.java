package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.gui.Gui;

public final class HitCommand extends Command {
   
   
   

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hit animation <Flux/1.8>";
   }

   

   @Override
   public String getName() {
      return "hit";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("animation");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("flux")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).fluxSetting.canAcceptString("Flux");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Hit Animation: Flux");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("1.8")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).fluxSetting.canAcceptString("1.8");
               
               enabled = true;
               
               ZeroDayClient.updateString2("Hit Animation: 1.8");
               CommandManager.updateState2();
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hit animation <Flux/1.8>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hit animation <Flux/1.8>");
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Hit Animation";
   }
}
