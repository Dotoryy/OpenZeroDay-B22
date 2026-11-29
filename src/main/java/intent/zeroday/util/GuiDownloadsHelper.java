package intent.zeroday.util;

public final class GuiDownloadsHelper {
   public transient String labelText;
   public transient String labelText2;

   public String getLabelText() {
      return this.labelText;
   }

   public String getLabelText2() {
      return this.labelText2;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public GuiDownloadsHelper(String labelText2, String labelText) {
      this.labelText2 = labelText2;
      this.labelText = labelText;
   }

   public void setLabelText2(String labelText2) {
      this.labelText2 = labelText2;
   }
}
