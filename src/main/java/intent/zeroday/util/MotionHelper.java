package intent.zeroday.util;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.setting.impl.ToggleableNumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public final class MotionHelper extends GuiClickHelper {
   private transient boolean hasGuiZeroClickGUI = false;
   private transient int count;
   private transient boolean active;
   private transient int guiClickAnimationTimer;
   private transient GuiZeroClickGUI guiZeroClickGUI;
   private transient int guiClickAnimationTimer2;
   private transient double toggleableNumberSetting2;
   private transient boolean active2;
   private transient ToggleableNumberSetting toggleableNumberSetting;
   public transient AnimationTimer animationTimer = new AnimationTimer();

   public boolean canAcceptIndex(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer2
         && value < this.guiClickAnimationTimer2 + (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 32 - 2)
         && value2 > this.guiClickAnimationTimer - output
         && value2 < this.guiClickAnimationTimer + 14 - output;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.count, 2.0F);
   }

   @Override
   public void resetState() {
      
      
      
      
      
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      if (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92()
            + this.guiZeroClickGUI.guiClickAnimationTimer.animationTimer2.getOutput()
         > this.guiClickAnimationTimer - output) {
         Serializable serializable = this.toggleableNumberSetting.getNameText2().equals("Motion") && this.guiZeroClickGUI.module.getName().equals("AutoBuild")
            ? (
               String.valueOf(this.toggleableNumberSetting.getDistance()).contains(".1")
                  ? "" + (this.toggleableNumberSetting.getDistance() == 0.1 ? "Jump" : (int)this.toggleableNumberSetting.getDistance())
                  : this.toggleableNumberSetting.getDistance()
            )
            : (
               String.valueOf(this.toggleableNumberSetting.getDistance()).contains(".0")
                  ? String.valueOf((int)this.toggleableNumberSetting.getDistance())
                  : this.toggleableNumberSetting.getDistance()
            );
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            this.active2 ? -1872732064 : -1874837440
         );
         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2 + 32,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() * 1 - 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
            this.active ? -1872732064 : -1874837440
         );
         double elapsedMs = this.toggleableNumberSetting.getDistance()
               / this.toggleableNumberSetting.getCoordVal4()
               * this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx()
            - (2.0);
         if (this.toggleableNumberSetting.isActive()) {
            Gui.processDouble9(
               this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 2,
               this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
               this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32,
               this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 13.0F - output,
               !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
                     && !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Chill")
                  ? ZeroDayClient.getIndex()
                  : -7303024
            );
         }

         Gui.processDouble9(
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32 + 2,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32 + this.toggleableNumberSetting2 + (2.0),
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
                  this.toggleableNumberSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() * 1.25F + 5.0F,
                  (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F) * 1.25F + 2.5F - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer17
               .resolveIndex9(
                  this.toggleableNumberSetting.getMode(),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4.0F,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.5F - output,
                  -1
               );
         }

         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            GL11.glScalef(0.8F, 0.8F, 0.8F);
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  this.toggleableNumberSetting.getNameText2() + ": " + serializable,
                  (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32) * 1.25F + 5.0F,
                  (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F) * 1.25F + 2.5F - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer17
               .resolveIndex9(
                  this.toggleableNumberSetting.getNameText2() + ": " + serializable,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 4.0F + 32.0F,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.5F - output,
                  -1
               );
         }

         GL11.glPopMatrix();
      }
   }

   public MotionHelper(ToggleableNumberSetting toggleableNumberSetting2, GuiZeroClickGUI guiZeroClickGUI2, int count) {
      this.toggleableNumberSetting = toggleableNumberSetting2;
      this.guiZeroClickGUI = guiZeroClickGUI2;
      this.guiClickAnimationTimer2 = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx8() + guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx();
      this.guiClickAnimationTimer = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx92() + guiZeroClickGUI2.offsetPx3;
      this.count = count;
   }

   @Override
   public void handleIndex2(int value, int value2) {
      this.active2 = this.canAcceptIndex2(value, value2);
      this.active = this.canAcceptIndex(value, value2);
      this.guiClickAnimationTimer = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + (int)this.animationTimer.getOutput();
      this.guiClickAnimationTimer2 = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 32;
      double minVal = Math.min(this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 2, Math.max(0, value - this.guiClickAnimationTimer2));
      double coordVal3 = this.toggleableNumberSetting.getCoordVal3();
      double coordVal4 = this.toggleableNumberSetting.getCoordVal4();
      this.toggleableNumberSetting2 = (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 4 - 32) * (this.toggleableNumberSetting.getDistance() - coordVal3) / (coordVal4 - coordVal3);
      if (this.hasGuiZeroClickGUI) {
         if (minVal == 0.0) {
            this.toggleableNumberSetting.updateDistance(this.toggleableNumberSetting.getCoordVal3());
         } else {
            double amountD = transformDistance(minVal / (this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() - 2 - 32) * (coordVal4 - coordVal3) + coordVal3, 2);
            this.toggleableNumberSetting.updateDistance(amountD);
         }
      }
   }

   @Override
   public void handleIndex3(int posX, int posY, int posZ) {
      this.hasGuiZeroClickGUI = false;
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      if (this.canAcceptIndex(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.hasGuiZeroClickGUI = true;
      }

      if (this.active2) {
         this.toggleableNumberSetting.resetState();
      }
   }

   @Override
   public void updateIndex(int count) {
      this.count = count;
   }

   public boolean canAcceptIndex2(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer2 - 32 && value < this.guiClickAnimationTimer2 && value2 > this.guiClickAnimationTimer - output && value2 < this.guiClickAnimationTimer + 14 - output;
   }

   private static final double transformDistance(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }

   public boolean canAcceptIndex3(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer2 + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx() / 2
         && value < this.guiClickAnimationTimer2 + this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx()
         && value2 > this.guiClickAnimationTimer - output
         && value2 < this.guiClickAnimationTimer + 14 - output;
   }
}
