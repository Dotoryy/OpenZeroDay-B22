package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.util.AutoSettingsConfigurationUtil;

public final class CubecraftCommand extends Command {
   
   
   
   public static float factor = 5.0F;

   @Override
   public String getDescription(long timestampMs) {
      return "Change all module settings to cubecraft standards";
   }

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "cubecraft";
   }

   @Override
   public String getName() {
      return "cubecraft";
   }

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      
      ZeroDayClient.updateString2("Downloading latest configuration from cloud...");
      AutoSettingsConfigurationUtil.updateString("https://intent.store/zeroday/ZeroDayProfiles/cubecraft");

      for (Module module2 : ZeroDayClient.getModules()) {
         if (!module2.entries3.contains(Module$StateType.CUBECRAFT) && !module2.entries3.isEmpty() && module2.isEnabled()) {
            module2.toggle();
         }
      }

      CommandManager.updateState2();
   }

   

   
}
