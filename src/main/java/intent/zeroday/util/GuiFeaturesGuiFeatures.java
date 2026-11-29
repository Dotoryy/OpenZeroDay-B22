package intent.zeroday.util;

public final class GuiFeaturesGuiFeatures extends GuiFeaturesUtil {
   public transient GuiFeaturesModeType guiFeaturesModeType;
   public transient String labelText;

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public GuiFeaturesGuiFeatures(String labelText, GuiFeaturesModeType guiFeaturesModeType2) {
      this.labelText = labelText;
      this.guiFeaturesModeType = guiFeaturesModeType2;
   }

   public GuiFeaturesModeType getGuiFeaturesModeType() {
      return this.guiFeaturesModeType;
   }

   public String getLabelText() {
      return this.labelText;
   }

   public void setGuiFeaturesModeType(GuiFeaturesModeType guiFeaturesModeType3) {
      this.guiFeaturesModeType = guiFeaturesModeType3;
   }
}
