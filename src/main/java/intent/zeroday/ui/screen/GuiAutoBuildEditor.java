package intent.zeroday.ui.screen;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.meme.Speak;
import intent.zeroday.module.impl.player.AutoBuild;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.GuiAutoHelper;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.commons.io.FilenameUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class GuiAutoBuildEditor extends GuiScreen {
   transient List<GuiAutoHelper> entries;
   public transient GuiAutoHelper guiAutoHelper;
   private transient int shaderResourceLocations;
   transient int offsetPx;
   public static List<String> entries2 = Arrays.asList(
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
   public transient TimerUtil timerUtil;
   private transient float renderPos;
   public transient String intValueArray2;
   private transient float renderPos2;
   public transient String mainMenuText;
   public transient GuiScreen guiScreen;
   public transient TimerUtil timerUtil2;
   transient int[] intValueArray;
   public transient boolean hasViewHeight;
   private transient int offsetPx2;
   public transient int dWheel;
   public transient boolean hasViewHeight2;

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public static final int[][] transformIndexArray(int[][] intValArr) {
      if (intValArr == null) {
         return null;
      }

      int[][] intValArr2 = new int[intValArr.length][];

      for (int idx = 0; idx < intValArr.length; idx++) {
         intValArr2[idx] = (int[])intValArr[idx].clone();
      }

      return intValArr2;
   }

   public GuiAutoHelper resolveGuiAutoHelper(File file) {
      GuiAutoHelper guiAutoHelper2 = new GuiAutoHelper(FilenameUtils.removeExtension(file.getName()), null);
      int[][] intValArr3 = new int[][]{new int[6], new int[6], new int[6], new int[6], new int[6], new int[6]};
      int value = 0;

      for (String str : GuiFalseZeroDevelop.resolveList(file)) {
         if (!str.isEmpty()) {
            String[] textArr = str.split(",");
            if (textArr.length >= 6) {
               int value2 = 0;
               String[] textArr2 = textArr;
               int length = textArr.length;

               for (int idx = 0; idx < length; idx++) {
                  String str2 = textArr2[idx];
                  intValArr3[value][value2] = Integer.parseInt(str2);
                  value2++;
               }
            }

            value++;
         }
      }

      guiAutoHelper2.setIntValueArray(intValArr3);
      return guiAutoHelper2;
   }

   @Override
   public boolean checkString2(String str, float amountF, float amountF2, int value, int value2) {
      
      
      return value >= amountF
         && value2 >= amountF2
         && value <= FontManager.customFontRenderer15.resolveIndex4(str) + amountF
         && value2 <= FontManager.customFontRenderer15.getHeight() + amountF2;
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

   @Override
   public void updateScreen() {
      
      super.updateScreen();
      this.offsetPx2++;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      if (this.renderPos2 < 0.0F) {
         this.renderPos2 = 0.0F;
      }

      float amountF = this.renderPos2 * this.mc.timer.renderPartialTicks + this.renderPos * (1.0F - this.mc.timer.renderPartialTicks);
      if (this.mainMenuText.equals("Editor")) {
         if (net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            this.guiAutoHelper.setIntValueArray(new int[][]{new int[6], new int[6], new int[6], new int[6], new int[6], new int[6]});
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray2 = transformIndexArray(this.guiAutoHelper.getIntValueArray());
            
            
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray = transformIndexArray(this.guiAutoHelper.getIntValueArray());

            for (int idx = 0; idx < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray.length; idx++) {
               for (int idx2 = 0; idx2 < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx].length; idx2++) {
                  ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx][idx2] = ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx][idx2]
                        == 1
                     ? 0
                     : 1;
               }
            }

            if (this.guiAutoHelper.getLabelText().equals("New-5286")) {
               this.mainMenuText = "Name Blueprint";
               return;
            }

            this.updateState();
            this.mainMenuText = "Main Menu";
            return;
         }

         for (int idx3 = 0; idx3 < this.guiAutoHelper.getIntValueArray().length; idx3++) {
            for (int idx4 = 0; idx4 < this.guiAutoHelper.getIntValueArray()[idx3].length; idx4++) {
               if (net.minecraft.client.gui.GuiMainMenu.checkInt(
                  this.width / 2 - 45 + idx3 * 15 + 1, this.height / 2 - 45 + idx4 * 15 + 1, 13, 13, mouseX, mouseY
               )) {
                  this.hasViewHeight = true;
                  this.intValueArray = new int[]{idx4, idx3};
                  this.guiAutoHelper.getIntValueArray()[idx4][idx3] = this.guiAutoHelper.getIntValueArray()[idx4][idx3] == 1 ? 0 : 1;
               }
            }
         }
      }

      if (this.mainMenuText.equalsIgnoreCase("Name Blueprint")) {
         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 75, (int)(this.height / 2 - 7.5F), 150, 12, mouseX, mouseY)) {
            this.hasViewHeight2 = true;
         } else {
            this.hasViewHeight2 = false;
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt((int)(this.width / 2 + 0.5F), this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            this.mainMenuText = "Main Menu";
            this.entries.remove(this.guiAutoHelper);
            this.guiAutoHelper = null;
            this.updateState();
            this.intValueArray2 = "";
            return;
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY)) {
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray2 = transformIndexArray(this.guiAutoHelper.getIntValueArray());
            
            
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray = transformIndexArray(this.guiAutoHelper.getIntValueArray());

            for (int idx5 = 0; idx5 < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray.length; idx5++) {
               for (int idx6 = 0; idx6 < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx5].length; idx6++) {
                  ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx5][idx6] = ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx5][idx6]
                        == 1
                     ? 0
                     : 1;
               }
            }

            this.guiAutoHelper.setLabelText(this.intValueArray2);
            this.updateState();
            this.intValueArray2 = "";
            this.mainMenuText = "Main Menu";
            return;
         }
      }

      if (this.mainMenuText.equals("Main Menu")) {
         int value = 0;

         for (GuiAutoHelper guiAutoHelper3 : this.entries) {
            boolean enabled = net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 - 50, 200, 104, mouseX, mouseY)
               ? this.checkString2(guiAutoHelper3.getLabelText(), this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13 * value + 13 - amountF, mouseX, mouseY)
               : false;
            if (enabled) {
               this.guiAutoHelper = guiAutoHelper3;
               
               
               ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray2 = transformIndexArray(this.guiAutoHelper.getIntValueArray());
               
               
               ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray = transformIndexArray(this.guiAutoHelper.getIntValueArray());

               for (int idx7 = 0; idx7 < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray.length; idx7++) {
                  for (int idx8 = 0; idx8 < ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx7].length; idx8++) {
                     ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx7][idx8] = ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray[idx7][idx8]
                           == 1
                        ? 0
                        : 1;
                  }
               }
            }

            value++;
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(
               (int)(this.width / 2 - (32.5) + (67.5)), this.height / 2 + 55, 66, 20, mouseX, mouseY
            )
            && this.guiAutoHelper != null) {
            this.entries.remove(this.guiAutoHelper);
            
            this.guiAutoHelper = null;
            
            this.updateState();
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray2 = null;
            
            
            ((AutoBuild)ZeroDayClient.resolveModule("AutoBuild")).intValueArray = null;
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 32, this.height / 2 + 55, 66, 20, mouseX, mouseY)
            && this.guiAutoHelper != null) {
            this.mainMenuText = "Editor";
         }

         if (net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 66, 20, mouseX, mouseY)) {
            GuiAutoHelper guiAutoHelper4 = new GuiAutoHelper("New-5286", new int[][]{new int[6], new int[6], new int[6], new int[6], new int[6], new int[6]});
            this.guiAutoHelper = guiAutoHelper4;
            this.entries.add(guiAutoHelper4);
            this.updateState();
            this.mainMenuText = "Editor";
         }
      }
   }

   public GuiAutoBuildEditor(GuiScreen guiScreen2) {
      super();
      
      this.offsetPx = 0;
      this.intValueArray2 = "";
      this.timerUtil2 = new TimerUtil();
      this.timerUtil = new TimerUtil();
      this.mainMenuText = "Main Menu";
      this.entries = Lists.newArrayList();
      this.intValueArray = new int[0];
      this.guiScreen = guiScreen2;
   }

   public List<String> resolveList(GuiAutoHelper guiAutoHelper5) {
      String str = "";
      ArrayList newArrayList = Lists.newArrayList();

      for (int idx = 0; idx < guiAutoHelper5.getIntValueArray().length; idx++) {
         for (int idx2 = 0; idx2 < guiAutoHelper5.getIntValueArray()[idx].length; idx2++) {
            int value = guiAutoHelper5.getIntValueArray()[idx][idx2];
            str = str + value + ",";
         }

         newArrayList.add(str.substring(0, str.length() - 1));
         str = "";
      }

      return newArrayList;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      if (this.hasViewHeight2) {
         if (entries2.contains(String.valueOf(typedChar).toLowerCase())) {
            this.intValueArray2 = this.intValueArray2 + typedChar;
         }

         if (keyCode == 14) {
            this.timerUtil2.reset();
            if (!this.intValueArray2.isEmpty()) {
               this.intValueArray2 = this.intValueArray2.substring(0, this.intValueArray2.length() - 1);
            }
         }

         if (keyCode == 1) {
            this.hasViewHeight2 = false;
         }

         if (keyCode == 14 && isCtrlKeyDown()) {
            this.intValueArray2 = "";
         }

         if (isKeyComboCtrlV(keyCode)) {
            this.intValueArray2 = this.intValueArray2 + getClipboardString();
         }
      } else {
         if (keyCode == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
            this.mc.entityRenderer.theShaderGroup = null;
            this.mc.entityRenderer.shaderIndex = EntityRenderer.shaderCount;
         }
      }
   }

   public void initialize() {
      GuiAutoBuildEditor$1 guiAutoBuildEditor1 = new GuiAutoBuildEditor$1(this);
      guiAutoBuildEditor1.start();
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      switch (guiButton.id) {
         case 1:
            this.mc.displayGuiScreen(this.guiScreen);
      }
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
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      float amountF = this.renderPos2 * this.mc.timer.renderPartialTicks + this.renderPos * (1.0F - this.mc.timer.renderPartialTicks);
      if (Mouse.hasWheel()) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0) {
            if (this.entries.size() * 13 >= this.dWheel + 100) {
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
      if (this.mainMenuText.equals("Main Menu")) {
         FontManager.customFontRenderer28.resolveIndex9("AutoBuild Editor", this.width / 2 - 100 + 6, this.height / 2 - 75 + 6, -1);
         int value = 0;
         GuiMusicEntityLiving.renderAngle5(this.width / 2 - 100, this.height / 2 - 48, this.width / 2 + 100, this.height / 2 + 54);

         for (GuiAutoHelper guiAutoHelper6 : this.entries) {
            boolean enabled = net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 - 50, 200, 104, mouseX, mouseY)
               ? this.checkString2(guiAutoHelper6.getLabelText(), this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13 * value + 13 - amountF, mouseX, mouseY)
               : false;
            CustomFontRenderer font2 = FontManager.customFontRenderer15;
            String labelText = guiAutoHelper6.getLabelText();
            float amountF2 = this.width / 2 - 100 + 10;
            float amountF3 = this.height / 2 - 75 + 20 + 13 * value + 13 - amountF;
            int value2;
            if (this.guiAutoHelper == guiAutoHelper6) {
               float amountF4 = amountF3;
               float amountF5 = amountF2;
               String str = labelText;
               CustomFontRenderer font3 = font2;
               if (enabled) {
                  font2 = font3;
                  labelText = str;
                  amountF2 = amountF5;
                  amountF3 = amountF4;
                  value2 = -1862292992;
               } else {
                  font2 = font3;
                  labelText = str;
                  amountF2 = amountF5;
                  amountF3 = amountF4;
                  value2 = -22016;
               }
            } else {
               float amountF6 = amountF3;
               float amountF7 = amountF2;
               String str2 = labelText;
               CustomFontRenderer font4 = font2;
               if (enabled) {
                  font2 = font4;
                  labelText = str2;
                  amountF2 = amountF7;
                  amountF3 = amountF6;
                  value2 = -1862270977;
               } else {
                  font2 = font4;
                  labelText = str2;
                  amountF2 = amountF7;
                  amountF3 = amountF6;
                  value2 = -1;
               }
            }

            font2.resolveIndex9(labelText, amountF2, amountF3, value2);
            if (enabled) {
               for (int idx = 0; idx < guiAutoHelper6.getIntValueArray().length; idx++) {
                  for (int idx2 = 0; idx2 < guiAutoHelper6.getIntValueArray()[idx].length; idx2++) {
                     int value3 = guiAutoHelper6.getIntValueArray()[idx2][idx];
                     net.minecraft.client.gui.Gui.processDouble9(
                        (double)(this.width / 2 - 45 + idx * 10 + 1 + 75),
                        (double)(this.height / 2 - 45 + idx2 * 10 + 1),
                        (double)(this.width / 2 - 45 + (idx + 1) * 10 - 1 + 75),
                        (double)(this.height / 2 - 45 + (idx2 + 1) * 10 - 1),
                        value3 == 1 ? -1862270977 : -12303292
                     );
                  }
               }
            }

            value++;
         }

         GuiMusicEntityLiving.renderOverlay();
         if (value == 0) {
            FontManager.customFontRenderer15.resolveIndex9("No Blueprints", this.width / 2 - 100 + 10, this.height / 2 - 75 + 20 + 13 * value + 13 - amountF, -1);
         }

         processDouble9(
            this.width / 2 - (32.5) + (67.5),
            this.height / 2 + 55,
            this.width / 2 + 34 + 66,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(
                  (int)(this.width / 2 - (32.5) + (67.5)), this.height / 2 + 55, 66, 20, mouseX, mouseY
               )
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "- Delete",
               this.width / 2 + 1 + 66,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(
                     (int)(this.width / 2 - (32.5) + (67.5)), this.height / 2 + 55, 66, 20, mouseX, mouseY
                  )
                  ? -65536
                  : -1
            );
         processDouble9(
            this.width / 2 - (32.5),
            this.height / 2 + 55,
            this.width / 2 + 34,
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 32, this.height / 2 + 55, 66, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "Edit",
               this.width / 2 + 1,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 32, this.height / 2 + 55, 66, 20, mouseX, mouseY) ? -22016 : -1
            );
         processDouble9(
            this.width / 2 - 100,
            this.height / 2 + 55,
            this.width / 2 - (33.5),
            this.height / 2 + 75,
            net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 66, 20, mouseX, mouseY)
               ? 1879048192
               : -1879048192
         );
         FontManager.customFontRenderer15
            .resolveAngle6(
               "+ New",
               this.width / 2 - 67.0F - 1.0F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 66, 20, mouseX, mouseY) ? -16711936 : -1
            );
      }

      if (this.mainMenuText.equals("Name Blueprint")) {
         FontManager.customFontRenderer28.resolveIndex9("Save Blueprint", this.width / 2 - 100 + 6, this.height / 2 - 75 + 6, -1);
         processDouble9(this.width / 2 - 75, this.height / 2 + 4.0F, this.width / 2 + 75, this.height / 2 + 5.5F, -1);
         GuiMusicEntityLiving.renderAngle5(this.width / 2 - 75, this.height / 2 - 7.5F, this.width / 2 + 75, this.height / 2 + 5.5F);
         FontManager.customFontRenderer15
            .resolveIndex9(
               this.intValueArray2.isEmpty() && !this.hasViewHeight2 ? "Name" : this.intValueArray2 + "|",
               this.width / 2
                  - 75
                  + 1
                  - (
                     FontManager.customFontRenderer15.resolveIndex4(this.intValueArray2) > 145
                        ? FontManager.customFontRenderer15.resolveIndex4(this.intValueArray2) - 145
                        : 0
                  ),
               this.height / 2 - 7.5F,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 75, (int)(this.height / 2 - 7.5F), 150, 12, mouseX, mouseY)
                  ? -5592406
                  : -1
            );
         GuiMusicEntityLiving.renderOverlay();
         if (!Keyboard.isKeyDown(14)) {
            this.timerUtil2.reset();
         }

         if (this.hasViewHeight2
            && this.timerUtil2.hasTimeElapsed(500L, false)
            && Keyboard.isKeyDown(14)
            && this.timerUtil.hasTimeElapsed(100L, true)
            && !this.intValueArray2.isEmpty()) {
            this.intValueArray2 = this.intValueArray2.substring(0, this.intValueArray2.length() - 1);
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
            .resolveAngle6(
               "Cancel",
               this.width / 2 + 49.5F - 1.0F,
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
            .resolveAngle6(
               "Save",
               this.width / 2 - 49.5F - 1.0F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -16711936 : -1
            );
      }

      if (this.mainMenuText.equals("Editor")) {
         FontManager.customFontRenderer28
            .resolveIndex9(
               this.guiAutoHelper.getLabelText().equals("New-5286") ? "Edit New Blueprint" : "Edit \"" + this.guiAutoHelper.getLabelText() + "\"",
               this.width / 2 - 100 + 6,
               this.height / 2 - 75 + 6,
               -1
            );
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
               "Clear",
               this.width / 2 + 49.5F - 1.0F,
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
            .resolveAngle6(
               "Save",
               this.width / 2 - 49.5F - 1.0F,
               this.height / 2 + 61,
               net.minecraft.client.gui.GuiMainMenu.checkInt(this.width / 2 - 100, this.height / 2 + 55, 99, 20, mouseX, mouseY) ? -16711936 : -1
            );

         for (int idx3 = 0; idx3 < this.guiAutoHelper.getIntValueArray().length; idx3++) {
            for (int idx4 = 0; idx4 < this.guiAutoHelper.getIntValueArray()[idx3].length; idx4++) {
               if (Mouse.isButtonDown(0)
                  && this.intValueArray.length == 2
                  && net.minecraft.client.gui.GuiMainMenu.checkInt(
                     this.width / 2 - 45 + idx3 * 15 + 1, this.height / 2 - 45 + idx4 * 15 + 1, 13, 13, mouseX, mouseY
                  )
                  && (idx3 == this.intValueArray[0] || idx4 == this.intValueArray[1] || this.guiAutoHelper.getIntValueArray()[idx3][idx4] != 0)
                  && this.guiAutoHelper.getIntValueArray()[idx3][idx4] == 1
                  && idx3 == this.intValueArray[0]) {
                  int value4 = this.intValueArray[1];
               }

               int value5 = this.guiAutoHelper.getIntValueArray()[idx4][idx3];
               net.minecraft.client.gui.Gui.processDouble9(
                  (double)(this.width / 2 - 45 + idx3 * 15 + 1),
                  (double)(this.height / 2 - 45 + idx4 * 15 + 1),
                  (double)(this.width / 2 - 45 + (idx3 + 1) * 15 - 1),
                  (double)(this.height / 2 - 45 + (idx4 + 1) * 15 - 1),
                  value5 == 1
                     ? (
                        net.minecraft.client.gui.GuiMainMenu.checkInt(
                              this.width / 2 - 45 + idx3 * 15 + 1, this.height / 2 - 45 + idx4 * 15 + 1, 13, 13, mouseX, mouseY
                           )
                           ? 1627389951
                           : -1862270977
                     )
                     : (
                        net.minecraft.client.gui.GuiMainMenu.checkInt(
                              this.width / 2 - 45 + idx3 * 15 + 1, this.height / 2 - 45 + idx4 * 15 + 1, 13, 13, mouseX, mouseY
                           )
                           ? -13421773
                           : -12303292
                     )
               );
            }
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
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
   }

   public void updateState() {
      GuiAutoBuildEditor$2 guiAutoBuildEditor2 = new GuiAutoBuildEditor$2(this);
      guiAutoBuildEditor2.start();
   }
}
