package intent.zeroday.ui.widget;

import intent.zeroday.ZeroDayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public final class GuiCheckboxButton extends Gui {
   public transient boolean expanded;
   public transient boolean expanded2;
   public transient boolean expanded3;
   private transient float renderPos = 160.0F;
   public transient boolean expanded4;
   public transient float renderPos2;
   private transient float renderPos3;
   protected transient int offsetPx;
   private transient float renderPos4;
   public transient int offsetPx2;
   public transient int offsetPx3;
   
   public transient String labelText;
   
   
   private transient float renderPos5;
   public transient boolean expanded5;
   public transient int offsetPx4;
   public transient String labelText2;
   private transient float renderPos6;
   private transient int offsetPx5;
   protected transient int offsetPx6 = 20;
   protected transient boolean hasResourceLocation;
   protected static ResourceLocation resourceLocation;

   public void setOffsetPx6(int offsetPx6) {
      this.offsetPx6 = offsetPx6;
   }

   public boolean isHasResourceLocation() {
      return this.hasResourceLocation;
   }

   protected void handleMinecraft(Minecraft mcClient, int value, int value2) {
   }

   

   public boolean canAcceptMinecraft(Minecraft mcClient2, int value, int value2) {
      return this.expanded2
         && this.expanded5
         && value >= this.offsetPx3
         && value2 >= this.offsetPx4
         && value < this.offsetPx3 + this.offsetPx6
         && value2 < this.offsetPx4 + this.offsetPx;
   }

   public GuiCheckboxButton(int offsetPx2, int offsetPx3, int offsetPx4, int offsetPx6, int offsetPx, String labelText, String labelText2) {
      this.offsetPx = 20;
      this.expanded2 = true;
      this.expanded5 = true;
      this.offsetPx2 = offsetPx2;
      this.offsetPx3 = offsetPx3;
      this.offsetPx4 = offsetPx4;
      this.offsetPx6 = offsetPx6;
      this.offsetPx = offsetPx;
      this.labelText = labelText;
      this.labelText2 = labelText2;
      this.renderPos = 160.0F;
   }

   public void updateSoundHandler(SoundHandler soundHandler) {
      
      
      
      soundHandler.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
   }

   public void handleIndex(int value, int value2) {
   }

   public void renderMinecraft(Minecraft mcClient3, int value, int value2) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).showGUISetting.isEnabled()) {
         if (this.expanded5) {
            FontRenderer font = mcClient3.fontRendererObj;
            mcClient3.getTextureManager().bindTexture(resourceLocation);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.hasResourceLocation = value >= this.offsetPx3
               && value2 >= this.offsetPx4
               && value < this.offsetPx3 + this.offsetPx6
               && value2 < this.offsetPx4 + this.offsetPx;
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.blendFunc(770, 771);
            if (!this.expanded2) {
               processInt14(
                  this.offsetPx3,
                  this.offsetPx4,
                  this.offsetPx3 + this.offsetPx6,
                  this.offsetPx4 + this.offsetPx,
                  -1610612736
               );
            } else if (!this.hasResourceLocation) {
               this.offsetPx5 = 0;
               this.renderPos6 = 0.0F;
               this.renderPos5 = 0.0F;
               if (this.expanded) {
                  processInt14(
                     this.offsetPx3 - 2,
                     this.offsetPx4 - 2,
                     this.offsetPx3 + this.offsetPx6 + 2,
                     this.offsetPx4 + this.offsetPx + 2,
                     -1610612736
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 1),
                     (double)(this.offsetPx4 + 1),
                     (double)(this.offsetPx3 + this.offsetPx6 - 1),
                     (double)(this.offsetPx4 + this.offsetPx - 1),
                     -1
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 3),
                     (double)(this.offsetPx4 + 3),
                     (double)(this.offsetPx3 + this.offsetPx6 - 3),
                     (double)(this.offsetPx4 + this.offsetPx - 3),
                     -16777216
                  );
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.enableBlend();
                  mcClient3.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/check mark.png"));
                  Gui.processDouble10(
                     this.offsetPx3 - 2, this.offsetPx4 - 2, 0.0, 0.0, 24.0, 24.0, 24.0, 24.0
                  );
               } else {
                  processInt14(
                     this.offsetPx3 - 2,
                     this.offsetPx4 - 2,
                     this.offsetPx3 + this.offsetPx6 + 2,
                     this.offsetPx4 + this.offsetPx + 2,
                     -1610612736
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 1),
                     (double)(this.offsetPx4 + 1),
                     (double)(this.offsetPx3 + this.offsetPx6 - 1),
                     (double)(this.offsetPx4 + this.offsetPx - 1),
                     -1862270977
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 3),
                     (double)(this.offsetPx4 + 3),
                     (double)(this.offsetPx3 + this.offsetPx6 - 3),
                     (double)(this.offsetPx4 + this.offsetPx - 3),
                     -16777216
                  );
               }
            } else {
               float amountF = this.renderPos6 * mcClient3.timer.elapsedPartialTicks + this.renderPos3 * (1.0F - mcClient3.timer.elapsedPartialTicks);
               float amountF2 = this.renderPos5 * mcClient3.timer.elapsedPartialTicks + this.renderPos4 * (1.0F - mcClient3.timer.elapsedPartialTicks);
               if (this.renderPos5 == this.renderPos4) {
                  amountF2 = this.renderPos5;
               }

               if (this.renderPos6 == this.renderPos3) {
                  amountF = this.renderPos6;
               }

               if (this.isHasResourceLocation() && Mouse.getEventButtonState()) {
                  processInt14(
                     this.offsetPx3 - 2,
                     this.offsetPx4 - 2,
                     this.offsetPx3 + this.offsetPx6 + 2,
                     this.offsetPx4 + this.offsetPx + 2,
                     -1610612736
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 2),
                     (double)(this.offsetPx4 + 2),
                     (double)(this.offsetPx3 + this.offsetPx6 - 2),
                     (double)(this.offsetPx4 + this.offsetPx - 2),
                     -1
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 4),
                     (double)(this.offsetPx4 + 4),
                     (double)(this.offsetPx3 + this.offsetPx6 - 4),
                     (double)(this.offsetPx4 + this.offsetPx - 4),
                     -16777216
                  );
                  if (this.expanded) {
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     GlStateManager.enableBlend();
                     mcClient3.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/check mark.png"));
                     Gui.processDouble10(
                        this.offsetPx3 - 2, this.offsetPx4 - 2, 0.0, 0.0, 24.0, 24.0, 24.0, 24.0
                     );
                  }
               } else {
                  processDouble9(
                     (double)(this.offsetPx3 - 2),
                     (double)(this.offsetPx4 - 2),
                     (double)(this.offsetPx3 + this.offsetPx6 + 2),
                     (double)(this.offsetPx4 + this.offsetPx + 2),
                     -1879048192
                  );
                  processDouble9(
                     (double)this.offsetPx3,
                     (double)this.offsetPx4,
                     (double)(this.offsetPx3 + this.offsetPx6),
                     (double)(this.offsetPx4 + this.offsetPx),
                     -1
                  );
                  processDouble9(
                     (double)(this.offsetPx3 + 2),
                     (double)(this.offsetPx4 + 2),
                     (double)(this.offsetPx3 + this.offsetPx6 - 2),
                     (double)(this.offsetPx4 + this.offsetPx - 2),
                     -16777216
                  );
                  if (this.expanded) {
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     GlStateManager.enableBlend();
                     mcClient3.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/check mark.png"));
                     Gui.processDouble10(
                        this.offsetPx3 - 2, this.offsetPx4 - 2, 0.0, 0.0, 24.0, 24.0, 24.0, 24.0
                     );
                  }
               }

               processDouble9(
                  this.offsetPx3 - amountF + this.offsetPx6 / 2 - 2.0F,
                  this.offsetPx4 + this.offsetPx,
                  this.offsetPx3 + this.offsetPx6 / 2 + amountF + 2.0F,
                  this.offsetPx4 + this.offsetPx + amountF2 / 5.0F,
                  -1
               );
            }

            this.handleMinecraft(mcClient3, value, value2);
            
            
            int value3 = ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Green")
               ? -6684928
               : ZeroDayClient.getIndex();
            if (!this.expanded2) {
               value3 = 10526880;
            } else if (!this.hasResourceLocation) {
               value3 = 14737632;
            }

            if (this.labelText2 != null) {
               Gui.gui
                  .processFontRenderer(
                     font,
                     this.labelText,
                     this.offsetPx3 + this.offsetPx6 / 2 + 16,
                     this.offsetPx4 + (this.offsetPx - 8) / 2 - 5 + 1.5F,
                     value3
                  );
               GlStateManager.pushMatrix();
               GlStateManager.scale(0.8, 0.8, 0.8);
               Gui.gui
                  .processFontRenderer(
                     font,
                     this.labelText2,
                     (int)((this.offsetPx3 + this.offsetPx6 / 2) * (1.25)) + 22,
                     (int)((this.offsetPx4 + (this.offsetPx - 8) / 2 + 5) * (1.25)) + 1.5F,
                     !this.hasResourceLocation ? -5592406 : value3
                  );
               GlStateManager.scale(1.0F, 1.0F, 1.0F);
               GlStateManager.popMatrix();
            } else {
               Gui.gui
                  .processFontRenderer(
                     font,
                     this.labelText,
                     this.offsetPx3 + this.offsetPx6 / 2 + 16,
                     this.offsetPx4 + (this.offsetPx - 8) / 2,
                     value3
                  );
            }
         }
      } else if (this.expanded5) {
         FontRenderer font2 = mcClient3.fontRendererObj;
         mcClient3.getTextureManager().bindTexture(resourceLocation);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.hasResourceLocation = value >= this.offsetPx3
            && value2 >= this.offsetPx4
            && value < this.offsetPx3 + this.offsetPx6
            && value2 < this.offsetPx4 + this.offsetPx;
         int value4 = this.resolveIndex(this.hasResourceLocation);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.blendFunc(770, 771);
         this.drawTexturedModalRect(this.offsetPx3, this.offsetPx4, 0, 46 + value4 * 20, this.offsetPx6 / 2, this.offsetPx);
         this.drawTexturedModalRect(
            this.offsetPx3 + this.offsetPx6 / 2,
            this.offsetPx4,
            200 - this.offsetPx6 / 2,
            46 + value4 * 20,
            this.offsetPx6 / 2,
            this.offsetPx
         );
         this.handleMinecraft(mcClient3, value, value2);
         int value5 = 14737632;
         if (!this.expanded2) {
            value5 = 10526880;
         } else if (this.hasResourceLocation) {
            value5 = 16777120;
         }

         Gui.gui
            .processFontRenderer2(
               font2,
               this.labelText,
               this.offsetPx3 + this.offsetPx6 / 2,
               this.offsetPx4 + (this.offsetPx - 8) / 2,
               value5
            );
      }
   }

   protected int resolveIndex(boolean enabled) {
      byte byteData = 1;
      if (!this.expanded2) {
         byteData = 0;
      } else if (enabled) {
         byteData = 2;
      }

      return byteData;
   }

   static {
      resourceLocation = new ResourceLocation("textures/gui/widgets.png");
   }




   public int getOffsetPx6() {
      return this.offsetPx6;
   }

   public void handleIndex2(int value, int value2) {
   }

   public void updateAngle(float amountF) {
      if (this.expanded5) {
         this.renderPos2 = this.renderPos;
         if (this.hasResourceLocation && this.renderPos > 90.0F) {
            this.renderPos = this.renderPos - this.renderPos / 10.0F;
         }

         if (!this.hasResourceLocation && this.renderPos < 160.0F) {
            this.renderPos = this.renderPos + this.renderPos / 10.0F;
         }

         this.renderPos3 = this.renderPos6;
         this.renderPos4 = this.renderPos5;
         if (this.renderPos6 < this.offsetPx6 / 2) {
            this.renderPos6 = this.renderPos6 + ((this.offsetPx6 / 2 - this.renderPos6) / 5.0F + 0.05F);
         }

         if (this.renderPos5 < 10.0F) {
            this.renderPos5 = this.renderPos5 + ((10.0F - this.renderPos5) / 5.0F + 0.1F);
         }

         if (this.expanded3 && this.offsetPx5 < 10) {
            this.offsetPx5++;
         } else if (this.offsetPx5 == 10) {
            this.expanded3 = false;
            this.expanded4 = true;
         }

         if (this.expanded4 && this.offsetPx5 > 0) {
            this.offsetPx5--;
         } else if (this.offsetPx5 == 0) {
            this.expanded4 = false;
            this.expanded3 = true;
         }
      }
   }

   public GuiCheckboxButton(int offsetPx2, int offsetPx3, int offsetPx4, int offsetPx6, int offsetPx, String labelText) {
      this.offsetPx = 20;
      this.expanded2 = true;
      this.expanded5 = true;
      this.offsetPx2 = offsetPx2;
      this.offsetPx3 = offsetPx3;
      this.offsetPx4 = offsetPx4;
      this.offsetPx6 = offsetPx6;
      this.offsetPx = offsetPx;
      this.labelText = labelText;
      this.renderPos = 160.0F;
   }

   public GuiCheckboxButton(int posX, int posY, int posZ, String str) {
      this(posX, posY, posZ, 20, 20, str);
   }
}
