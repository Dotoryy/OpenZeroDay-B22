package intent.zeroday.ui.screen;

import intent.zeroday.ui.widget.GuiCheckboxButton;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

public final class GuiConnectionMask extends GuiScreen {
   private transient GuiCheckboxButton guiCheckboxButton;
   private transient GuiCheckboxButton guiCheckboxButton2;
   private transient GuiCheckboxButton guiCheckboxButton3;
   public transient GuiButton guiButton;
   private transient GuiTextField guiTextField;
   private static int[] intValueArray;
   public static GuiConnectionMask$StateType stateType;
   public static GuiConnectionMask$StateType stateType2;
   private transient GuiScreen guiScreen;
   public static String text = "";

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      if (this.mc.thePlayer != null) {
         this.drawBackground(0);
      }

      this.guiTextField.drawTextBox();
      Gui.gui.processFontRenderer2(this.mc.fontRendererObj, "Connection Mask", this.width / 2, 20.0F, -1);
      Gui.gui
         .processFontRenderer2(
            this.mc.fontRendererObj,
            text.isEmpty()
               ? "No Proxy Loaded"
               : (stateType != null ? stateType.labelText : "") + " " + "Proxy " + text + " Loaded",
            this.width / 2,
            29.0F,
            -1
         );
      if (this.guiTextField.getText().isEmpty()) {
         Gui.gui.processFontRenderer(this.mc.fontRendererObj, "Proxy Combo (e.g. 1.1.1.1:80)", this.width / 2 - 96, 66.0F, -7829368);
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   protected void applyGuiCheckboxButton(GuiCheckboxButton guiCheckboxButton4) {
      for (GuiCheckboxButton guiCheckboxButton5 : this.itemList9) {
         if (guiCheckboxButton5 != guiCheckboxButton4) {
            guiCheckboxButton5.expanded = false;
         } else {
            guiCheckboxButton5.expanded = true;
         }
      }

      this.getGuiConnectionMaskStateType();
   }

   public GuiConnectionMask$StateType getGuiConnectionMaskStateType() {
      for (GuiCheckboxButton guiCheckboxButton6 : this.itemList9) {
         if (guiCheckboxButton6.expanded) {
            switch (guiCheckboxButton6.offsetPx2) {
               case 2:
                  stateType2 = GuiConnectionMask$StateType.SOCKS5;
                  break;
               case 3:
                  stateType2 = GuiConnectionMask$StateType.SOCKS4;
                  break;
               case 4:
                  stateType2 = GuiConnectionMask$StateType.HTTP;
            }
         }
      }

      return stateType2;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      
      

      try {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }

      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void initGui() {
      int value = this.height / 4 + 24;
      
      this.itemList9.clear();
      
      this.buttonList
         .add(
            this.guiButton = new GuiButton(
               0, this.width / 2 - 100, value + 72 + 12, !text.isEmpty() ? "Disconnect" : "Connect"
            )
         );
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, value + 72 + 12 + 24, "Back"));
      this.guiTextField = new GuiTextField(1, this.mc.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
      this.guiCheckboxButton = new GuiCheckboxButton(2, this.width / 2 - 100, 90, 20, 20, "Socks 5", "Proxy");
      this.guiCheckboxButton2 = new GuiCheckboxButton(3, this.width / 2 - 26, 90, 20, 20, "Socks 4", "Proxy");
      this.guiCheckboxButton3 = new GuiCheckboxButton(4, this.width / 2 + 48, 90, 20, 20, "HTTP", "Proxy");
      this.itemList9.add(this.guiCheckboxButton);
      this.itemList9.add(this.guiCheckboxButton2);
      this.itemList9.add(this.guiCheckboxButton3);
      if (stateType2 != null) {
            switch (getIndexArray()[stateType2.ordinal()]) {
               case 1:
                  this.guiCheckboxButton.expanded = true;
                  break;
               case 2:
                  this.guiCheckboxButton2.expanded = true;
                  break;
               case 3:
                  this.guiCheckboxButton3.expanded = true;
            }
         }

         this.guiTextField.setFocused(true);
         Keyboard.enableRepeatEvents(true);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      

      try {
         super.keyTyped(typedChar, keyCode);
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }

      this.guiTextField.textboxKeyTyped(typedChar, keyCode);
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) {
      
      
      switch (guiButton2.id) {
         case 0:
            if (!this.guiTextField.getText().isEmpty() && text.isEmpty()) {
               if (this.guiTextField.getText().matches("(\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3})(?=[^\\d])\\s*:?\\s*(\\d{2,5})")) {
                  text = this.guiTextField.getText();
                  stateType = stateType2;
                  this.guiButton.displayString = "Disconnect";
               }
            } else {
               text = "";
               stateType = null;
               this.guiButton.displayString = "Connect";
            }
            break;
         case 1:
            this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   @Override
   public void updateScreen() {
      this.guiTextField.updateCursorCounter();
   }

   public GuiConnectionMask(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[GuiConnectionMask$StateType.values().length];

      try {
         intValArr[GuiConnectionMask$StateType.HTTP.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[GuiConnectionMask$StateType.SOCKS4.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[GuiConnectionMask$StateType.SOCKS5.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      intValueArray = intValArr;
      return intValArr;
   }
}
