package intent.zeroday.util;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.ui.component.GuiZeroClickGUI;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Keyboard;

public final class RainbowHelperUtil extends GuiClickHelper {
   public transient int guiClickAnimationTimer;
   private transient boolean hasGuiZeroClickGUI;
   private transient boolean active;
   public transient int animationTimer2;
   private transient GuiZeroClickGUI guiZeroClickGUI;
   public transient int count;
   public transient AnimationTimer animationTimer = new AnimationTimer();

   @Override
   public void updateIndex(int count) {
      this.count = count;
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      if (this.canAcceptIndex(posX, posY) && posZ == 0 && this.guiZeroClickGUI.hasModule) {
         this.hasGuiZeroClickGUI = !this.hasGuiZeroClickGUI;
      }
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
            this.hasGuiZeroClickGUI
               ? (
                  !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Rainbow")
                        && !((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Chill")
                     ? ZeroDayClient.getIndex()
                     : -7303024
               )
               : (this.active ? -1872732064 : -1874837440)
         );
         
         
         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  "Key: " + Keyboard.getKeyName(this.guiZeroClickGUI.module.getKeyBind()),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 5,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         } else {
            FontManager.customFontRenderer15
               .resolveIndex9(
                  "Key: " + Keyboard.getKeyName(this.guiZeroClickGUI.module.getKeyBind()),
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8() + 5,
                  this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 2.0F + 1.0F - output,
                  -1
               );
         }
      }
   }

   @Override
   public void handleIndex2(int value, int value2) {
      this.active = this.canAcceptIndex(value, value2);
      this.animationTimer2 = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx92() + (int)this.animationTimer.getOutput();
      this.guiClickAnimationTimer = this.guiZeroClickGUI.guiClickAnimationTimer.getOffsetPx8();
   }

   public RainbowHelperUtil(GuiZeroClickGUI guiZeroClickGUI2, int count) {
      this.guiZeroClickGUI = guiZeroClickGUI2;
      this.guiClickAnimationTimer = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx8() + guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx();
      this.animationTimer2 = guiZeroClickGUI2.guiClickAnimationTimer.getOffsetPx92() + guiZeroClickGUI2.offsetPx3;
      this.count = count;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.count, 2.0F);
   }

   @Override
   public void handleChar(char charCode, int value) {
      if (this.hasGuiZeroClickGUI) {
         if (value == 57) {
            this.guiZeroClickGUI.module.setKeyBind(0);
            this.hasGuiZeroClickGUI = false;
            return;
         }

         this.guiZeroClickGUI.module.setKeyBind(value);
         this.hasGuiZeroClickGUI = false;
      }
   }

   public boolean canAcceptIndex(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiZeroClickGUI.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer && value < this.guiClickAnimationTimer + 88 && value2 > this.animationTimer2 - output && value2 < this.animationTimer2 + 13 - output;
   }
}
