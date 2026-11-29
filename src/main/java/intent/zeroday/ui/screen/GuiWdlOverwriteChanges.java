package intent.zeroday.ui.screen;

import intent.zeroday.ui.component.GuiCustomApi;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;

public final class GuiWdlOverwriteChanges extends GuiLinkedSubScreen implements GuiCustomApi {
   private transient volatile int offsetPx;
   private transient int offsetPx2;
   private transient String labelText;
   private transient String labelText2;
   private transient volatile boolean hasId = false;
   private transient volatile String labelText3;
   private transient String labelText4;
   private transient int textWidth;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   private transient String labelText5;
   private transient String labelText6;
   private transient int viewWidth;
   private transient int offsetPx3;
   private transient long lastTimeMs;
   private transient volatile String labelText7 = "";
   private transient long lastTimeMs2;
   private transient GuiButton guiButton3;
   private transient String labelText8;
   private transient GuiButton guiButton4;
   private transient volatile int offsetPx4;
   private transient String labelText9;

   @Override
   public void actionPerformed(GuiButton guiButton5) throws IOException {
      
      
      
      if (!this.hasId) {
         if (guiButton5.id == 0) {
            this.hasId = true;
            new GuiWdlOverwriteChanges$ThreadImpl(this, true).start();
         }

         if (guiButton5.id == 1) {
            this.hasId = true;
            new GuiWdlOverwriteChanges$ThreadImpl(this, false).start();
         }

         if (guiButton5.id == 2) {
            WDLManager.activeState2 = true;
            this.mc.displayGuiScreen(null);
            WDLManager.syncStorage();
         }

         if (guiButton5.id == 3) {
            this.mc.displayGuiScreen(null);
         }
      }
   }

   static final void handleGuiWdlOverwriteChanges(GuiWdlOverwriteChanges guiWdlOverwriteChanges, boolean enabled) {
      guiWdlOverwriteChanges.hasId = enabled;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      if (this.hasId) {
         this.drawBackground(0);
         this.processFontRenderer2(this.fontRendererObj, this.labelText, this.width / 2, this.height / 4 - 40, 16777215);
         this.processFontRenderer2(this.fontRendererObj, this.labelText7, this.width / 2, this.height / 4 - 10, 16777215);
         if (this.labelText3 != null) {
            String format = I18n.format("wdl.gui.overwriteChanges.backingUp.progress", this.offsetPx, this.offsetPx4, this.labelText3);
            this.processFontRenderer2(this.fontRendererObj, format, this.width / 2, this.height / 4 + 10, 16777215);
         }
      } else {
         this.drawDefaultBackground();
         GuiSpawnDesktopUtil.renderIndex(32, 22, 0, 0, this.height, this.width);
         this.processFontRenderer2(this.fontRendererObj, this.labelText9, this.width / 2, 8.0F, 16777215);
         this.processFontRenderer2(
            this.fontRendererObj, this.labelText8, this.width / 2, this.height - 8 - this.fontRendererObj.FONT_HEIGHT, 16777215
         );
         processInt14(
            this.viewWidth - 5,
            this.offsetPx2 - 5,
            this.viewWidth + this.textWidth + 5,
            this.offsetPx2 + this.offsetPx3 + 5,
            -1342177280
         );
         this.processFontRenderer2(this.fontRendererObj, this.labelText6, this.width / 2, this.offsetPx2, 16777215);
         this.processFontRenderer2(this.fontRendererObj, this.labelText4, this.width / 2, this.offsetPx2 + this.fontRendererObj.FONT_HEIGHT, 16777215);
         this.processFontRenderer2(this.fontRendererObj, this.labelText5, this.width / 2, this.offsetPx2 + 115, 16777215);
         this.processFontRenderer2(
            this.fontRendererObj, this.labelText2, this.width / 2, this.offsetPx2 + 115 + this.fontRendererObj.FONT_HEIGHT, 16777215
         );
         super.drawScreen(mouseX, mouseY, partialTicks);
         String str = null;
         if (this.guiButton4.isMouseOver()) {
            str = I18n.format("wdl.gui.overwriteChanges.asZip.description");
         } else if (this.guiButton.isMouseOver()) {
            str = I18n.format("wdl.gui.overwriteChanges.asFolder.description");
         } else if (this.guiButton2.isMouseOver()) {
            str = I18n.format("wdl.gui.overwriteChanges.startNow.description");
         } else if (this.guiButton3.isMouseOver()) {
            str = I18n.format("wdl.gui.overwriteChanges.cancel.description");
         }

         GuiSpawnDesktopUtil.handleString(str, this.width, this.height, 48);
      }
   }

