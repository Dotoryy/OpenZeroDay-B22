package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.util.AutoSettingsConfigurationUtil;

public final class MineplexCommand extends Command {
   public static float factor;
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "mineplex";
   }

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      ZeroDayClient.updateString2("Downloading latest configuration from cloud...");
      AutoSettingsConfigurationUtil.updateString("https://intent.store/zeroday/ZeroDayProfiles/mineplex");

      for (Module module2 : ZeroDayClient.getModules()) {
         if (!module2.entries3.contains(Module$StateType.GWEN) && !module2.entries3.isEmpty() && module2.isEnabled()) {
            module2.toggle();
         }
      }

      CommandManager.updateState2();
   }

   

   @Override
   public String getDescription(long timestampMs) {
      return "Change all module settings to mineplex standards";
   }

   @Override
   public String getName() {
      return "mineplex";
   }

   static {
      factor = 5.0F;
   }




   
}
