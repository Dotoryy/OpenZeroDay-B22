package intent.zeroday.ui.screen;

import intent.zeroday.ui.component.GuiCustomApi;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.resources.I18n;

public final class GuiWdlSaveProgress extends GuiLinkedSubScreen implements GuiCustomApi {
   private transient int offsetPx;
   private transient volatile int offsetPx2;
   private transient volatile String labelText = "";
   private transient volatile String labelText2 = "";
   private transient String labelText3;
   private transient volatile int offsetPx3;
   private transient volatile int offsetPx4;
   private transient volatile boolean expanded2 = false;

   public void handleString(String labelText, int offsetPx4) {
      this.labelText = labelText;
      this.offsetPx2++;
      this.labelText2 = "";
      this.offsetPx3 = 0;
      this.offsetPx4 = offsetPx4;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      if (this.expanded2) {
         this.mc.displayGuiScreen(null);
      } else {
         GuiSpawnDesktopUtil.renderIndex(32, 32, 0, 0, this.height, this.width);
         String labelText = this.labelText;
         if (this.offsetPx > 1) {
            labelText = I18n.format("wdl.gui.saveProgress.progressInfo", this.labelText, this.offsetPx2, this.offsetPx);
         }

         String labelText2 = this.labelText2;
         if (this.offsetPx4 > 1) {
            labelText = I18n.format("wdl.gui.saveProgress.progressInfo", this.labelText2, this.offsetPx3, this.offsetPx4);
         }

         this.processFontRenderer2(this.fontRendererObj, this.labelText3, this.width / 2, 8.0F, 16777215);
         this.processFontRenderer2(this.fontRendererObj, labelText, this.width / 2, 100.0F, 16777215);
         if (this.offsetPx4 > 0) {
            this.renderIndex(
               110, 84, 89, this.offsetPx2 * this.offsetPx4 + this.offsetPx3, (this.offsetPx + 1) * this.offsetPx4
            );
         } else {
            this.renderIndex(110, 84, 89, this.offsetPx2, this.offsetPx);
         }

         this.processFontRenderer2(this.fontRendererObj, labelText2, this.width / 2, 130.0F, 16777215);
         this.renderIndex(140, 64, 69, this.offsetPx3, this.offsetPx4);
         super.drawScreen(mouseX, mouseY, partialTicks);
      }
   }

   public GuiWdlSaveProgress(String labelText3, int offsetPx) {
      this.labelText3 = labelText3;
      this.offsetPx = offsetPx;
      this.offsetPx2 = 0;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
   }

   @Override
   public void updateIndex(int offsetPx4) {
      this.offsetPx4 = offsetPx4;
   }

   private void renderIndex(int left, int top, int right, int bottom, int value) {
      
      
      
      if (value != 0) {
         this.mc.getTextureManager().bindTexture(Gui.icons);
         int value2 = bottom * 182 / value;
         int value3 = this.width / 2 - 91;
         this.drawTexturedModalRect(value3, left, 0, top, 182, 5);
         this.drawTexturedModalRect(value3, left, 0, right, value2, 5);
      }
   }

   @Override
   public void updateString(String str) {
      
      this.offsetPx3++;
      this.labelText2 = I18n.format("wdl.saveProgress.backingUp.file", str);
   }

   public void handleString2(String labelText2, int offsetPx3) {
      this.labelText2 = labelText2;
      this.offsetPx3 = offsetPx3;
   }

   public void setOffsetPx3(int offsetPx3) {
      this.offsetPx3 = offsetPx3;
   }

   public void resetState() {
      this.expanded2 = true;
   }
}