   public GuiWdlOverwriteChanges(long lastTimeMs, long lastTimeMs2) {
      this.labelText3 = "";
      this.lastTimeMs = lastTimeMs;
      this.lastTimeMs2 = lastTimeMs2;
   }

   static final Minecraft resolveMinecraft(GuiWdlOverwriteChanges guiWdlOverwriteChanges2) {
      return guiWdlOverwriteChanges2.mc;
   }

   @Override
   public void initGui() {
      
      
      
      this.hasId = false;
      this.labelText9 = I18n.format("wdl.gui.overwriteChanges.title");
      if (this.lastTimeMs != -1L) {
         this.labelText8 = I18n.format("wdl.gui.overwriteChanges.footer", this.lastTimeMs, this.lastTimeMs2);
      } else {
         this.labelText8 = I18n.format("wdl.gui.overwriteChanges.footerNeverSaved", this.lastTimeMs2);
      }

      this.labelText6 = I18n.format("wdl.gui.overwriteChanges.captionTitle");
      this.labelText4 = I18n.format("wdl.gui.overwriteChanges.captionSubtitle");
      this.labelText5 = I18n.format("wdl.gui.overwriteChanges.overwriteWarning1");
      this.labelText2 = I18n.format("wdl.gui.overwriteChanges.overwriteWarning2");
      this.labelText = I18n.format("wdl.gui.overwriteChanges.backingUp.title");
      this.textWidth = this.fontRendererObj.getStringWidth(this.labelText5);
      this.offsetPx3 = 132;
      if (this.textWidth < 200) {
         this.textWidth = 200;
      }

      this.offsetPx2 = 48;
      this.viewWidth = this.width / 2 - this.textWidth / 2;
      int value = this.width / 2 - 100;
      int value2 = this.offsetPx2 + 22;
      this.guiButton4 = new GuiButton(0, value, value2, I18n.format("wdl.gui.overwriteChanges.asZip.name"));
      this.buttonList.add(this.guiButton4);
      value2 += 22;
      this.guiButton = new GuiButton(1, value, value2, I18n.format("wdl.gui.overwriteChanges.asFolder.name"));
      this.buttonList.add(this.guiButton);
      value2 += 22;
      this.guiButton2 = new GuiButton(2, value, value2, I18n.format("wdl.gui.overwriteChanges.startNow.name"));
      this.buttonList.add(this.guiButton2);
      value2 += 22;
      this.guiButton3 = new GuiButton(3, value, value2, I18n.format("wdl.gui.overwriteChanges.cancel.name"));
      this.buttonList.add(this.guiButton3);
      super.initGui();
   }

   @Override
   public void updateIndex(int offsetPx4) {
      this.offsetPx4 = offsetPx4;
      this.offsetPx = 0;
   }

   @Override
   public void updateString(String labelText3) {
      this.offsetPx++;
      this.labelText3 = labelText3;
   }

   static final void handleGuiWdlOverwriteChanges2(GuiWdlOverwriteChanges guiWdlOverwriteChanges3, String str) {
      guiWdlOverwriteChanges3.labelText7 = str;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      if (keyCode != 1) {
         super.keyTyped(typedChar, keyCode);
      }
   }
}
