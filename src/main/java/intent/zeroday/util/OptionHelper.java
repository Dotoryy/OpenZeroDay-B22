package intent.zeroday.util;
import intent.zeroday.auth.model.CloudConfigVisibility;
import intent.zeroday.ui.component.GuiConfigException;
import intent.zeroday.ui.component.GuiConfigModeType;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public final class OptionHelper {
   private transient File dataFile;
   private transient OptionHelperUtil optionHelperUtil;
   private transient GuiConfigModeType guiConfigModeType;
   private transient String nameText;
   private transient BlockStateExt blockStateExt;
   private transient CloudConfigVisibility cloudConfigVisibility = CloudConfigVisibility.PUBLIC_TYPE;
   private transient ResultsHelper resultsHelper;
   private transient String nameText2;

   public OptionHelper resolveOptionHelper(GuiConfigModeType guiConfigModeType2) {
      this.guiConfigModeType = guiConfigModeType2;
      return this;
   }

   public OptionHelper(OptionHelperUtil optionHelperUtil2) {
      this.guiConfigModeType = GuiConfigModeType.gMZV3AYRhqbS;
      this.optionHelperUtil = optionHelperUtil2;
   }

   public OptionHelper resolveOptionHelper2(CloudConfigVisibility cloudConfigVisibility) {
      this.cloudConfigVisibility = cloudConfigVisibility;
      return this;
   }

   public String getString() throws GuiConfigException, IOException {
      
      
      
      HttpUtilExt httpUtilExt = this.optionHelperUtil.getHttpUtilExt();
      httpUtilExt.resolveHttpUtilExt("api_option", "paste");
      if (this.nameText2 != null) {
         httpUtilExt.resolveHttpUtilExt("api_paste_code", this.nameText2);
      } else if (this.dataFile != null) {
         StringBuffer stringBuffer = new StringBuffer();
         BufferedReader bufferedReader = new BufferedReader(new FileReader(this.dataFile));

         while (bufferedReader.ready()) {
            stringBuffer.append(bufferedReader.readLine() + "\n");
         }

         bufferedReader.close();
         httpUtilExt.resolveHttpUtilExt("api_paste_code", stringBuffer.toString());
      }

      if (this.nameText != null) {
         httpUtilExt.resolveHttpUtilExt("api_paste_name", this.nameText);
      }

      if (this.blockStateExt != null) {
         httpUtilExt.resolveHttpUtilExt("api_paste_format", this.blockStateExt.getNameText());
      }

      httpUtilExt.resolveHttpUtilExt("api_paste_expire_date", this.guiConfigModeType.getLabelText());
      httpUtilExt.resolveHttpUtilExt("api_paste_private", this.cloudConfigVisibility.getCount());
      if (this.resultsHelper != null) {
         httpUtilExt.resolveHttpUtilExt("api_user_key", this.resultsHelper.getApiUserText());
      }

      return httpUtilExt.getStringArray()[0];
   }

   public OptionHelper resolveOptionHelper3(String nameText) {
      this.nameText = nameText;
      return this;
   }

   public OptionHelper resolveOptionHelper4(String nameText2) {
      this.nameText2 = nameText2;
      return this;
   }

   public OptionHelper resolveOptionHelper5(BlockStateExt blockStateExt2) {
      this.blockStateExt = blockStateExt2;
      return this;
   }

   public OptionHelper resolveOptionHelper6(File file) {
      this.dataFile = file;
      return this;
   }

   protected OptionHelper resolveOptionHelper7(ResultsHelper resultsHelper2) {
      this.resultsHelper = resultsHelper2;
      return this;
   }
}
