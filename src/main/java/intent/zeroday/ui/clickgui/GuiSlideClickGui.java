package intent.zeroday.ui.clickgui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;

public final class GuiSlideClickGui extends GuiScreen {
   public transient Module module;
   public transient NumberSetting numberSetting;
   public transient Category category;
   public transient int offsetPx;
   public transient boolean hasEntityRenderer;
   public transient AnimationTimer animationTimer;
   public transient int offsetPx2;
   public transient boolean hasMin;
   public transient AnimationTimer animationTimer2;
   public transient int offsetPx3;
   public transient Map<Category, AnimationTimer> lookupMap;
   public transient Category category2;
   public transient Map<Module, AnimationTimer> lookupMap2;
   public transient AnimationTimer animationTimer3;
   public transient Map<Setting, AnimationTimer> lookupMap3;
   public transient Map<Module, GuiSlideAnimationTimer> lookupMap4;
   public transient Module module2;
   public transient int offsetPx4;
   public transient Map<Category, GuiSlideAnimationTimer> lookupMap5;
   public transient int offsetPx5;
   public transient AnimationTimer animationTimer4 = new AnimationTimer();
   public transient AnimationTimer animationTimer5;

   public void renderModule(Module module3, AnimationTimer animationTimer6, int value, int value2, ScaledResolution scaledRes, Color color2) {
      
      
      
      
      
      GuiSlideAnimationTimer guiSlideAnimationTimer = this.lookupMap4.get(module3);
      float amountF = !this.hasEntityRenderer || this.category2 != null && this.category == null
         ? (this.animationTimer2 != null ? this.animationTimer2.getOutput() : this.animationTimer.getOutput())
         : 140.0F * (this.animationTimer4.getOutput() / 100.0F);
      float amountF2 = -130.0F + this.animationTimer4.getOutput() + animationTimer6.getOutput() + amountF;
      if (this.animationTimer5 == animationTimer6 && checkFloat2(amountF2 - 20.0F, 0.0F, 128 + (guiSlideAnimationTimer.isActive() ? 0 : 12), scaledRes.getScaledHeight(), value, value2)) {
         guiSlideAnimationTimer.updateState();
      }

      float amountF3 = -8.0F + this.animationTimer4.getOutput() + animationTimer6.getOutput() + amountF;
      if (guiSlideAnimationTimer.isActive()) {
         Gui.processDouble9(amountF3, this.offsetPx5, amountF3 + 4.0F, scaledRes.getScaledHeight() - this.offsetPx5, -13619152);
         float amountF4 = scaledRes.getScaledHeight() - this.offsetPx5 - this.offsetPx5;
         float amountF5 = guiSlideAnimationTimer.getAngle() / guiSlideAnimationTimer.renderPos;
         Gui.processDouble9(
            amountF3, this.offsetPx5 + amountF4 / 2.0F * amountF5, amountF3 + 4.0F, this.offsetPx5 + amountF4 / 2.0F * amountF5 + amountF4 / 2.0F, -11513776
         );
      }

      int value3 = 0;

      for (Setting setting2 : module3.settings) {
         AnimationTimer animationTimer7 = this.lookupMap3.get(setting2);
         float elapsedMs = this.offsetPx5 + value3 * this.offsetPx - guiSlideAnimationTimer.getAngle();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (setting2 instanceof BooleanSetting) {
            BooleanSetting booleanSetting = (BooleanSetting)setting2;
            processFloat6(amountF2 - 20.0F, elapsedMs - 5.0F, 138 + (guiSlideAnimationTimer.isActive() ? 0 : 12), 18.0F, new Color(1.0F, 1.0F, 1.0F, animationTimer7.getOutput()).getRGB());
            FontManager.customFontRenderer14.resolveIndex10(setting2.nameText3, amountF2, elapsedMs, booleanSetting.isEnabled() ? color2.getRGB() : -1);
         }

         if (setting2 instanceof ModeSetting) {
            ModeSetting modeSetting = (ModeSetting)setting2;
            processFloat6(amountF2 - 20.0F, elapsedMs - 5.0F, 138 + (guiSlideAnimationTimer.isActive() ? 0 : 12), 18.0F, new Color(1.0F, 1.0F, 1.0F, animationTimer7.getOutput()).getRGB());
            FontManager.customFontRenderer12.resolveIndex10(setting2.nameText3, amountF2, elapsedMs, -1);
            FontManager.customFontRenderer14
               .resolveIndex10(modeSetting.getMode(), amountF2 + 110.0F - FontManager.customFontRenderer14.resolveIndex4(modeSetting.getMode()), elapsedMs, -1);
         }

         if (setting2 instanceof NumberSetting) {
            NumberSetting numberSetting2 = (NumberSetting)setting2;
            processFloat6(amountF2 - 20.0F, elapsedMs - 5.0F, 138 + (guiSlideAnimationTimer.isActive() ? 0 : 12), 18.0F, new Color(1.0F, 1.0F, 1.0F, animationTimer7.getOutput()).getRGB());
            processFloat6((float)(amountF2 - 1.5F), (float)(elapsedMs - 3.0F + 11.0F), (float)110.0F, (float)3.0F, 553648127);
            float minVal = Math.min(1.0F, Math.max(0.0F, (float)((numberSetting2.getValue() - numberSetting2.getMin()) / (numberSetting2.getMax() - numberSetting2.getMin()))));
            processFloat6((float)(amountF2 - 1.5F), (float)(elapsedMs - 3.0F + 11.0F), (float)(minVal * 110.0F), (float)3.0F, -1);
            FontManager.customFontRenderer12.resolveIndex10(setting2.nameText3, amountF2, elapsedMs, -1);
            FontManager.customFontRenderer12
               .resolveIndex10(
                  "" + numberSetting2.coordVal4, amountF2 + 110.0F - FontManager.customFontRenderer12.resolveIndex4("" + numberSetting2.coordVal4) - 3.5F, elapsedMs, -1
               );
            if (this.hasMin && this.numberSetting == numberSetting2) {
               numberSetting2.setValue(Math.min(1.0F, Math.max(0.0F, (value - (amountF2 - 1.5F)) / 110.0F)) * (numberSetting2.getMax() - numberSetting2.getMin()) + numberSetting2.getMin());
            }
         }

         value3++;
      }

      Gui.processDouble9(
         0.0, 0.0, this.animationTimer4.getOutput() + animationTimer6.getOutput() + amountF, this.offsetPx5 - 5, -12566464
      );
      FontManager.customFontRenderer21.resolveIndex10(module3.getName(), amountF2, this.offsetPx5 - 19, -1);
   }

