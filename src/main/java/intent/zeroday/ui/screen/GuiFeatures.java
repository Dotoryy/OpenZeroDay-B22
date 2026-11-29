package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.GuiFeaturesGuiFeatures;
import intent.zeroday.util.GuiFeaturesModeType;
import intent.zeroday.util.GuiFeaturesUtil;
import intent.zeroday.util.GuiFeaturesGuiHelper;
import intent.zeroday.util.GuiFeaturesUtilHelper;
import intent.zeroday.util.GuiFeaturesHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.main.Main;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class GuiFeatures extends GuiScreen {
   public transient FontRenderer fontRenderer;
   private transient int dWheel;
   private transient GuiScreen guiScreen;
   public transient GuiFeaturesHelper guiFeaturesHelper;
   public transient GuiFeaturesHelper guiFeaturesHelper2;
   public transient List<GuiFeaturesUtil> entries;
   private transient float infinite;

   public String resolveString(GuiFeaturesGuiFeatures guiFeaturesGuiFeatures) {
      
      return guiFeaturesGuiFeatures.guiFeaturesModeType == GuiFeaturesModeType.MOVED
         ? "\u00a7e"
         : (
            guiFeaturesGuiFeatures.guiFeaturesModeType == GuiFeaturesModeType.COMING
               ? "\u00a7d"
               : (
                  guiFeaturesGuiFeatures.guiFeaturesModeType == GuiFeaturesModeType.NEW_MODE
                     ? "\u00a7a"
                     : (
                        guiFeaturesGuiFeatures.guiFeaturesModeType == GuiFeaturesModeType.UPDATED
                           ? "\u00a76"
                           : (guiFeaturesGuiFeatures.guiFeaturesModeType == GuiFeaturesModeType.REMOVED ? "\u00a7c" : "\u00a7b")
                     )
               )
         );
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.dWheel < 0) {
         this.dWheel = 0;
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   public GuiFeatures(GuiScreen guiScreen2) {
      super();
      
      this.guiFeaturesHelper = new GuiFeatures$1(this);
      this.guiFeaturesHelper2 = new GuiFeatures$2(this);
      this.entries = new ArrayList<>();
      this.fontRenderer = Minecraft.getMinecraft().fontRendererObj;
      this.guiScreen = guiScreen2;
      this.entries.add(new GuiFeaturesGuiHelper("Features"));
      this.entries.add(new GuiFeaturesGuiFeatures("Multi-Version Support 1.7-1.19", GuiFeaturesModeType.SPECIAL));
      this.entries.add(new GuiFeaturesGuiFeatures("IRC - ZeroDay & Intent Client Chat", GuiFeaturesModeType.SPECIAL));
      this.entries.add(new GuiFeaturesGuiFeatures("Full Microsoft Login Support", GuiFeaturesModeType.SPECIAL));
      this.entries.add(new GuiFeaturesGuiHelper("UI"));
      this.entries.add(new GuiFeaturesGuiFeatures("ZeroDay Hotbar Stats Theme", GuiFeaturesModeType.NEW_MODE));
      this.entries.add(new GuiFeaturesGuiFeatures("ClickGUI Search Bar", GuiFeaturesModeType.NEW_MODE));
      this.entries.add(new GuiFeaturesGuiFeatures("See keybinds beside module name in ClickGUI", GuiFeaturesModeType.NEW_MODE));
      this.entries.add(new GuiFeaturesGuiFeatures("Made ClickGUI more compact", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiHelper("Security"));
      this.entries.add(new GuiFeaturesGuiFeatures("Attempted Exploit Notifications (Resource pack, Log4j, etc)", GuiFeaturesModeType.NEW_MODE));
      this.entries.add(new GuiFeaturesGuiHelper("Cheats"));
      this.entries.add(new GuiFeaturesGuiFeatures("Watchdog Disabler ft. Vince, Ai", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("Hypixel NoSlow ft. Flashy", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("Scaffold NoSprint works now", GuiFeaturesModeType.UPDATED));
      this.entries
         .add(new GuiFeaturesGuiFeatures("KillAura Autoblock now only blocks when appropriate; to enhance reach and mitigate rubberbanding", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("InvManager now ensures blocks in hotbar", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("HentaiExplorer - Added volume control", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("Fixed AutoPlay for Hypixel", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("Integrated NameTags with IRC", GuiFeaturesModeType.UPDATED));
      this.entries.add(new GuiFeaturesGuiFeatures("Verbose Browser Window Lock Indicator", GuiFeaturesModeType.NEW_MODE));
      this.entries.add(new GuiFeaturesGuiHelper("Fixes"));
      this.entries.add(new GuiFeaturesGuiFeatures("ClickGUI buttons clickable out of boundary", GuiFeaturesModeType.UPDATED));
   }

   @Override
   public void initGui() {
      
      this.dWheel = 0;
      
      GuiFeaturesUtilHelper.updateString("Changelog");
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, scaledRes.getScaledHeight() - 35, "Done"));
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      if (guiButton.enabled) {
         if (guiButton.id == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      this.drawDefaultBackground();
      ScaledResolution scaledRes2 = new ScaledResolution(this.mc);
      this.applyLong6();
      FontManager.customFontRenderer28.resolveIndex9("\u00a7aZeroDay b" + ZeroDayClient.clientBuildVersion + (Main.AMwtKG ? " \u00a7f(DEV)" : ""), 10.0F, 10.0F, -1);
      if (Float.isNaN(this.infinite) || Float.isInfinite(this.infinite)) {
         this.infinite = 0.0F;
      }

      if (this.infinite < this.dWheel) {
         this.infinite = (float)(this.infinite + (this.dWheel - this.infinite) / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      if (this.infinite > this.dWheel) {
         this.infinite = (float)(this.infinite + (this.dWheel - this.infinite) / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      boolean enabled = false;
      int value = 0;
      short shortData = 14;
      Object target = null;

      for (GuiFeaturesUtil guiFeaturesUtil : this.entries) {
         if (guiFeaturesUtil instanceof GuiFeaturesGuiFeatures) {
            GuiFeaturesGuiFeatures guiFeaturesGuiFeatures2 = (GuiFeaturesGuiFeatures)guiFeaturesUtil;
            if (value > scaledRes2.getScaledHeight() - 100) {
               shortData += 204;
               value = 0;
            }

            float amountF = (FontManager.customFontRenderer15.resolveList(guiFeaturesGuiFeatures2.getLabelText(), 180.0).size() - 1) * 11;
            double amountD = shortData - 10 - this.infinite + 4.0F;
            double amountD2 = 40 + value - 4;
            double amountD3 = shortData + 190 - this.infinite - 4.0F;
            double amountD4 = 40 + value + 20 + amountF;
            double amountD5 = amountD3;
            double amountD6 = amountD2;
            double amountD7 = amountD;
            double amountD8;
            int value2;
            if (enabled) {
               amountD = amountD7;
               amountD2 = amountD6;
               amountD3 = amountD5;
               amountD8 = amountD4;
               value2 = -1879048192;
            } else {
               amountD = amountD7;
               amountD2 = amountD6;
               amountD3 = amountD5;
               amountD8 = amountD4;
               value2 = -1442840576;
            }

            Gui.processDouble9(amountD, amountD2, amountD3, amountD8, value2);
            FontManager.customFontRenderer17.resolveIndex9(guiFeaturesGuiFeatures2.guiFeaturesModeType.labelText, shortData - this.infinite, 40 + value, -1);
            FontManager.customFontRenderer15
               .resolveAngle7(
                  this.resolveString(guiFeaturesGuiFeatures2) + guiFeaturesGuiFeatures2.getLabelText(),
                  shortData - this.infinite,
                  49 + value,
                  180.0,
                  -1,
                  11.0F,
                  this.guiFeaturesHelper
               );
            value = (int)(value + (24.0F + amountF));
            enabled = !enabled;
         }

         if (guiFeaturesUtil instanceof GuiFeaturesGuiHelper) {
            GuiFeaturesGuiHelper guiFeaturesGuiHelper = (GuiFeaturesGuiHelper)guiFeaturesUtil;
            float amountF2 = (FontManager.customFontRenderer15.resolveList(guiFeaturesGuiHelper.getLabelText(), 180.0).size() - 1) * 11;
            if (value + 24 + amountF2 > scaledRes2.getScaledHeight() - 100) {
               if (value + 24 + amountF2 > scaledRes2.getScaledHeight() - 100) {
                  shortData += 204;
                  value = 0;
               }
            } else if (value > scaledRes2.getScaledHeight() - 100) {
               shortData += 204;
               value = 0;
            }

            double amountD9 = shortData - 10 - this.infinite;
            double amountD10 = 40 + value - 4;
            double amountD11 = shortData + 190 - this.infinite;
            double amountD12 = 40 + value + 20 + amountF2;
            double amountD13 = amountD11;
            double amountD14 = amountD10;
            double amountD15 = amountD9;
            double amountD16;
            int value3;
            if (enabled) {
               amountD9 = amountD15;
               amountD10 = amountD14;
               amountD11 = amountD13;
               amountD16 = amountD12;
               value3 = -1879048192;
            } else {
               amountD9 = amountD15;
               amountD10 = amountD14;
               amountD11 = amountD13;
               amountD16 = amountD12;
               value3 = -1442840576;
            }

            Gui.processDouble9(amountD9, amountD10, amountD11, amountD16, value3);
            FontManager.customFontRenderer28
               .resolveAngle7(guiFeaturesGuiHelper.getLabelText().toUpperCase(), shortData - this.infinite, 41 + value, 180.0, -1, 11.0F, this.guiFeaturesHelper2);
            value = (int)(value + (24.0F + amountF2));
            enabled = !enabled;
         }
      }

      if (shortData + 190 > scaledRes2.getScaledWidth() + this.dWheel) {
         if (Mouse.hasWheel()) {
            int dWheel = Mouse.getDWheel();
            if (dWheel < 0) {
               this.dWheel += 26;
               if (this.dWheel < 0) {
                  this.dWheel = 0;
               }
            } else if (dWheel > 0) {
               this.dWheel -= 26;
               if (this.dWheel < 0) {
                  this.dWheel = 0;
               }
            }
         }

         if (Keyboard.isKeyDown(200)) {
            this.dWheel -= 26;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         } else if (Keyboard.isKeyDown(208)) {
            this.dWheel += 26;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         }
      } else {
         if (Mouse.hasWheel()) {
            int dWheel2 = Mouse.getDWheel();
            if (dWheel2 < 0) {
               if (this.dWheel < 0) {
                  this.dWheel = 0;
               }
            } else if (dWheel2 > 0) {
               this.dWheel -= 26;
               if (this.dWheel < 0) {
                  this.dWheel = 0;
               }
            }
         }

         if (Keyboard.isKeyDown(200)) {
            this.dWheel -= 26;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         } else if (Keyboard.isKeyDown(208) && this.dWheel < 0) {
            this.dWheel = 0;
         }
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }
}
