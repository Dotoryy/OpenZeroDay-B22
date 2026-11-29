package intent.zeroday.ui.component;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.util.CategoryHelper;
import intent.zeroday.util.MessagesHelper;
import intent.zeroday.util.MotionHelper;
import intent.zeroday.util.RainbowHelper;
import intent.zeroday.util.RainbowHelperBooleanSetting;
import intent.zeroday.util.RainbowHelperUtil;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ToggleableNumberSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public final class GuiZeroClickGUI extends GuiClickHelper {
   public transient Category category;
   public transient GuiClickAnimationTimer guiClickAnimationTimer;
   public static int offsetPx;
   public transient int offsetPx2;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   public static boolean activeState;
   public transient boolean expanded;
   public transient int offsetPx3;
   public transient boolean hasModule;
   private transient ArrayList<GuiClickHelper> entries;
   public transient int offsetPx4;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();
   public static boolean activeState2;
   private transient boolean expanded2;
   public transient Module module;

   @Override
   public void handleIndex3(int posX, int posY, int posZ) {
      if (posZ == 0) {
         activeState = false;
      }

      for (GuiClickHelper guiClickHelper : this.entries) {
         guiClickHelper.handleIndex3(posX, posY, posZ);
      }
   }

   @Override
   public void handleChar(char charCode, int value) {
      for (GuiClickHelper guiClickHelper2 : this.entries) {
         guiClickHelper2.handleChar(charCode, value);
      }
   }

   @Override
   public void updateIndex(int offsetPx3) {
      this.offsetPx3 = offsetPx3;
      int value = this.offsetPx3 + 13;

      for (GuiClickHelper guiClickHelper3 : this.entries) {
         guiClickHelper3.updateIndex(value);
         value += 14;
      }
   }

   @Override
   public void handleIndex(int posX, int posY, int posZ) {
      
      
      if (this.canAcceptIndex2(posX, posY) && posZ == 0) {
         GuiClickGui.entries2
            .add(
               new CategoryHelper(
                  this.module.getCategory(),
                  posX,
                  posY,
                  this.guiClickAnimationTimer.getOffsetPx8(),
                  this.guiClickAnimationTimer.getOffsetPx92()
               )
            );
         if (!this.module.getName().contains("ClickGUI") && !this.module.getName().contains("SlideGUI")) {
            this.module.toggle();
         }
      }

      if (this.canAcceptIndex2(posX, posY) && posZ == 1) {
         this.hasModule = !this.hasModule;
         this.guiClickAnimationTimer.resetState();
      }

      for (GuiClickHelper guiClickHelper4 : this.entries) {
         guiClickHelper4.handleIndex(posX, posY, posZ);
      }
   }

   @Override
   public void handleIndex2(int offsetPx4, int offsetPx2) {
      this.offsetPx4 = offsetPx4;
      this.offsetPx2 = offsetPx2;
      this.expanded2 = this.canAcceptIndex2(offsetPx4, offsetPx2);
      if (!this.entries.isEmpty()) {
         for (GuiClickHelper guiClickHelper5 : this.entries) {
            guiClickHelper5.handleIndex2(offsetPx4, offsetPx2);
         }
      }
   }

   @Override
   public void resetState() {
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      float output = ((GuiClickRoundHelper)this.guiClickAnimationTimer).animationTimer.getOutput();
      if (this.module.getName().toLowerCase().contains(GuiClickGui.guiTextField.getText().toLowerCase())
         && !GuiClickGui.guiTextField.getText().equals("")) {
         Gui.processDouble9(
            this.guiClickAnimationTimer.getOffsetPx8(),
            this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() - output,
            this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx(),
            this.guiClickAnimationTimer.getOffsetPx92() + 12
               + this.animationTimer.getOutput()
               + this.animationTimer2.getOutput()
               + (this.hasModule ? 3 : 2)
               - output,
            ZeroDayClient.getIndex()
         );
      } else {
         Gui.processDouble9(
            this.guiClickAnimationTimer.getOffsetPx8(),
            this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() - output,
            this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx(),
            this.guiClickAnimationTimer.getOffsetPx92() + 12
               + this.animationTimer.getOutput()
               + this.animationTimer2.getOutput()
               + (this.hasModule ? 3 : 2)
               - output,
            -1728053248
         );
      }

      if (this.expanded2 || this.hasModule) {
         byte byteData = 0;

         for (GuiClickHelper guiClickHelper6 : this.entries) {
            byteData += 14;
         }

         Gui.processDouble9(
            this.guiClickAnimationTimer.getOffsetPx8(),
            this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() - output,
            this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx(),
            this.guiClickAnimationTimer.getOffsetPx92() + 12
               + this.animationTimer.getOutput()
               + this.animationTimer2.getOutput()
               + (2.0F + this.animationTimer2.getOutput() / byteData)
               - output,
            -1895825408
         );
      }

      if (this.entries.size() > 2) {
         Gui.processDouble9(
            this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx() - 3,
            this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 1.0F - output,
            this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx() - 1,
            this.guiClickAnimationTimer.getOffsetPx92() + 11 + this.animationTimer.getOutput() + 2.0F - output,
            ZeroDayClient.getIndex()
         );
      }

      if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
         Minecraft.getMinecraft()
            .fontRendererObj
            .drawStringWithShadow(
               this.module.getName(),
               this.guiClickAnimationTimer.getOffsetPx8() + 3,
               this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 3.0F - output,
               this.module.isEnabled()
                  ? (
                     ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Green")
                        ? -13697280
                        : ZeroDayClient.getIndex2()
                  )
                  : -1
            );
      } else {
         FontManager.customFontRenderer15
            .resolveIndex9(
               this.module.getName(),
               this.guiClickAnimationTimer.getOffsetPx8() + 3,
               this.guiClickAnimationTimer.getOffsetPx92() + this.animationTimer.getOutput() + 3.0F - output,
               this.module.isEnabled()
                  ? (
                     ((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Green")
                        ? -13697280
                        : ZeroDayClient.getIndex2()
                  )
                  : -1
            );
      }

      if (!this.entries.isEmpty()) {
         if ((int)(this.animationTimer2.getOutput() + (0.1)) != this.entries.size() * 14) {
            GuiMusicEntityLiving.renderAngle4(
               this.guiClickAnimationTimer.getOffsetPx8() * scaledRes.getScaleFactor(),
               (this.guiClickAnimationTimer.getOffsetPx92() + 14 + this.animationTimer.getOutput() - output) * scaledRes.getScaleFactor(),
               (this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx()) * scaledRes.getScaleFactor(),
               (
                     this.guiClickAnimationTimer.getOffsetPx92() + 14
                        + this.animationTimer2.getOutput()
                        + this.animationTimer.getOutput()
                        - output
                  )
                  * scaledRes.getScaleFactor()
            );
         }

         for (GuiClickHelper guiClickHelper7 : this.entries) {
            guiClickHelper7.resetState();
         }

         if ((int)(this.animationTimer2.getOutput() + (0.1)) != this.entries.size() * 14) {
            GuiMusicEntityLiving.renderOverlay();
         }
      }

      if (this.expanded2 && !this.hasModule) {
         GuiClickGui.module = this.module;
      } else {
         if (this.expanded2) {
         }
      }
   }

   @Override
   public int getIndex() {
      return this.hasModule ? 14 * this.entries.size() + 13 : 14;
   }

   public GuiZeroClickGUI(Module module2, GuiClickAnimationTimer guiClickAnimationTimer2, int offsetPx3) {
      this.module = module2;
      this.guiClickAnimationTimer = guiClickAnimationTimer2;
      this.offsetPx3 = offsetPx3;
      this.entries = new ArrayList<>();
      this.hasModule = false;
      int value = offsetPx3 + 14;
      if (!module2.getSettings().isEmpty()) {
         for (Setting setting2 : module2.getSettings()) {
            if (setting2 instanceof ToggleableNumberSetting) {
               ToggleableNumberSetting toggleableNumberSetting = (ToggleableNumberSetting)setting2;
               MotionHelper motionHelper = new MotionHelper(toggleableNumberSetting, this, value);
               this.entries.add(motionHelper);
               value += 12;
            }

            if (setting2 instanceof NumberSetting) {
               NumberSetting numberSetting = (NumberSetting)setting2;
               RainbowHelper rainbowHelper = new RainbowHelper(numberSetting, this, value);
               this.entries.add(rainbowHelper);
               value += 12;
            }

            if (setting2 instanceof BooleanSetting) {
               BooleanSetting booleanSetting = (BooleanSetting)setting2;
               RainbowHelperBooleanSetting rainbowHelperBooleanSett = new RainbowHelperBooleanSetting(booleanSetting, this, value);
               this.entries.add(rainbowHelperBooleanSett);
               value += 12;
            }

            if (setting2 instanceof ModeSetting) {
               ModeSetting modeSetting = (ModeSetting)setting2;
               MessagesHelper messagesHelper = new MessagesHelper(modeSetting, this, value);
               this.entries.add(messagesHelper);
               value += 12;
            }
         }
      }

      BooleanSetting booleanSetting2 = module2.hiddenSetting;
      RainbowHelperBooleanSetting rainbowHelperBooleanSett2 = new RainbowHelperBooleanSetting(booleanSetting2, this, value);
      this.entries.add(rainbowHelperBooleanSett2);
      value += 12;
      value -= 2;
      this.entries.add(new RainbowHelperUtil(this, value));
   }

   public boolean canAcceptIndex(int value, int value2) {
      ScaledResolution scaledRes2 = new ScaledResolution(Minecraft.getMinecraft());
      return value > this.guiClickAnimationTimer.getOffsetPx8()
         && value < this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx()
         && value2 > scaledRes2.getScaledHeight() + this.guiClickAnimationTimer.getOffsetPx92() - scaledRes2.getScaledHeight() + 0
         && value2 < scaledRes2.getScaledHeight() + this.guiClickAnimationTimer.getOffsetPx92() - scaledRes2.getScaledHeight() + 14;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate(this.offsetPx3, 2.0F);
      byte byteData = 0;

      for (GuiClickHelper guiClickHelper8 : this.entries) {
         guiClickHelper8.updateAngle(amountF);
         if (this.hasModule) {
            byteData += 14;
         }
      }

      this.animationTimer2.interpolate(byteData, 2.0F);
   }

   public boolean canAcceptIndex2(int value, int value2) {
      float output = ((GuiClickRoundHelper)this.guiClickAnimationTimer).animationTimer.getOutput();
      return value > this.guiClickAnimationTimer.getOffsetPx8()
         && value < this.guiClickAnimationTimer.getOffsetPx8() + this.guiClickAnimationTimer.getOffsetPx()
         && value2 > this.guiClickAnimationTimer.getOffsetPx92() + this.offsetPx3 - 1 - (int)output
         && value2 < this.guiClickAnimationTimer.getOffsetPx92() + 14 + this.offsetPx3 - (int)output;
   }
}
