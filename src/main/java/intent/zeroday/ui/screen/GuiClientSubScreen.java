package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.GameSettingsExt;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiClientSubScreen extends GuiScreen {
   private transient boolean hasEventY;
   private transient int offsetPx;
   private transient GuiClientApiHelper guiClientApiHelper;
   private transient int offsetPx2;
   private transient int offsetPx3;
   private transient boolean expanded;
   private transient int offsetPx4;
   private transient int offsetPx5;
   public transient boolean hasEventKey;
   private transient int offsetPx6;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      GL11.glDisable(2929);
      GL11.glEnable(3553);
      this.guiClientApiHelper
         .draw(
            this.resolveDistance2(this.offsetPx4),
            this.resolveDistance(this.offsetPx3 + this.offsetPx2),
            this.resolveDistance2(this.offsetPx + this.offsetPx4),
            this.resolveDistance(this.offsetPx2)
         );
      if (this.hasEventY && !this.expanded && mouseX != 0 && mouseY != 0) {
         this.offsetPx4 = mouseX * 2 + this.offsetPx6;
         this.offsetPx2 = mouseY * 2 + this.offsetPx5;
      }

      if (this.expanded && mouseX != 0 && mouseY != 0) {
         int offsetPx = mouseX * 2 - this.offsetPx4;
         int offsetPx3 = mouseY * 2 - this.offsetPx2;
         if (offsetPx >= 32 && offsetPx3 >= 18) {
            if (offsetPx3 >= offsetPx) {
               double offsetPx2 = offsetPx3 * (1.7777777777777777);
               this.offsetPx = (int)offsetPx2;
               this.offsetPx3 = offsetPx3;
            } else {
               double offsetPx4 = offsetPx * (0.5625);
               this.offsetPx = offsetPx;
               this.offsetPx3 = (int)offsetPx4;
            }
         }
      }

      if (this.hasEventKey) {
         Tessellator tessellator = Tessellator.getInstance();
         WorldRenderer worldRenderer = tessellator.getWorldRenderer();
         worldRenderer.begin(2, DefaultVertexFormats.POSITION_COLOR);
         worldRenderer.pos(
               this.resolveDistance2(this.offsetPx4 + this.offsetPx),
               this.resolveDistance(this.offsetPx2 + this.offsetPx3),
               0.0
            )
            .color(255, 255, 255, 255)
            .endVertex();
         worldRenderer.pos(
               this.resolveDistance2(this.offsetPx4 + this.offsetPx + 10),
               this.resolveDistance(this.offsetPx2 + this.offsetPx3),
               0.0
            )
            .color(255, 255, 255, 255)
            .endVertex();
         worldRenderer.pos(
               this.resolveDistance2(this.offsetPx4 + this.offsetPx + 10),
               this.resolveDistance(this.offsetPx2 + this.offsetPx3 + 10),
               0.0
            )
            .color(255, 255, 255, 255)
            .endVertex();
         worldRenderer.pos(
               this.resolveDistance2(this.offsetPx4 + this.offsetPx),
               this.resolveDistance(this.offsetPx2 + this.offsetPx3 + 10),
               0.0
            )
            .color(255, 255, 255, 255)
            .endVertex();
         tessellator.draw();
      }

      GL11.glEnable(2929);
   }

   public GuiClientSubScreen(GuiClientApiHelper guiClientApiHelper2, String str) {
      super();
      
      this.offsetPx = 320;
      this.offsetPx3 = 180;
      this.offsetPx4 = 10;
      this.offsetPx2 = 10;
      this.offsetPx6 = 0;
      this.offsetPx5 = 0;
      this.hasEventY = false;
      this.expanded = false;
      this.hasEventKey = true;
      this.guiClientApiHelper = guiClientApiHelper2;
      if (str != null) {
         guiClientApiHelper2.loadURL("https://www.youtube.com/embed/" + str + "?autoplay=1");
      }

      guiClientApiHelper2.resize(this.offsetPx, this.offsetPx3);
   }

   public double resolveDistance(int value) {
      return (double)value / this.mc.displayHeight * super.height;
   }

   public double resolveDistance2(int value) {
      return (double)value / this.mc.displayWidth * super.width;
   }

   @Override
   public void handleInput() {
      
      

      while (Keyboard.next()) {
         if (Keyboard.getEventKey() == 1) {
            this.hasEventKey = false;
            GameSettingsExt.gameSettingsExt.guiClientSubScreen = this;
            this.guiClientApiHelper.injectMouseMove(-10, -10, 0, true);
            this.mc.displayGuiScreen(null);
            return;
         }
      }

      while (Mouse.next()) {
         int eventButton = Mouse.getEventButton();
         boolean eventButtonState = Mouse.getEventButtonState();
         int eventX = Mouse.getEventX();
         int value = this.mc.displayHeight - Mouse.getEventY();
         if (eventX >= this.offsetPx4
            && value >= this.offsetPx2
            && eventX < this.offsetPx4 + this.offsetPx
            && value < this.offsetPx2 + this.offsetPx3) {
            this.guiClientApiHelper.injectMouseMove(eventX - this.offsetPx4, value - this.offsetPx2, 0, false);
         }

         if (eventButton == 1
            && eventButtonState
            && eventX >= this.offsetPx4
            && value >= this.offsetPx2
            && eventX < this.offsetPx4 + this.offsetPx
            && value < this.offsetPx2 + this.offsetPx3) {
            this.guiClientApiHelper.injectMouseMove(eventX - this.offsetPx4, value - this.offsetPx2, 0, false);
            this.guiClientApiHelper.injectMouseButton(eventX - this.offsetPx4, value - this.offsetPx2, 0, 1, true, 1);
            this.guiClientApiHelper.injectMouseButton(eventX - this.offsetPx4, value - this.offsetPx2, 0, 1, false, 1);
         } else if (this.hasEventY) {
            if (eventButton == 0 && !eventButtonState) {
               this.hasEventY = false;
            } else {
               this.offsetPx4 = eventX + this.offsetPx6;
               this.offsetPx2 = value + this.offsetPx5;
            }
         } else if (this.expanded) {
            if (eventButton == 0 && !eventButtonState) {
               this.expanded = false;
               this.guiClientApiHelper.resize(this.offsetPx, this.offsetPx3);
            } else {
               int offsetPx = eventX - this.offsetPx4;
               int offsetPx3 = value - this.offsetPx2;
               if (offsetPx >= 32 && offsetPx3 >= 18) {
                  if (offsetPx3 >= offsetPx) {
                     double offsetPx2 = offsetPx3 * (1.7777777777777777);
                     this.offsetPx = (int)offsetPx2;
                     this.offsetPx3 = offsetPx3;
                  } else {
                     double offsetPx4 = offsetPx * (0.5625);
                     this.offsetPx = offsetPx;
                     this.offsetPx3 = (int)offsetPx4;
                  }
               }
            }
         } else if (eventButtonState
            && eventButton == 0
            && eventX >= this.offsetPx4
            && value >= this.offsetPx2
            && eventX < this.offsetPx4 + this.offsetPx
            && value < this.offsetPx2 + this.offsetPx3) {
            this.hasEventY = true;
            this.offsetPx6 = this.offsetPx4 - eventX;
            this.offsetPx5 = this.offsetPx2 - value;
         } else if (eventButtonState
            && eventButton == 0
            && eventX >= this.offsetPx4 + this.offsetPx
            && value >= this.offsetPx2 + this.offsetPx3
            && eventX < this.offsetPx4 + this.offsetPx + 10
            && value < this.offsetPx2 + this.offsetPx3 + 10) {
            this.expanded = true;
         }
      }
   }
}
