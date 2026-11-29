package intent.zeroday.util;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public final class RainbowHelperBooleanSetting extends GuiClickHelper {
   private transient BooleanSetting booleanSetting;
   private transient int guiClickAnimationTimer;
   private transient int guiClickAnimationTimer2;
   private transient boolean active;
   private transient int count;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   private transient GuiZeroClickGUI guiZeroClickGUI;

   @Override
   public void resetState() {
      
      
      
      
      
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      if (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92()
            + this.guiZeroClickGUI.guiClickAnimationTimer.animationTimer2.getOutput()
         > this.guiClickAnimationTimer2 - output) {
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() * 1 - 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            this.booleanSetting.isActive()
               ? (
                  !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
                        && !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Chill")
                     ? ZeroDayClient.getIndex()
                     : -7303024
               )
               : (this.active ? -1872732064 : (this.booleanSetting.isActive() ? -1874837440 : -1874837440))
         );
         
         GL11.glPushMatrix();
         
         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  this.booleanSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer15
               .resolveIndex9(
                  this.booleanSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         }

         GL11.glPopMatrix();
      }
   }

   public boolean canAcceptIndex(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer
         && value < this.guiClickAnimationTimer + 88
         && value2 > this.guiClickAnimationTimer2 - output
         && value2 < this.guiClickAnimationTimer2 + 13 - output;
   }

   public RainbowHelperBooleanSetting(BooleanSetting booleanSetting2, GuiZeroClickGUI guiZeroClickGUI2, int count) {
      this.booleanSetting = booleanSetting2;
      this.guiZeroClickGUI = guiZeroClickGUI2;
      this.guiClickAnimationTimer = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx8() + guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx();
      this.guiClickAnimationTimer2 = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx92() + guiZeroClickGUI2.offsetPx3;
      this.count = count;
   }

   @Override
   public void handleIndex2(int value, int value2) {
      this.active = this.canAcceptIndex(value, value2);
      this.guiClickAnimationTimer2 = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + (int)this.animationTimer.getOutput();
      this.guiClickAnimationTimer = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8();
   }

   @Override
   public void updateIndex(int count) {
      this.count = count;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.count, 2.0F);
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      if (this.canAcceptIndex(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.booleanSetting.toggle();
      }
   }
}
