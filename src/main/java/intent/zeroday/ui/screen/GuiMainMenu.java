package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.meme.Speak;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class GuiMainMenu extends GuiScreen {
   private transient float renderPos;
   private transient float renderPos2;
   public transient String viewHeight;
   public transient int dWheel;
   public transient boolean hasViewHeight;
   public transient TimerUtil timerUtil;
   public transient TimerUtil timerUtil2;
   transient int offsetPx;
   public transient String mainMenuText;
   private transient int offsetPx2;
   public static List<String> entries = Arrays.asList(
      "a",
      "b",
      "c",
      "d",
      "e",
      "f",
      "g",
      "h",
      "i",
      "j",
      "k",
      "l",
      "m",
      "n",
      "o",
      "p",
      "q",
      "r",
      "s",
      "t",
      "u",
      "v",
      "w",
      "x",
      "y",
      "z",
      " ",
      "1",
      "2",
      "3",
      "4",
      "5",
      "6",
      "7",
      "8",
      "9",
      "0",
      "!",
      "@",
      "#",
      "$",
      "%",
      "^",
      "&",
      "*",
      "(",
      ")",
      "<",
      ">",
      "?",
      "-",
      "=",
      "_",
      "+",
      "[",
      "]",
      "{",
      "}",
      ";",
      "'",
      ",",
      ".",
      ":",
      "`",
      "~",
      "|",
      "/"
   );
   transient GuiScreen guiScreen;
   private transient int shaderResourceLocations;

   public GuiMainMenu(GuiScreen guiScreen2) {
      super();
      
      this.offsetPx = 0;
      this.viewHeight = "";
      this.timerUtil = new TimerUtil();
      this.timerUtil2 = new TimerUtil();
      this.mainMenuText = "Main Menu";
      this.guiScreen = guiScreen2;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      if (this.renderPos2 < 0.0F) {
         this.renderPos2 = 0.0F;
      }

      if (this.mainMenuText.equals("Add New Message")) {
         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 75, (int)(this.height / 2 - 7.5F), 150, 12, mouseX, mouseY)) {
            this.hasViewHeight = true;
         } else {
            this.hasViewHeight = false;
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            this.mainMenuText = "Main Menu";
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            Speak.copyOnWriteArrayList.add(this.viewHeight);
            
            this.viewHeight = "";
            
            GuiFalseZeroDevelop.writeFile(GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages"), Speak.copyOnWriteArrayList, true);
            this.mainMenuText = "Main Menu";
         }
      } else if (this.mainMenuText.equals("Confirm Delete")) {
         if (net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            this.mainMenuText = "Main Menu";
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            Speak.copyOnWriteArrayList.clear();
            
            
            GuiFalseZeroDevelop.writeFile(GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages"), Speak.copyOnWriteArrayList, true);
            this.mainMenuText = "Main Menu";
         }
      } else {
         if (this.mainMenuText.equals("Main Menu")) {
            float amountF = this.renderPos2 * this.mc.timer.renderPartialTicks + this.renderPos * (1.0F - this.mc.timer.renderPartialTicks);
            int value = 0;
            if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 - 75, 200, 129, mouseX, mouseY)) {
               for (String str : Speak.copyOnWriteArrayList) {
                  if (!str.isEmpty()) {
                     if (this.checkString2(str, this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13 * value + 13 - amountF, mouseX, mouseY)) {
                        Speak.copyOnWriteArrayList.remove(Speak.copyOnWriteArrayList.indexOf(str));
                        
                        
                        GuiFalseZeroDevelop.writeFile(GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages"), Speak.copyOnWriteArrayList, true);
                     }

                     value++;
                  }
               }
            }

            if (net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
               this.mainMenuText = "Confirm Delete";
            }

            if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
               this.mainMenuText = "Add New Message";
            }
         }
      }
   }

   @Override
   public void updateScreen() {
      
      super.updateScreen();
      this.offsetPx2++;
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void initGui() {
      
      if (((Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }

      this.shaderResourceLocations = 0;
      this.mainMenuText = "Main Menu";
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      if (this.hasViewHeight) {
         if (entries.contains(String.valueOf(typedChar).toLowerCase())) {
            this.viewHeight = this.viewHeight + typedChar;
         }

         if (keyCode == 14) {
            this.timerUtil.reset();
            if (!this.viewHeight.isEmpty()) {
               this.viewHeight = this.viewHeight.substring(0, this.viewHeight.length() - 1);
            }
         }

         if (keyCode == 1) {
            this.hasViewHeight = false;
         }

         if (keyCode == 14 && isCtrlKeyDown()) {
            this.viewHeight = "";
         }

         if (isKeyComboCtrlV(keyCode)) {
            this.viewHeight = this.viewHeight + getClipboardString();
         }
      } else {
         if (keyCode == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      float amountF = this.renderPos2 * this.mc.timer.renderPartialTicks + this.renderPos * (1.0F - this.mc.timer.renderPartialTicks);
      if (Mouse.hasWheel()) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0) {
            if (Speak.copyOnWriteArrayList.size() * 13 >= this.dWheel + 100) {
               this.dWheel += 13;
            }

            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         } else if (dWheel > 0) {
            this.dWheel -= 13;
            if (this.dWheel < 0) {
               this.dWheel = 0;
            }
         }
      }

      new ScaledResolution(this.mc);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      processDouble9(
         (double)(this.width / 2 - 100),
         (double)(this.height / 2 - 75),
         (double)(this.width / 2 + 100),
         (double)(this.height / 2 + 54),
         -1879048192
      );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer28
         .resolveIndex9(
            this.mainMenuText.equals("Main Menu")
               ? "Edit Speak Messages"
               : (this.mainMenuText.equals("Confirm Delete") ? "Delete All" : "Add New Message"),
            this.width / 2 - 100 + 6,
            this.height / 2 - 75 + 6,
            -1
         );
      if (this.mainMenuText.equals("Main Menu")) {
         int value = 0;
         GuiMusicEntityLiving.renderAngle5(this.width / 2 - 100, this.height / 2 - 48, this.width / 2 + 100, this.height / 2 + 54);

         for (String str : Speak.copyOnWriteArrayList) {
            if (!str.isEmpty()) {
               boolean enabled = net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 - 75, 200, 129, mouseX, mouseY)
                  ? this.checkString2(str, this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13 * value + 13 - amountF, mouseX, mouseY)
                  : false;
               CustomFontRenderer font2 = FontManager.customFontRenderer15;
               StringBuilder builder;
               StringBuilder builder2 = builder = null;
               CustomFontRenderer font3 = font2;
               StringBuilder builder3;
               StringBuilder builder4;
               String str2;
               if (enabled) {
                  font2 = font3;
                  builder3 = builder2;
                  builder4 = builder;
                  str2 = "- ";
               } else {
                  font2 = font3;
                  builder3 = builder2;
                  builder4 = builder;
                  str2 = "";
               }

               builder3 = new StringBuilder(String.valueOf(str2));
               String toString = builder3.append(str).toString();
               float amountF2 = this.width / 2 - 100 + 10;
               float amountF3 = this.height / 2 - 75 + 20 + 13 * value + 13 - amountF;
               float amountF4 = amountF2;
               String str3 = toString;
               CustomFontRenderer font4 = font2;
               String str4;
               float amountF5;
               float amountF6;
               int value2;
               if (enabled) {
                  font2 = font4;
                  str4 = str3;
                  amountF5 = amountF4;
                  amountF6 = amountF3;
                  value2 = -43691;
               } else {
                  font2 = font4;
                  str4 = str3;
                  amountF5 = amountF4;
                  amountF6 = amountF3;
                  value2 = -1;
               }

               font2.resolveIndex9(str4, amountF5, amountF6, value2);
               value++;
            }
         }

         GuiMusicEntityLiving.renderOverlay();
         if (value == 0) {
            FontManager.customFontRenderer15.resolveIndex9("Empty, add a message.", this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13, -2236963);
         }

         processDouble9(
            this.width / 2 + 0.5F,
            this.height / 2 + 55,
            this.width / 2 + 100,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveIndex9(
               "- Delete All",
               this.width / 2 + 23.25F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -43691 : -1
            );
         processDouble9(
            this.width / 2 - 100,
            this.height / 2 + 55,
            this.width / 2 - 0.5F,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveIndex9(
               "+ New Message",
               this.width / 2 - 86.5F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -5592406 : -1
            );
      }

      if (this.mainMenuText.equals("Confirm Delete")) {
         processDouble9(
            this.width / 2 + 0.5F,
            this.height / 2 + 55,
            this.width / 2 + 100,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "Back",
               this.width / 2 + 0.5F + 48.0F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)
                  ? -5592406
                  : -1
            );
         processDouble9(
            this.width / 2 - 100,
            this.height / 2 + 55,
            this.width / 2 - 0.5F,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "Delete All",
               this.width / 2 - 100 + 49,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -43691 : -1
            );
         FontManager.customFontRenderer15.resolveAngle6("Confirm Deletion of", this.width / 2, this.height / 2 - 16, -1);
         FontManager.customFontRenderer28.resolveAngle6(String.valueOf(Speak.copyOnWriteArrayList.size()), this.width / 2, this.height / 2 - 6, -1);
         FontManager.customFontRenderer15.resolveAngle6("message(s)", this.width / 2, this.height / 2 + 10, -1);
      }

      if (this.mainMenuText.equals("Add New Message")) {
         processDouble9(
            this.width / 2 + 0.5F,
            this.height / 2 + 55,
            this.width / 2 + 100,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "Add Message",
               this.width / 2 + 0.5F + 48.0F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)
                  ? -11141291
                  : -1
            );
         processDouble9(
            this.width / 2 - 100,
            this.height / 2 + 55,
            this.width / 2 - 0.5F,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "Back",
               this.width / 2 - 100 + 49,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -5592406 : -1
            );
         processDouble9(this.width / 2 - 75, this.height / 2 + 4.0F, this.width / 2 + 75, this.height / 2 + 5.5F, -1);
         GuiMusicEntityLiving.renderAngle5(this.width / 2 - 75, this.height / 2 - 7.5F, this.width / 2 + 75, this.height / 2 + 5.5F);
         FontManager.customFontRenderer15
            .resolveIndex9(
               this.viewHeight.isEmpty() && !this.hasViewHeight ? "Message" : this.viewHeight + "|",
               this.width / 2
                  - 75
                  + 1
                  - (
                     FontManager.customFontRenderer15.resolveIndex4(this.viewHeight) > 145
                        ? FontManager.customFontRenderer15.resolveIndex4(this.viewHeight) - 145
                        : 0
                  ),
               this.height / 2 - 7.5F,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 75, (int)(this.height / 2 - 7.5F), 150, 12, mouseX, mouseY)
                  ? -5592406
                  : -1
            );
         GuiMusicEntityLiving.renderOverlay();
         if (!Keyboard.isKeyDown(14)) {
            this.timerUtil.reset();
         }

         if (this.hasViewHeight
            && this.timerUtil.hasTimeElapsed(500L, false)
            && Keyboard.isKeyDown(14)
            && this.timerUtil2.hasTimeElapsed(100L, true)
            && !this.viewHeight.isEmpty()) {
            this.viewHeight = this.viewHeight.substring(0, this.viewHeight.length() - 1);
         }
      }

      if (Keyboard.isKeyDown(200)) {
         this.dWheel -= 13;
         if (this.dWheel < 0) {
            this.dWheel = 0;
         }
      } else if (Keyboard.isKeyDown(208)) {
         if (Speak.copyOnWriteArrayList.size() * 13 >= this.dWheel + 100) {
            this.dWheel += 13;
         }

         if (this.dWheel < 0) {
            this.dWheel = 0;
         }
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public boolean checkString2(String str, float amountF, float amountF2, int value, int value2) {
      
      
      return value >= amountF
         && value2 >= amountF2
         && value <= FontManager.customFontRenderer15.resolveIndex4(str) + amountF
         && value2 <= FontManager.customFontRenderer15.getHeight() + amountF2;
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      switch (guiButton.id) {
         case 1:
            this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   @Override
   public void processFloat(float amountF) {
      this.renderPos = this.renderPos2;
      if (this.renderPos2 < this.dWheel) {
         this.renderPos2 = (float)(this.renderPos2 + ((this.dWheel - this.renderPos2) / 3.0F + (0.01)));
      }

      if (this.renderPos2 > this.dWheel) {
         this.renderPos2 = (float)(this.renderPos2 + ((this.dWheel - this.renderPos2) / 3.0F - (0.01)));
      }
   }
}
