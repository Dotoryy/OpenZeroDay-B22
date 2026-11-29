package intent.zeroday.ui.screen;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import intent.zeroday.wdl.WDLModInfo;

public final class GuiWdlExtensions extends GuiScreen {
   private transient GuiWdlExtensions$GuiReloadGuiListImpl guiReloadGuiListImpl;
   private transient int viewHeight;
   private static int offsetPx;
   private transient GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl;
   private transient int offsetPx2;
   private static int offsetPx3;
   private transient int offsetPx4 = -1;
   private static int offsetPx5;
   private transient GuiScreen guiScreen;
   private transient boolean expanded = false;

   @Override
   public void initGui() {
      
      
      this.viewHeight = this.height - 100;
      this.expanded = false;
      this.guiListExtendedImpl = new GuiWdlExtensions$GuiListExtendedImpl(this);
      this.guiReloadGuiListImpl = new GuiWdlExtensions$GuiReloadGuiListImpl(this);
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      if (guiButton.id == 0) {
         this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   public GuiWdlExtensions(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   static final FontRenderer resolveFontRenderer(GuiWdlExtensions guiWdlExtensions) {
      return guiWdlExtensions.fontRendererObj;
   }

   @Override
   protected void mouseClickMove(int mouseX, int mouseY, int clickedButton, long clickDurationMs) {
      if (this.expanded) {
         this.viewHeight = mouseY - this.offsetPx2;
      }

      if (this.viewHeight < 31) {
         this.viewHeight = 31;
      }

      if (this.viewHeight > this.height - 32 - 8) {
         this.viewHeight = this.height - 32 - 8;
      }
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      
      super.handleMouseInput();
      this.guiListExtendedImpl.handleMouseInput();
      this.guiReloadGuiListImpl.handleMouseInput();
   }

   static final void handleGuiWdlExtensions(GuiWdlExtensions guiWdlExtensions2, WDLModInfo wdlModInfo) {
      
      
      guiWdlExtensions2.updateWDLModInfo(wdlModInfo);
   }

   static final int resolveIndex(GuiWdlExtensions guiWdlExtensions3) {
      return guiWdlExtensions3.offsetPx4;
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      this.expanded = false;
      if (!this.guiListExtendedImpl.mouseReleased(mouseX, mouseY, state)) {
         if (!this.guiReloadGuiListImpl.mouseReleased(mouseX, mouseY, state)) {
            super.mouseReleased(mouseX, mouseY, state);
         }
      }
   }

   static final void handleGuiWdlExtensions2(GuiWdlExtensions guiWdlExtensions4, int value) {
      guiWdlExtensions4.offsetPx4 = value;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      int value = mouseY;
      int value2;
      if (value > this.viewHeight && mouseY < this.viewHeight + 19) {
            this.expanded = true;
            this.offsetPx2 = mouseY - this.viewHeight;
            return;
         }

         value2 = ((this.guiListExtendedImpl.mouseClicked(mouseX, mouseY, mouseButton)) ? 1 : 0);

      int value3 = value2;
      if (value3 != 0) {
            return;
         }

         value2 = ((this.guiReloadGuiListImpl.mouseClicked(mouseX, mouseY, mouseButton)) ? 1 : 0);

      if (value2 == 0) {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      
      int viewHeight = this.viewHeight;
      int value = 56;
      if (this.viewHeight < 56) {
            this.viewHeight = 56;
         }

         viewHeight = this.viewHeight;
         value = this.height - 19 - 32 - 33;

      if (viewHeight > value) {
         this.viewHeight = this.height - 19 - 32 - 33;
      }

      this.guiListExtendedImpl.drawScreen(mouseX, mouseY, partialTicks);
      this.guiReloadGuiListImpl.drawScreen(mouseX, mouseY, partialTicks);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.extensions.title"), this.width / 2, 8.0F, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   static final int resolveIndex2(GuiWdlExtensions guiWdlExtensions5) {
      return guiWdlExtensions5.viewHeight;
   }

   static final Minecraft resolveMinecraft2(GuiWdlExtensions guiWdlExtensions6) {
      return guiWdlExtensions6.mc;
   }

   private void updateWDLModInfo(WDLModInfo wdlModInfo2) {
      
      
      
      this.guiReloadGuiListImpl.updateState();
      if (wdlModInfo2 != null) {
         String str = wdlModInfo2.getString();
         this.guiReloadGuiListImpl.updateString(str);
      }
   }
}
