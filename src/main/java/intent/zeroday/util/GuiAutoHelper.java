package intent.zeroday.util;

public final class GuiAutoHelper {
   public transient String labelText;
   public transient int[][] intValueArray;

   public void setIntValueArray(int[][] intValArr) {
      this.intValueArray = intValArr;
   }

   public int[][] getIntValueArray() {
      return this.intValueArray;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public String getLabelText() {
      return this.labelText;
   }

   public GuiAutoHelper(String labelText, int[][] intValArr2) {
      this.labelText = labelText;
      this.intValueArray = intValArr2;
   }
}
