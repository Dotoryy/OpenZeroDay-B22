package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.ghost.HitBoxes;
import intent.zeroday.ui.component.GuiZeroUtil;

public final class HitboxesCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hitboxes <sizeIncrease> | preferably 0.2 - 0.4";
   }

   @Override
   public String getName() {
      return "hitboxes";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change Hitbox settings";
   }

   

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      ((HitBoxes)ZeroDayClient.resolveModule("HitBoxes")).expansionSetting.setValue(Float.parseFloat(textArr[0]));
      enabled = true;
      
      ZeroDayClient.updateString2("HitBox Size Increase: " + GuiZeroUtil.transformAngle(Float.parseFloat(textArr[0]), 1));
      CommandManager.updateState2();
      boolean enabled2 = enabled;
      if (!enabled) {
            ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hitboxes <sizeIncrease> | preferably 0.2 - 0.4");
         }

         enabled2 = textArr[0].equalsIgnoreCase("help");

      if (enabled2) {
         ZeroDayClient.updateString2("Usage: " + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "hitboxes <sizeIncrease> | preferably 0.2 - 0.4");
      }
   }
}
