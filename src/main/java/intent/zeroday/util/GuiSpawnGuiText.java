package intent.zeroday.util;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;

public final class GuiSpawnGuiText extends GuiTextField {
   private transient String text2;

   public GuiSpawnGuiText(int value, FontRenderer font, int value2, int value3, int value4, int value5) {
      super(value, font, value2, value3, value4, value5);
      
      
      this.text2 = "0";
      this.setText("0");
   }

   @Override
   public void setText(String str) {
      

      String str2;
      try {
         str2 = String.valueOf(Integer.parseInt("0" + str));
      } catch (NumberFormatException numberFormatException) {
         str2 = this.text2;
      }

      super.setText(str2);
      this.text2 = str2;
   }

   public int getIndex() {
      
      

      try {
         return Integer.parseInt("0" + this.getText());
      } catch (NumberFormatException numberFormatException2) {
         numberFormatException2.printStackTrace();
         return 0;
      }
   }

   public void updateIndex(int value) {
      
      
      String str = String.valueOf(value);
      this.text2 = str;
      this.setText(str);
   }

   @Override
   public void drawTextBox() {
      
      
      

      try {
         Integer.parseInt("0" + this.getText());
         this.text2 = this.getText();
      } catch (NumberFormatException numberFormatException3) {
         this.setText(this.text2);
      }

      super.drawTextBox();
   }

   @Override
   public String getText() {
      
      
      String str = super.getText();

      try {
         int value = Integer.parseInt("0" + str);
         return String.valueOf(value);
      } catch (NumberFormatException numberFormatException4) {
         this.setText(this.text2);
         return this.text2;
      }
   }
}
