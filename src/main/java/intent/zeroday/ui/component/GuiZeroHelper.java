package intent.zeroday.ui.component;

public final class GuiZeroHelper {
   public transient String labelText;
   public transient String labelText2;

   public String getLabelText2() {
      return this.labelText2;
   }

   public void setLabelText2(String labelText2) {
      this.labelText2 = labelText2;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public String getLabelText() {
      return this.labelText;
   }

   public GuiZeroHelper(String labelText, String labelText2) {
      this.labelText = labelText;
      this.labelText2 = labelText2;
   }
}
