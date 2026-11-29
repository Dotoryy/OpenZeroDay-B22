package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;

public final class GuiServerName extends GuiScreen {
   private transient GuiTextField guiTextField;
   private transient String labelText = null;
   private transient GuiScreen guiScreen;
   private transient GuiServerName$GuiListExtendedImpl guiListExtendedImpl;
   private transient String buttonList2 = "";

   @Override
   public void onGuiClosed() {
      
      
      if (this.guiTextField != null) {
         WDLManager.properties2.setProperty("ServerName", this.guiTextField.getText());
         WDLManager.updateState2();
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiListExtendedImpl.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      super.keyTyped(typedChar, keyCode);
      this.guiTextField.textboxKeyTyped(typedChar, keyCode);
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiListExtendedImpl.handleMouseInput();
   }

   static final Minecraft resolveMinecraft2(GuiServerName guiServerName) {
      return guiServerName.mc;
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      if (guiButton.enabled) {
         if (guiButton.id == 100) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      this.labelText = null;
      this.guiListExtendedImpl.drawScreen(mouseX, mouseY, partialTicks);
      this.processFontRenderer2(this.fontRendererObj, this.buttonList2, this.width / 2, 8.0F, 16777215);
      String format = I18n.format("wdl.gui.wdl.worldname");
      this.processFontRenderer(
         this.fontRendererObj, format, this.guiTextField.xPosition - this.fontRendererObj.getStringWidth(format + " "), 26.0F, 16777215
      );
      this.guiTextField.drawTextBox();
      super.drawScreen(mouseX, mouseY, partialTicks);
      GuiSpawnDesktopUtil.handleString(this.labelText, this.width, this.height, 48);
   }

   public GuiServerName(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void initGui() {
      
      
      
      
      
      
      boolean hasEmpty = WDLManager.hasEmpty;
         if (hasEmpty && WDLManager.worldDownloaderERROR.isEmpty()) {
            this.mc
               .displayGuiScreen(new GuiLinkedWorlds(I18n.format("wdl.gui.multiworldSelect.title.changeOptions"), new GuiServerName$1(this)));
         } else {
            boolean hasProperties2 = WDLManager.hasProperties2;
            if (!hasProperties2) {
               this.mc.displayGuiScreen(new GuiWdlMultiworld(new GuiServerName$2(this)));
            } else {
               this.buttonList.clear();
               this.buttonList2 = I18n.format("wdl.gui.wdl.title", WDLManager.worldDownloaderERROR2.replace('@', ':'));
               boolean empty = WDLManager.properties2.getProperty("ServerName").isEmpty();
               if (empty) {
                  WDLManager.properties2.setProperty("ServerName", WDLManager.getString2());
               }

               this.guiTextField = new GuiTextField(42, this.fontRendererObj, this.width / 2 - 155, 19, 150, 18);
               this.guiTextField.setText(WDLManager.properties2.getProperty("ServerName"));
               this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
               this.guiListExtendedImpl = new GuiServerName$GuiListExtendedImpl(this);
            }
         }
   }

   @Override
   public void updateScreen() {
      
      this.guiTextField.updateCursorCounter();
      super.updateScreen();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      this.guiListExtendedImpl.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
   }

   static final void handleGuiServerName(GuiServerName guiServerName2, String str) {
      guiServerName2.labelText = str;
   }
}
