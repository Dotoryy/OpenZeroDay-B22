package intent.zeroday.util;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public final class RainbowHelper extends GuiClickHelper {
   private transient GuiZeroClickGUI guiZeroClickGUI;
   private transient NumberSetting numberSetting;
   private transient int count;
   public transient AnimationTimer animationTimer;
   private transient double value;
   private transient int guiClickAnimationTimer;
   private transient boolean hasGuiZeroClickGUI = false;
   private transient boolean active;
   private transient int animationTimer2;

   @Override
   public void handleIndex3(int posX, int posY, int posZ) {
      this.hasGuiZeroClickGUI = false;
   }

   @Override
   public void updateIndex(int count) {
      this.count = count;
   }

   @Override
   public void handleIndex2(int value, int value2) {
      this.active = this.canAcceptIndex2(value, value2) || this.canAcceptIndex(value, value2);
      this.animationTimer2 = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + (int)this.animationTimer.getOutput();
      this.guiClickAnimationTimer = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8();
      double minVal = Math.min(this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 2, Math.max(0, value - this.guiClickAnimationTimer));
      double min = this.numberSetting.getMin();
      double max = this.numberSetting.getMax();
      this.value = (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 4) * (this.numberSetting.getValue() - min) / (max - min);
      if (this.hasGuiZeroClickGUI) {
         if (minVal == 0.0) {
            this.numberSetting.setValue(this.numberSetting.getMin());
         } else {
            double amountD = transformDistance(minVal / (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 2) * (max - min) + min, 2);
            this.numberSetting.setValue(amountD);
         }
      }
   }

   public boolean canAcceptIndex(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() / 2
         && value < this.guiClickAnimationTimer + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx()
         && value2 > this.animationTimer2 - output
         && value2 < this.animationTimer2 + 14 - output;
   }

   @Override
   public void resetState() {
      
      
      
      
      
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      if (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92()
            + this.guiZeroClickGUI.guiClickAnimationTimer.animationTimer2.getOutput()
         > this.animationTimer2 - output) {
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() * 1 - 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            this.active ? -1872732064 : -1874837440
         );
         double elapsedMs = this.numberSetting.getValue() / this.numberSetting.getMax() * this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - (2.0);
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + this.value + (2.0),
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
                  && !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Chill")
               ? ZeroDayClient.getIndex()
               : -7303024
         );
         GL11.glPushMatrix();
         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            GL11.glScalef(0.8F, 0.8F, 0.8F);
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  this.numberSetting.getMode()
                     + ": "
                     + (String.valueOf(this.numberSetting.getValue()).contains(".0") ? String.valueOf((int)this.numberSetting.getValue()) : this.numberSetting.getValue()),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() * 1.25F + 5.0F,
                  (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F) * 1.25F
                     + 2.5F
                     - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer17
               .resolveIndex9(
                  this.numberSetting.getMode()
                     + ": "
                     + (
                        this.numberSetting.getMode().equals("Turn Speed")
                           ? (
                              String.valueOf(this.numberSetting.getValue()).contains(".0")
                                 ? "" + (this.numberSetting.getValue() != 10.0 && this.numberSetting.getValue() != 0.0 ? (int)this.numberSetting.getValue() : "INSTANT")
                                 : this.numberSetting.getValue()
                           )
                           : (String.valueOf(this.numberSetting.getValue()).contains(".0") ? String.valueOf((int)this.numberSetting.getValue()) : this.numberSetting.getValue())
                     ),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4.0F,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.5F - output,
                  -1
               );
         }

         GL11.glPopMatrix();
      }
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.count, 2.0F);
   }

   public boolean canAcceptIndex2(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer
         && value < this.guiClickAnimationTimer + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() / 2 + 1
         && value2 > this.animationTimer2 - output
         && value2 < this.animationTimer2 + 14 - output;
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      if (this.canAcceptIndex2(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.hasGuiZeroClickGUI = true;
      }

      if (this.canAcceptIndex(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.hasGuiZeroClickGUI = true;
      }
   }

   public RainbowHelper(NumberSetting numberSetting2, GuiZeroClickGUI guiZeroClickGUI2, int count) {
      this.animationTimer = new AnimationTimer();
      this.numberSetting = numberSetting2;
      this.guiZeroClickGUI = guiZeroClickGUI2;
      this.guiClickAnimationTimer = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx8() + guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx();
      this.animationTimer2 = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx92() + guiZeroClickGUI2.offsetPx3;
      this.count = count;
   }

   private static final double transformDistance(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }
}
