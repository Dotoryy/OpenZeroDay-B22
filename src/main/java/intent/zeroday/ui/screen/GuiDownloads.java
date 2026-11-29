package intent.zeroday.ui.screen;

import intent.zeroday.alt.AltAccountManager;
import intent.zeroday.ui.widget.GuiCheckboxButton;
import intent.zeroday.auth.model.GuiApiAltsUtil;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.JFileChooser;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

public final class GuiDownloads extends GuiScreen {
   private transient GuiDownloads$ThreadImpl threadImpl;
   public transient GuiButton guiButton;
   private transient GuiScreen guiScreen;
   private transient GuiCheckboxButton guiCheckboxButton;
   private transient GuiTextField guiTextField;
   private transient GuiCheckboxButton guiCheckboxButton2;
   private transient GuiTextField guiTextField2;

   @Override
   protected void applyGuiCheckboxButton(GuiCheckboxButton guiCheckboxButton3) {
      for (GuiCheckboxButton guiCheckboxButton4 : this.itemList9) {
         if (guiCheckboxButton4 != guiCheckboxButton3) {
            guiCheckboxButton4.expanded = false;
         } else {
            guiCheckboxButton4.expanded = true;
         }
      }
   }

   public void updateState() {
      new Thread(this::syncStorage).start();
   }

   @Override
   public void updateScreen() {
      this.guiTextField2.updateCursorCounter();
      this.guiTextField.updateCursorCounter();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   public GuiDownloads(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   private void syncStorage() {
      
      JFileChooser jFileChooser = new JFileChooser();
      jFileChooser.setCurrentDirectory(new File(System.getProperty("user.home"), "Downloads"));
      jFileChooser.setFileFilter(new GuiDownloads$1(this));
      int value = jFileChooser.showOpenDialog(jFileChooser);
      if (value == 0) {
         try {
            for (String str : Files.readAllLines(jFileChooser.getSelectedFile().toPath())) {
               String[] textArr = str.split(":");
               if (textArr.length >= 2) {
                  String str2 = textArr[0];
                  String substring = str.substring(str2.length() + 1);
                  GuiApiAltsUtil.updateAltAccountManager(new AltAccountManager(str2, substring));
               }
            }

            GuiApiAltsUtil.updateState();
         } catch (IOException ioException) {
            ioException.printStackTrace();
         }
      }
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      
      
      if (keyCode == 1) {
         this.mc.displayGuiScreen(this.guiScreen);
      }

      if (typedChar == '\t' && (this.guiTextField2.isFocused() || this.guiTextField.isFocused())) {
         this.guiTextField2.setFocused(!this.guiTextField2.isFocused());
         this.guiTextField.setFocused(!this.guiTextField.isFocused());
      }

      if (typedChar == '\r') {
         this.actionPerformed(this.buttonList.get(0));
      }

      if (keyCode == 15 && !this.guiTextField2.isFocused() && !this.guiTextField.isFocused()) {
         this.guiTextField2.setFocused(true);
      }

      this.guiTextField2.textboxKeyTyped(typedChar, keyCode);
      this.guiTextField.textboxKeyTyped(typedChar, keyCode);
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      if (this.mc.thePlayer != null) {
         this.drawBackground(0);
      }

      if (!this.guiCheckboxButton.expanded) {
         this.guiTextField2.drawTextBox();
      }

      this.guiTextField.drawTextBox();
      Gui.gui.processFontRenderer2(this.mc.fontRendererObj, "Import Alts", this.width / 2, 20.0F, -1);
      Gui.gui
         .processFontRenderer2(
            this.mc.fontRendererObj, this.threadImpl == null ? "\u00a77Standby..." : this.threadImpl.getRetreivingOrderText(), this.width / 2, 29.0F, -1
         );
      if (this.guiTextField2.getText().isEmpty() && !this.guiTextField2.isFocused() && !this.guiCheckboxButton.expanded) {
         Gui.gui
            .processFontRenderer(
               this.mc.fontRendererObj, "Email", this.width / 2 - 96, 96.0F, this.guiTextField2.isEnabled ? -7829368 : -1870100344
            );
      }

      if (this.guiTextField.getText().isEmpty() && !this.guiTextField.isFocused()) {
         Gui.gui
            .processFontRenderer(this.mc.fontRendererObj, "Order Id", this.width / 2 - 96, 66.0F, this.guiTextField.isEnabled ? -7829368 : -1870100344);
      }

      if (this.threadImpl != null && this.threadImpl.expanded) {
         this.threadImpl = null;
      }

      if ((!this.guiTextField2.getText().isEmpty() && !this.guiTextField.getText().isEmpty() || !this.guiCheckboxButton2.expanded)
         && (!this.guiTextField.getText().isEmpty() || !this.guiCheckboxButton.expanded)
         && this.threadImpl == null) {
         this.guiButton.enabled = true;
      } else {
         this.guiButton.enabled = false;
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) {
      
      
      
      
      switch (guiButton2.id) {
         case 0:
            if (this.guiCheckboxButton2.expanded) {
               (this.threadImpl = new GuiDownloads$GuiDownloads$Inner3Impl(this, this.guiTextField2.getText(), this.guiTextField.getText())).start();
            } else if (this.guiCheckboxButton.expanded) {
               (this.threadImpl = new GuiDownloads$GuiDownloads$ThreadImplImpl(this, this.guiTextField.getText())).start();
            }
            break;
         case 1:
            this.mc.displayGuiScreen(this.guiScreen);
         case 2:
         default:
            break;
         case 3:
            this.updateState();
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      
      

      try {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }

      this.guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void initGui() {
      int value = this.height / 4 + 24;
      this.itemList9.clear();
      this.buttonList.add(this.guiButton = new GuiButton(0, this.width / 2 - 100, value + 72 + 12, 97, 20, "Download"));
      this.buttonList.add(new GuiButton(3, this.width / 2 + 3, value + 72 + 12, 97, 20, "From File"));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, value + 72 + 12 + 24, "Back"));
      this.guiTextField2 = new GuiTextField(1, this.mc.fontRendererObj, this.width / 2 - 100, 90, 200, 20);
      this.guiTextField = new GuiTextField(1, this.mc.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
      this.itemList9.add(this.guiCheckboxButton2 = new GuiCheckboxButton(2, this.width / 2 - 100, 120, 20, 20, "Alts.Top", "Retreive Alt List"));
      this.itemList9.add(this.guiCheckboxButton = new GuiCheckboxButton(3, this.width / 2 + 2, 120, 20, 20, "The Altening", "Retreive Alt List"));
      this.guiCheckboxButton2.expanded = true;
      Keyboard.enableRepeatEvents(true);
   }
}
