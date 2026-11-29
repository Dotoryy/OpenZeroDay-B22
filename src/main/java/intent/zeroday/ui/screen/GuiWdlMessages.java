package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.resources.I18n;

public final class GuiWdlMessages extends GuiScreen {
   private transient GuiButton guiButton;
   private transient GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl;
   private transient String labelText = null;
   private transient GuiButton guiButton2;
   private transient GuiScreen guiScreen;

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      if (!this.guiListExtendedImpl.mouseClicked(mouseX, mouseY, mouseButton)) {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.labelText = null;
      this.drawDefaultBackground();
      this.guiListExtendedImpl.drawScreen(mouseX, mouseY, partialTicks);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.messages.message.title"), this.width / 2, 8.0F, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
      if (this.labelText != null) {
         GuiSpawnDesktopUtil.handleString(this.labelText, this.width, this.height, 48);
      } else if (this.guiButton.isMouseOver()) {
         GuiSpawnDesktopUtil.handleString(I18n.format("wdl.gui.messages.all.description"), this.width, this.height, 48);
      } else if (this.guiButton2.isMouseOver()) {
         GuiSpawnDesktopUtil.handleString(I18n.format("wdl.gui.messages.reset.description"), this.width, this.height, 48);
      }
   }

   static final FontRenderer resolveFontRenderer(GuiWdlMessages guiWdlMessages) {
      return guiWdlMessages.fontRendererObj;
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiListExtendedImpl.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   static final Minecraft resolveMinecraft2(GuiWdlMessages guiWdlMessages2) {
      return guiWdlMessages2.mc;
   }

   @Override
   public void onGuiClosed() {
      
      WDLManager.updateState2();
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiListExtendedImpl.handleMouseInput();
   }

   @Override
   public void initGui() {
      
      
      this.guiButton = new GuiButton(100, this.width / 2 - 155, 18, 150, 20, this.getString());
      this.buttonList.add(this.guiButton);
      this.guiButton2 = new GuiButton(101, this.width / 2 + 5, 18, 150, 20, I18n.format("wdl.gui.messages.reset"));
      this.buttonList.add(this.guiButton2);
      this.guiListExtendedImpl = new GuiWdlMessages$GuiListExtendedImpl(this);
      this.buttonList.add(new GuiButton(102, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   @Override
   public void confirmClicked(boolean enabled, int value) {
      
      
      if (enabled && value == 101) {
         WdlEntityTypeAnd.updateState2();
      }

      this.mc.displayGuiScreen(this);
   }

   private String getString() {
      
      
      return I18n.format("wdl.gui.messages.all." + WdlEntityTypeAnd.hasProperty);
   }

   public GuiWdlMessages(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void actionPerformed(GuiButton guiButton3) throws IOException {
      
      
      
      
      if (guiButton3.enabled) {
         if (guiButton3.id == 100) {
            WdlEntityTypeAnd.hasProperty ^= true;
            WDLManager.properties2.setProperty("Messages.enableAll", Boolean.toString(WdlEntityTypeAnd.hasProperty));
            guiButton3.displayString = this.getString();
         } else if (guiButton3.id == 101) {
            this.mc
               .displayGuiScreen(
                  new GuiYesNo(
                     this, I18n.format("wdl.gui.messages.reset.confirm.title"), I18n.format("wdl.gui.messages.reset.confirm.subtitle"), 101
                  )
               );
         } else if (guiButton3.id == 102) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   static final void handleGuiWdlMessages(GuiWdlMessages guiWdlMessages3, String str) {
      guiWdlMessages3.labelText = str;
   }
}
