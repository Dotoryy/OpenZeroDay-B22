package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import net.minecraft.client.gui.Gui;

public final class BlockCommand extends Command {
   
   
   

   

   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "block animation <ZeroDay/Flux/Push/1.8>";
   }

   


   

   @Override
   public String getName() {
      return "block";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change BlockHit Animation";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("animation");
      boolean enabled3;
      if (enabled2) {
            enabled = false;
            if (textArr[1].equalsIgnoreCase("zeroday")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).pushSetting.canAcceptString("ZeroDay");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("BlockHit Animation: ZeroDay");
            }

            if (textArr[1].equalsIgnoreCase("flux")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).pushSetting.canAcceptString("Flux");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("BlockHit Animation: Flux");
            }

            if (textArr[1].equalsIgnoreCase("1.8")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).pushSetting.canAcceptString("1.8");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("BlockHit Animation: 1.8");
            }

            if (textArr[1].equalsIgnoreCase("push")) {
               ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).pushSetting.canAcceptString("Push");
               
               enabled = true;
               
               CommandManager.updateState2();
               ZeroDayClient.updateString2("BlockHit Animation: Push");
            }
         }

         enabled3 = enabled;

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (!enabled4) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "block animation <ZeroDay/Flux/Push/1.8>");
         }

         enabled5 = textArr[0].equalsIgnoreCase("help");

      if (enabled5) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "block animation <ZeroDay/Flux/Push/1.8>");
      }
   }
}
