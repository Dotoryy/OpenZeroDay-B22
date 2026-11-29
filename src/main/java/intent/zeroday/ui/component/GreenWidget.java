package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class GreenWidget extends Gui {
   public static ResourceLocation resourceLocation;
   public transient int count = 200;
   public transient int count2;
   private transient int count3;
   private transient int colorRgb;
   public transient boolean active;
   public transient boolean active2;
   public transient int count4 = 20;
   private transient int count5;
   
   public transient String nameText;
   public transient int count6;
   public transient boolean active3;
   
   
   public transient boolean active4;
   public transient boolean hasResourceLocation;
   public transient int count7;
   private transient int count8;

   public void renderMinecraft(Minecraft mcClient, int value, int value2) {
      
      
      
      
      
      
      
      if (this.active2) {
         FontRenderer font = mcClient.fontRendererObj;
         mcClient.getTextureManager().bindTexture(resourceLocation);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.hasResourceLocation = value >= this.count2
            && value2 >= this.count6
            && value < this.count2 + this.count
            && value2 < this.count6 + this.count4;
         int value3 = this.resolveIndex(this.hasResourceLocation);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.blendFunc(770, 771);
         if (!this.active) {
            processInt14(
               this.count2,
               this.count6,
               this.count2 + this.count,
               this.count6 + this.count4,
               1073741824
            );
         } else if (!this.hasResourceLocation) {
            this.count8 = 0;
            this.count3 = 0;
            processInt14(
               this.count2 - 2,
               this.count6 - 2,
               this.count2 + this.count + 2,
               this.count6 + this.count4 + 2,
               -1610612736
            );
            processInt14(
               this.count2 + 1,
               this.count6 + 1,
               this.count2 + this.count - 1,
               this.count6 + this.count4 - 1,
               this.count5 == -15584170
                  ? GuiModernRainbowUtil.resolveColor5(50000000L, 1.0F).getRGB()
                  : (this.count5 == -10140895 ? GuiModernRainbowUtil.resolveColor2(50000000L, 1.0F).getRGB() : this.count5)
            );
         } else {
            this.colorRgb = 0;
            processInt14(
               this.count2 - 2,
               this.count6 - 2,
               this.count2 + this.count + 2,
               this.count6 + this.count4 + 2,
               1879048192
            );
            processInt14(
               this.count2,
               this.count6,
               this.count2 + this.count,
               this.count6 + this.count4,
               this.count5 == -15584170
                  ? GuiModernRainbowUtil.resolveColor5(50000000L, 1.0F).getRGB()
                  : (this.count5 == -10140895 ? GuiModernRainbowUtil.resolveColor2(50000000L, 1.0F).getRGB() : this.count5)
            );
         }

         this.handleMinecraft(mcClient, value, value2);
         
         
         if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Green")) {
            
         } else {
            ZeroDayClient.getIndex();
         }

         if (this.active && !this.hasResourceLocation) {
         }
      }
   }

   public void updateSoundHandler(SoundHandler soundHandler) {
      
      
      
      soundHandler.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
   }

   public boolean isHasResourceLocation() {
      return this.hasResourceLocation;
   }

   protected int resolveIndex(boolean enabled) {
      byte byteData = 1;
      if (this.count3 < 4) {
         this.count3++;
      }

      if (this.colorRgb < 4) {
         this.colorRgb++;
      }

      if (this.active4 && this.count8 < 10) {
         this.count8++;
      } else if (this.count8 == 10) {
         this.active4 = false;
         this.active3 = true;
      }

      if (this.active3 && this.count8 > 0) {
         this.count8--;
      } else if (this.count8 == 0) {
         this.active3 = false;
         this.active4 = true;
      }

      if (!this.active) {
         byteData = 0;
      } else if (enabled) {
         byteData = 2;
      }

      return byteData;
   }

   public GreenWidget(int value, int value2, int value3, int value4) {
      this(value, value2, value3, 200, 20, value4);
   }

   public GreenWidget(int count7, int count2, int count6, int count, int count4, int count5) {
      this.active = true;
      this.active2 = true;
      this.count7 = count7;
      this.count2 = count2;
      this.count6 = count6;
      this.count = count;
      this.count4 = count4;
      this.count5 = count5;
   }

   public int getCount() {
      return this.count;
   }

   public boolean canAcceptMinecraft(Minecraft mcClient2, int value, int value2) {
      return this.active
         && this.active2
         && value >= this.count2
         && value2 >= this.count6
         && value < this.count2 + this.count
         && value2 < this.count6 + this.count4;
   }

   

   public void handleIndex(int value, int value2) {
   }

   public void handleIndex2(int value, int value2) {
   }

   static {
      resourceLocation = new ResourceLocation("textures/gui/widgets.png");
   }




   public void setCount(int count) {
      this.count = count;
   }

   protected void handleMinecraft(Minecraft mcClient3, int value, int value2) {
   }
}
