package intent.zeroday.util;

public final class GuiFeaturesGuiHelper extends GuiFeaturesUtil {
   public transient String labelText;

   public String getLabelText() {
      return this.labelText;
   }

   public GuiFeaturesGuiHelper(String labelText) {
      this.labelText = labelText;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }
}