   public GuiSlideClickGui() {
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.lookupMap = new HashMap<>();
      this.lookupMap5 = new HashMap<>();
      this.lookupMap4 = new HashMap<>();
      this.lookupMap2 = new HashMap<>();
      this.lookupMap3 = new HashMap<>();
      this.offsetPx5 = 40;
      this.offsetPx = 18;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode == 1 && this.module2 != null) {
         this.resetState();
         this.resetState2();
      } else if (keyCode == 1 && this.category != null) {
         this.resetState();
         this.updateState();
      } else {
         if (keyCode == 1 || keyCode == ZeroDayClient.resolveModule("SlideGUI").getKeyBind()) {
            this.resetState();
            this.mc.displayGuiScreen(null);
         }
      }
   }

   @Override
   public void mouseClicked(int offsetPx3, int mouseY, int mouseButton) {
      
      ScaledResolution scaledRes2 = new ScaledResolution(Minecraft.getMinecraft());
      if (this.module2 != null && this.animationTimer5.getOutput() >= 138.0F) {
         int value = 0;
         GuiSlideAnimationTimer guiSlideAnimationTimer2 = this.lookupMap4.get(this.module2);
         guiSlideAnimationTimer2.updateState2();
         float amountF = !this.hasEntityRenderer || this.category2 != null && this.category == null
            ? (this.animationTimer2 != null ? this.animationTimer2.getOutput() : this.animationTimer.getOutput())
            : 140.0F * (this.animationTimer4.getOutput() / 100.0F);
         float amountF2 = -120.0F + this.animationTimer4.getOutput() + this.animationTimer5.getOutput() + amountF;

         for (Setting setting3 : this.module2.settings) {
            float elapsedMs = this.offsetPx5 + value * this.offsetPx - guiSlideAnimationTimer2.getAngle();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (setting3 instanceof BooleanSetting) {
               BooleanSetting booleanSetting2 = (BooleanSetting)setting3;
               boolean enabled = checkFloat2(amountF2 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer2.isActive() ? 0 : 12), 18.0F, offsetPx3, mouseY);
               if (enabled && mouseButton == 0) {
                  booleanSetting2.toggle();
               }
            }

            if (setting3 instanceof ModeSetting) {
               ModeSetting modeSetting2 = (ModeSetting)setting3;
               boolean enabled2 = checkFloat2(amountF2 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer2.isActive() ? 0 : 12), 18.0F, offsetPx3, mouseY);
               if (enabled2 && mouseButton == 0) {
                  modeSetting2.cycle();
               }
            }

            if (setting3 instanceof NumberSetting) {
               NumberSetting numberSetting3 = (NumberSetting)setting3;
               boolean enabled3 = checkFloat2(amountF2 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer2.isActive() ? 0 : 12), 18.0F, offsetPx3, mouseY);
               float minVal = Math.min(1.0F, Math.max(0.0F, (float)(numberSetting3.getValue() / (numberSetting3.getMax() - numberSetting3.getMin()))));
               if (enabled3 && mouseButton == 0) {
                  this.hasMin = true;
                  this.offsetPx3 = offsetPx3;
                  this.numberSetting = numberSetting3;
               }
            }

            value++;
         }
      }

      int value2 = 0;
      Category[] categoryArr;
      int length = (categoryArr = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category3 = categoryArr[idx];
         float amountF3 = -80.0F + this.animationTimer4.getOutput();
         float amountF4 = this.offsetPx5 + value2 * this.offsetPx;
         boolean enabled4 = checkFloat2((float)(amountF3 - 20.0F), (float)(amountF4 - 4.0F), (float)100.0F, (float)17.5F, offsetPx3, mouseY);
         if (mouseButton == 0 && enabled4) {
            if (this.category != category3) {
               this.updateCategory(category3);
            } else {
               this.updateState();
            }

            return;
         }

         value2++;
      }

      if (checkFloat2(0.0F, 0.0F, this.animationTimer4.getOutput(), scaledRes2.getScaledHeight(), offsetPx3, mouseY) && mouseButton == 0) {
         this.updateState();
      }

      if (this.category != null) {
         GuiSlideAnimationTimer guiSlideAnimationTimer3 = this.lookupMap5.get(this.category);
         int value3 = 0;

         for (Module module4 : ZeroDayClient.resolveArrayList2(this.category)) {
            float amountF5 = -120.0F + this.animationTimer4.getOutput() + this.animationTimer2.getOutput();
            float elapsedMs2 = this.offsetPx5 + value3 * this.offsetPx - guiSlideAnimationTimer3.getAngle();
            boolean enabled5 = checkFloat2(amountF5 - 20.0F, elapsedMs2 - 4.0F, 128 + (guiSlideAnimationTimer3.isActive() ? 0 : 12), 18.0F, offsetPx3, mouseY);
            if (enabled5 && mouseButton == 0) {
               module4.toggle();
               return;
            }

            if (enabled5 && mouseButton == 1 && this.module2 != module4 && !module4.settings.isEmpty()) {
               this.updateModule(module4);
               return;
            }

            if (enabled5 && mouseButton == 1 && (this.module2 == module4 || module4.settings.isEmpty())) {
               this.resetState2();
               return;
            }

            value3++;
         }
      }
   }

   public void resetState() {
      this.hasMin = false;
      this.numberSetting = null;
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
      this.hasEntityRenderer = false;
      this.resetState();
   }

   @Override
   public void processFloat(float amountF) {
      
      this.animationTimer4.interpolate(this.hasEntityRenderer ? 100 : 0, 1.8F);
      if (this.module2 != null && this.animationTimer5.getOutput() >= 138.0F) {
         int value = 0;
         GuiSlideAnimationTimer guiSlideAnimationTimer4 = this.lookupMap4.get(this.module2);
         guiSlideAnimationTimer4.updateState2();
         float amountF2 = !this.hasEntityRenderer || this.category2 != null && this.category == null
            ? (this.animationTimer2 != null ? this.animationTimer2.getOutput() : this.animationTimer.getOutput())
            : 140.0F * (this.animationTimer4.getOutput() / 100.0F);
         float amountF3 = -120.0F + this.animationTimer4.getOutput() + this.animationTimer5.getOutput() + amountF2;

         for (Setting setting4 : this.module2.settings) {
            AnimationTimer animationTimer8 = this.lookupMap3.get(setting4);
            float elapsedMs = this.offsetPx5 + value * this.offsetPx - guiSlideAnimationTimer4.getAngle();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (setting4 instanceof BooleanSetting) {
               BooleanSetting booleanSetting3 = (BooleanSetting)setting4;
               boolean enabled = checkFloat2(amountF3 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer4.isActive() ? 0 : 12), 18.0F, this.offsetPx4, this.offsetPx2);
               AnimationTimer animationTimer9 = animationTimer8;
               AnimationTimer animationTimer10;
               float amountF4;
               if (enabled) {
                  animationTimer10 = animationTimer9;
                  amountF4 = 0.3F;
               } else {
                  animationTimer10 = animationTimer9;
                  amountF4 = 0.0F;
               }

               animationTimer10.interpolate(amountF4, 1.5F);
            }

            if (setting4 instanceof ModeSetting) {
               ModeSetting modeSetting3 = (ModeSetting)setting4;
               boolean enabled2 = checkFloat2(amountF3 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer4.isActive() ? 0 : 12), 18.0F, this.offsetPx4, this.offsetPx2);
               AnimationTimer animationTimer11 = animationTimer8;
               AnimationTimer animationTimer12;
               float amountF5;
               if (enabled2) {
                  animationTimer12 = animationTimer11;
                  amountF5 = 0.3F;
               } else {
                  animationTimer12 = animationTimer11;
                  amountF5 = 0.0F;
               }

               animationTimer12.interpolate(amountF5, 1.5F);
            }

            if (setting4 instanceof NumberSetting) {
               NumberSetting numberSetting4 = (NumberSetting)setting4;
               boolean enabled3 = checkFloat2(amountF3 - 20.0F, elapsedMs - 4.0F, 128 + (guiSlideAnimationTimer4.isActive() ? 0 : 12), 18.0F, this.offsetPx4, this.offsetPx2);
               AnimationTimer animationTimer13 = animationTimer8;
               AnimationTimer animationTimer14;
               float amountF6;
               if (enabled3) {
                  animationTimer14 = animationTimer13;
                  amountF6 = 0.3F;
               } else {
                  animationTimer14 = animationTimer13;
                  amountF6 = 0.0F;
               }

               animationTimer14.interpolate(amountF6, 1.5F);
               float minVal = Math.min(1.0F, Math.max(0.0F, (float)(numberSetting4.getValue() / (numberSetting4.getMax() - numberSetting4.getMin()))));
            }

            value++;
         }
      }

      if (this.category != null && this.animationTimer2.getOutput() >= 138.0F) {
         this.lookupMap5.get(this.category).updateState2();
         int value2 = 0;
         GuiSlideAnimationTimer guiSlideAnimationTimer5 = this.lookupMap5.get(this.category);

         for (Module module5 : ZeroDayClient.resolveArrayList2(this.category)) {
            AnimationTimer animationTimer15 = this.lookupMap2.get(module5);
            float elapsedMs2 = -100.0F + this.animationTimer4.getOutput() + this.animationTimer2.getOutput() - 20.0F;
            float elapsedMs3 = this.offsetPx5 + value2 * this.offsetPx - guiSlideAnimationTimer5.getAngle();
            boolean enabled4 = checkFloat2(elapsedMs2 - 20.0F, elapsedMs3 - 4.0F, 128 + (guiSlideAnimationTimer5.isActive() ? 0 : 12), 18.0F, this.offsetPx4, this.offsetPx2);
            animationTimer15.interpolate(enabled4 ? 0.3F : 0.0F, 1.5F);
            value2++;
         }
      }

      int value3 = 0;
      Category[] categoryArr2;
      int length = (categoryArr2 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category4 = categoryArr2[idx];
         AnimationTimer animationTimer16 = this.lookupMap.get(category4);
         float amountF7 = -80.0F + this.animationTimer4.getOutput();
         float amountF8 = this.offsetPx5 + value3 * this.offsetPx;
         boolean enabled5 = checkFloat2((float)(amountF7 - 20.0F), (float)(amountF8 - 4.0F), (float)100.0F, (float)17.5F, this.offsetPx4, this.offsetPx2);
         animationTimer16.interpolate(enabled5 ? 0.3F : 0.0F, 1.5F);
         value3++;
      }

      if (this.animationTimer3 != null) {
         this.animationTimer3.interpolate(0.0F, 2.0F);
      }

      if (this.animationTimer2 != null) {
         this.animationTimer2.interpolate(!this.hasEntityRenderer ? 0 : (this.category == null ? 0 : 140), 2.0F);
      }

      if (this.animationTimer5 != null) {
         this.animationTimer5.interpolate(!this.hasEntityRenderer ? 0 : (this.module2 == null ? 0 : 150), 2.0F);
      }

      if (this.animationTimer != null) {
         this.animationTimer.interpolate(0.0F, 2.0F);
      }
   }

   public void updateCategory(Category category5) {
      this.category2 = this.category;
      this.category = category5;
      this.animationTimer = this.animationTimer2;
      this.animationTimer2 = new AnimationTimer();
      this.resetState2();
   }

   public void updateModule(Module module6) {
      this.module = this.module2;
      this.module2 = module6;
      this.animationTimer3 = this.animationTimer5;
      this.animationTimer5 = new AnimationTimer();
   }

   @Override
   public void initGui() {
      
      this.hasEntityRenderer = true;
      ScaledResolution scaledRes3 = new ScaledResolution(Minecraft.getMinecraft());
      this.animationTimer4.setImmediate(0.0F);
      this.lookupMap.clear();
      this.lookupMap5.clear();
      this.lookupMap4.clear();
      Category[] categoryArr3;
      int length = (categoryArr3 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category6 = categoryArr3[idx];
         this.lookupMap.put(category6, new AnimationTimer());
         this.lookupMap5
            .put(category6, new GuiSlideAnimationTimer(ZeroDayClient.resolveArrayList2(category6).size() * this.offsetPx - scaledRes3.getScaledHeight() + this.offsetPx5, this.offsetPx));
      }

      this.lookupMap2.clear();
      this.lookupMap3.clear();

      for (Module module7 : ZeroDayClient.modules) {
         this.lookupMap2.put(module7, new AnimationTimer());
         this.lookupMap4
            .put(module7, new GuiSlideAnimationTimer(module7.settings.size() * this.offsetPx - scaledRes3.getScaledHeight() + this.offsetPx5, this.offsetPx));

         for (Setting setting5 : module7.settings) {
            this.lookupMap3.put(setting5, new AnimationTimer());
         }
      }

      if (ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void resetState2() {
      this.module = this.module2;
      this.module2 = null;
      this.animationTimer3 = this.animationTimer5;
      this.animationTimer5 = null;
   }

   public void updateState() {
      this.category2 = this.category;
      this.category = null;
      this.animationTimer = this.animationTimer2;
      this.animationTimer2 = null;
      this.resetState2();
   }

   public void renderCategory(Category category7, AnimationTimer animationTimer17, int value, int value2, ScaledResolution scaledRes4, Color color3) {
      
      
      
      
      GuiSlideAnimationTimer guiSlideAnimationTimer6 = this.lookupMap5.get(category7);
      float amountF = -98.0F + this.animationTimer4.getOutput() + animationTimer17.getOutput() + 90.0F;
      float amountF2 = -120.0F + this.animationTimer4.getOutput() + animationTimer17.getOutput();
      if (this.animationTimer2 == animationTimer17 && checkFloat2(amountF2 - 20.0F, 0.0F, 128 + (guiSlideAnimationTimer6.isActive() ? 0 : 12), scaledRes4.getScaledHeight(), value, value2)) {
         guiSlideAnimationTimer6.updateState();
      }

      if (guiSlideAnimationTimer6.isActive()) {
         Gui.processDouble9(amountF, this.offsetPx5, amountF + 4.0F, scaledRes4.getScaledHeight() - this.offsetPx5, -13619152);
         float amountF3 = scaledRes4.getScaledHeight() - this.offsetPx5 - this.offsetPx5;
         float amountF4 = guiSlideAnimationTimer6.getAngle() / guiSlideAnimationTimer6.renderPos;
         Gui.processDouble9(
            amountF, this.offsetPx5 + amountF3 / 2.0F * amountF4, amountF + 4.0F, this.offsetPx5 + amountF3 / 2.0F * amountF4 + amountF3 / 2.0F, -11513776
         );
      }

      int value3 = 0;

      for (Module module8 : ZeroDayClient.resolveArrayList2(category7)) {
         AnimationTimer animationTimer18 = this.lookupMap2.get(module8);
         float elapsedMs = this.offsetPx5 + value3 * this.offsetPx - guiSlideAnimationTimer6.getAngle();
         processFloat6(amountF2 - 20.0F, elapsedMs - 5.0F, 128 + (guiSlideAnimationTimer6.isActive() ? 0 : 12), 18.0F, new Color(1.0F, 1.0F, 1.0F, animationTimer18.getOutput()).getRGB());
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer14.resolveIndex10(module8.getName(), amountF2, elapsedMs, module8.isEnabled() ? color3.getRGB() : -1);
         if (!module8.settings.isEmpty()) {
            FontManager.customFontRenderer14.resolveIndex10("+", amountF2 + 100.0F + (guiSlideAnimationTimer6.isActive() ? -4 : 6), elapsedMs, module8.isEnabled() ? color3.getRGB() : -1);
         }

         value3++;
      }

      Gui.processDouble9(0.0, 0.0, this.animationTimer4.getOutput() + animationTimer17.getOutput(), this.offsetPx5 - 5, -12566464);
      FontManager.customFontRenderer21.resolveIndex10(category7.getNameText(), amountF2, this.offsetPx5 - 19, -1);
   }

   @Override
   public void drawScreen(int offsetPx4, int offsetPx2, float partialTicks) {
      
      
      
      
      
      
      
      this.offsetPx4 = offsetPx4;
      this.offsetPx2 = offsetPx2;
      ScaledResolution scaledRes5 = new ScaledResolution(Minecraft.getMinecraft());
      Color color4 = new Color(ZeroDayClient.getIndex());
      float amountF = !this.hasEntityRenderer || this.category2 != null && this.category == null
         ? (this.animationTimer2 != null ? this.animationTimer2.getOutput() : this.animationTimer.getOutput())
         : 140.0F * (this.animationTimer4.getOutput() / 100.0F);
      if (this.module != null) {
         Gui.processDouble9(
            0.0,
            0.0,
            this.animationTimer4.getOutput() + amountF + this.animationTimer3.getOutput(),
            scaledRes5.getScaledHeight(),
            -12566464
         );
      }

      if (this.module != null && this.animationTimer3.getOutput() > 0.1) {
         this.renderModule(this.module, this.animationTimer3, offsetPx4, offsetPx2, scaledRes5, color4);
      }

      if (this.module2 != null) {
         Gui.processDouble9(
            0.0,
            0.0,
            this.animationTimer4.getOutput() + amountF + this.animationTimer5.getOutput(),
            scaledRes5.getScaledHeight(),
            -12566464
         );
      }

      if (this.module2 != null && this.animationTimer5.getOutput() > 0.1) {
         this.renderModule(this.module2, this.animationTimer5, offsetPx4, offsetPx2, scaledRes5, color4);
      }

      if (this.category2 != null) {
         Gui.processDouble9(
            0.0,
            0.0,
            this.animationTimer4.getOutput() + this.animationTimer.getOutput(),
            scaledRes5.getScaledHeight(),
            -12566464
         );
      }

      if (this.category2 != null) {
         this.renderCategory(this.category2, this.animationTimer, offsetPx4, offsetPx2, scaledRes5, color4);
      }

      if (this.category != null) {
         Gui.processDouble9(
            0.0,
            0.0,
            this.animationTimer4.getOutput() + this.animationTimer2.getOutput(),
            scaledRes5.getScaledHeight(),
            -12566464
         );
      }

      if (this.category != null) {
         this.renderCategory(this.category, this.animationTimer2, offsetPx4, offsetPx2, scaledRes5, color4);
      }

      Gui.processDouble9(0.0, 0.0, this.animationTimer4.getOutput(), scaledRes5.getScaledHeight(), -12566464);
      int value = 0;
      float amountF2 = 0.0F;
      Category[] categoryArr4;
      int length = (categoryArr4 = Category.values()).length;

      for (int idx = 0; idx < length; idx++) {
         Category category8 = categoryArr4[idx];
         AnimationTimer animationTimer19 = this.lookupMap.get(category8);
         amountF2 = -80.0F + this.animationTimer4.getOutput();
         float amountF3 = this.offsetPx5 + value * this.offsetPx;
         this.canAcceptString(category8.getNameText(), amountF2, amountF3, 3.0F, FontManager.customFontRenderer14, offsetPx4, offsetPx2);
         processFloat6(
            (float)(amountF2 - 20.0F), (float)(amountF3 - 5.0F), (float)100.0F, (float)18.0F, new Color(1.0F, 1.0F, 1.0F, animationTimer19.getOutput()).getRGB()
         );
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer14.resolveIndex10(category8.getNameText(), amountF2, amountF3, -1);
         value++;
      }

      FontManager.customFontRenderer21.resolveIndex10("ZeroDay", amountF2, this.offsetPx5 - 19, -1);
   }

   public boolean canAcceptString(String str, float amountF, float amountF2, float amountF3, CustomFontRenderer font2, int value, int value2) {
      
      
      
      return value >= amountF - amountF3
         && value2 >= amountF2 - amountF3
         && value < font2.resolveIndex4(str) + amountF + amountF3
         && value2 < font2.getHeight() + amountF2 + amountF3;
   }

   public void mouseReleased(int mouseX, int mouseY, int state) {
      this.resetState();
   }
}
