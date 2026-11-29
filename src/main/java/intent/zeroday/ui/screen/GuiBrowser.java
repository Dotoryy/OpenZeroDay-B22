package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.HentaiExplorer;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.browser.GuiBrowserModeType;
import intent.zeroday.browser.GuiBrowserShadowHelper;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;

public final class GuiBrowser extends GuiRender2DUtilScreen {
   public transient boolean hasKeyBind;
   
   public transient AnimationTimer animationTimer;
   public static GuiBrowserShadowHelper browserGuiBrowserShadowHelper;

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      super.keyTyped(typedChar, keyCode);
   }

   

   

   public GuiBrowser(GuiScreen guiScreen2) {
      super();
      
      
      this.animationTimer = new AnimationTimer();
      this.expanded2 = true;
      this.guiScreen = guiScreen2;
      if (browserGuiBrowserShadowHelper == null) {
         browserGuiBrowserShadowHelper = new GuiBrowserShadowHelper(
            "Browser", 80.0F, 60.0F, 320.0F, 180.0F, 160.0F, 90.0F, 640.0F, 360.0F, 4.0F, 1.0F, true, true, true, true, true, true, GuiBrowserModeType.CORNER
         );
      }
   }

   public void updateState() {
      this.entries4.clear();
   }

   @Override
   public void initGui() {
      
      super.initGui();
   }

   @Override
   public void handleIndex(int value, int value2, GuiRender2DUtilScreen$StateType stateType, int value3, char charCode, int value4) {
      
      
      GuiRender2DUtilScreen$StateType stateType2 = GuiRender2DUtilScreen$StateType.TICK;
         GuiRender2DUtilScreen$StateType stateType3 = stateType;
         if (stateType3 == stateType2) {
            this.animationTimer.interpolate(this.hasKeyBind ? 0 : 1, 2.0F);
            if (this.hasKeyBind) {
               this.updateState8();
            }
         }

         if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
            byte byteData = 1;
            int value5 = value4;
            if (value5 == byteData || value4 == ZeroDayClient.computeObjectFromClass(HentaiExplorer.class).getKeyBind()) {
               this.hasKeyBind = true;
            }
         }

         browserGuiBrowserShadowHelper.renderIndex(value, value2, stateType, value3, charCode, value4);
         float output = this.animationTimer.getOutput();
         float amountF = this.animationTimer.getOutput() / 4.0F + 0.75F;
         int rgbColor = new Color(1.0F, 1.0F, 1.0F, output).getRGB();
         int value6 = (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 45379;
         float amountF2 = this.width / 2.0F;
         float amountF3 = this.width / 4.0F;
         
         if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
            processFloat5((float)(this.width / 2.0F), (float)(this.height / 2.0F), amountF);
         }
   }
}
