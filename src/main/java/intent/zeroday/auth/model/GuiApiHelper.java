package intent.zeroday.auth.model;

public final class GuiApiHelper {
   private transient String labelText;

   public GuiApiHelper(String labelText) {
      this.labelText = labelText;
   }

   public String getLabelText() {
      return this.labelText;
   }
}
