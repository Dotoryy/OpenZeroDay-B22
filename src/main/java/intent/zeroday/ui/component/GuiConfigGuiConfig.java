package intent.zeroday.ui.component;
import intent.zeroday.auth.model.CloudConfigVisibility;
import intent.zeroday.util.BlockStateExt;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.OptionHelper;
import intent.zeroday.util.OptionHelperUtil;


import intent.zeroday.ui.screen.GuiConfigManager;
import java.io.IOException;

public final class GuiConfigGuiConfig {
   

   public static final void handleString(String str, String str2, GuiConfigModeType guiConfigModeType) throws GuiConfigException, IOException {
      
      
      
      OptionHelperUtil optionHelperUtil = new OptionHelperUtil("e0026d023550ea04a2e863642f4cc6d4");
      OptionHelper optionHelper = optionHelperUtil.getOptionHelper()
         .resolveOptionHelper3(str)
         .resolveOptionHelper5(BlockStateExt.lbnvnryywpvo300574125350)
         .resolveOptionHelper2(CloudConfigVisibility.PUBLIC_TYPE)
         .resolveOptionHelper(guiConfigModeType)
         .resolveOptionHelper6(GuiFalseZeroDevelop.resolveFile(str));
      String str3 = optionHelper.getString();
      GuiConfigManager.labelText = GuiConfigManager.labelText + str3;
   }

   

   
}
