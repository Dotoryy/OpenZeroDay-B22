package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.GuiConfigModeType;
import intent.zeroday.ui.component.GuiConfigException;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.ui.component.GuiConfigGuiConfig;
import intent.zeroday.util.GuiFeaturesUtilHelper;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiConfigManager extends GuiScreen {
   private transient GuiScreen guiScreen;
   public static String labelText;
   public transient FontRenderer fontRenderer;
   private transient float infinite;
   private transient String text;
   public static boolean hasViewHeight;
   public static List<String> text2;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   public transient String guiButton5;
   public transient int offsetPx;
   private transient GuiTextField guiTextField;
   public transient GuiTextField guiTextField2;
   private transient String labelText2;
   public static List<String> entries = new ArrayList<>();
   public static String id = "AZ";
   public static boolean activeState;
   public static boolean hasGMZV3AYRhqbS;
   private transient GuiTextField guiTextField3;
   private transient int scaledHeight;
   private transient GuiButton guiButton3;
   private transient GuiButton guiButton4;
   public transient int offsetPx2;

   public String getGuiButton5() {
      return this.guiButton5;
   }

   private boolean canAcceptIndex(int posX, int posY, int posZ) {
      return posX >= 52
         && posY >= posZ - 4
         && posX <= this.width - 52
         && posY <= posZ + 20
         && posX >= 0
         && posY >= 33
         && posX <= this.width
         && posY <= this.height - 50;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      
      
      if (hasGMZV3AYRhqbS) {
         this.syncStorage();
      }

      if (this.guiTextField2.getText() != this.text) {
         text2 = this.resolveList(this.guiTextField2.getText());
         this.text = this.guiTextField2.getText();
      }

      if (Float.isNaN(this.infinite) || Float.isInfinite(this.infinite)) {
         this.infinite = 0.0F;
      }

      if (this.infinite < this.scaledHeight) {
         double infinite = this.infinite;
         double amountD = this.scaledHeight - this.infinite;
         Minecraft.getMinecraft();
         this.infinite = (float)(infinite + amountD / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      if (this.infinite > this.scaledHeight) {
         double infinite2 = this.infinite;
         double amountD2 = this.scaledHeight - this.infinite;
         Minecraft.getMinecraft();
         this.infinite = (float)(infinite2 + amountD2 / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      ScaledResolution scaledRes = new ScaledResolution(this.mc);
      if (Mouse.hasWheel()) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0) {
            if (this.scaledHeight < entries.size() * 26 - scaledRes.getScaledHeight() + 100) {
               this.scaledHeight += 26;
            }

            if (this.scaledHeight < 0) {
               this.scaledHeight = 0;
            }
         } else if (dWheel > 0) {
            this.scaledHeight -= 26;
            if (this.scaledHeight < 0) {
               this.scaledHeight = 0;
            }
         }
      }

      this.processInt10(0);
      this.processDouble8(0.0, 0.0, 200.0, scaledRes.getScaledHeight(), 1610612736, 0, 1610612736, 0);
      FontManager.customFontRenderer15
         .resolveIndex9(
            "Configuration Manager - " + text2.size() + " config(s)",
            this.width / 2 - FontManager.customFontRenderer15.resolveIndex4("Configuration Manager - " + text2.size() + " config(s)") / 2,
            10.0F,
            -1
         );
      if (labelText != null && this.offsetPx == 0) {
         this.processFontRenderer2(
            this.mc.fontRendererObj,
            "\u00a7aSuccess\u00a7f, your config code is \u00a7a" + labelText.replace("https://pastebin.com/", "") + " \u00a7fand has been copied.",
            this.width / 2,
            this.height - 44,
            -1
         );
      }

      this.processFontRenderer(this.mc.fontRendererObj, "Search Configs", 4.0F, this.height - 40, -1);
      GL11.glPushMatrix();
      this.renderAngle(0.0F, 33.0F, this.width, this.height - 50);
      GL11.glEnable(3089);
      byte byteData = 38;

      for (String str : text2) {
         if (!this.canAcceptIndex2(byteData)) {
            hasViewHeight = false;
         } else {
            hasViewHeight = true;
         }

         if (this.canAcceptIndex2(byteData)) {
            if (str == this.guiButton5) {
               if (!this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite) || !Mouse.isButtonDown(0)) {
                  this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite);
               }
            } else if (!this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite) || !Mouse.isButtonDown(0)) {
               this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite);
            }

            if (this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite)) {
               processDouble9(
                  0.0, byteData - this.infinite - 4.0F, this.width, byteData - this.infinite + 20.0F, Mouse.isButtonDown(0) ? -1879048192 : 1610612736
               );
            }

            float amountF = FontManager.customFontRenderer28.resolveIndex4(String.valueOf(text2.size()));
            FontManager.customFontRenderer15
               .resolveIndex9(
                  (ConfigCommand.nameText != null ? (str.equals(ConfigCommand.nameText) ? "\u00a76" : "") : "") + str,
                  10.0F + amountF,
                  byteData - this.infinite,
                  -1
               );
            FontManager.customFontRenderer28
               .resolveIndex9(
                  String.valueOf(byteData / 26),
                  5 - FontManager.customFontRenderer28.resolveIndex4(String.valueOf(byteData / 26)) + amountF,
                  byteData - this.infinite,
                  -1
               );
            this.canAcceptIndex(mouseX, mouseY, byteData - (int)this.infinite);
            byteData += 26;
         }
      }

      GL11.glDisable(3089);
      GL11.glPopMatrix();
      super.drawScreen(mouseX, mouseY, partialTicks);
      if (Keyboard.isKeyDown(200)) {
         this.scaledHeight -= 26;
         if (this.scaledHeight < 0) {
            this.scaledHeight = 0;
         }
      } else if (Keyboard.isKeyDown(208)) {
         if (!hasViewHeight && !this.guiTextField2.isFocused()) {
            this.scaledHeight += 26;
         }

         if (this.scaledHeight < 0) {
            this.scaledHeight = 0;
         }
      }

      this.guiTextField2.drawTextBox();
      if (this.guiTextField2.getText() != this.text) {
         text2 = this.resolveList(this.guiTextField2.getText());
         this.text = this.guiTextField2.getText();
      }
   }

   public void syncStorage() {
      
      
      if (hasGMZV3AYRhqbS) {
         if (!activeState) {
            this.offsetPx = 70;
            activeState = true;
         }

         if (this.offsetPx > 0) {
            this.offsetPx--;
         }

         if (this.offsetPx == 69) {
            try {
               labelText = "";
               GuiConfigGuiConfig.handleString(this.guiButton5, this.guiButton5, GuiConfigModeType.gMZV3AYRhqbS);
            } catch (GuiConfigException guiConfigException) {
               hasGMZV3AYRhqbS = false;
               guiConfigException.printStackTrace();
            } catch (IOException ioException) {
               hasGMZV3AYRhqbS = false;
               ioException.printStackTrace();
            }
         }

         if (this.offsetPx == 0) {
            StringSelection stringSelection = new StringSelection(labelText.replaceAll("https://pastebin.com/", ""));
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, null);
            hasGMZV3AYRhqbS = false;
         }
      }
   }

   private boolean canAcceptIndex2(int value) {
      return value - this.infinite <= this.height - 50;
   }

   public GuiConfigManager(GuiScreen guiScreen2) {
      super();
      
      
      ZeroDayClient.initialize3();
      this.fontRenderer = Minecraft.getMinecraft().fontRendererObj;
      this.guiScreen = guiScreen2;
      this.guiButton5 = null;
      text2 = entries;
      this.text = "";
   }

   @Override
   public void initGui() {
      
      this.scaledHeight = 0;
      GuiFeaturesUtilHelper.updateString("Configuration Menu");
      ZeroDayClient.initialize3();
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, -3, this.height - 28, 1, 22, ""));
      this.buttonList.add(new GuiButton(0, 90, this.height - 28, 50, 22, "Back"));
      this.buttonList.add(this.guiButton = new GuiButton(2, 252, this.height - 28, 50, 22, "Delete"));
      this.buttonList.add(this.guiButton2 = new GuiButton(4, 198, this.height - 28, 50, 22, "Load"));
      this.buttonList.add(this.guiButton4 = new GuiButton(6, 306, this.height - 28, 50, 22, "Share"));
      this.buttonList.add(new GuiButton(7, 360, this.height - 28, 60, 22, "Download"));
      this.buttonList.add(new GuiButton(8, 144, this.height - 28, 50, 22, "Save"));
      this.buttonList
         .add(new GuiButton(5, 3, 3, 40, 20, id.contains("AZ") ? "A -> Z" : (id.contains("ZA") ? "Z -> A" : "Length")));
      int value = this.height - 28;
      this.guiTextField2 = new GuiTextField(2, Minecraft.getMinecraft().fontRendererObj, 5, value, 75, 20);
      entries.clear();

      for (String str : ZeroDayClient.entries) {
         if (!str.contains("LF4Kt7xGH20vB")) {
            entries.add(str);
         }
      }

      this.guiButton2.enabled = false;
      this.guiButton4.enabled = false;
      this.guiButton.enabled = false;
   }

   private List<String> resolveList(String str) {
      ArrayList list = new ArrayList();

      for (String str2 : entries) {
         if (str2.split(":")[0].toLowerCase().contains(str.toLowerCase())) {
            list.add(str2);
         }
      }

      return list;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode != 200 && keyCode != 208 && keyCode != 57) {
         this.guiTextField2.textboxKeyTyped(typedChar, keyCode);
      }

      if (this.guiTextField2.isFocused()) {
         this.scaledHeight = 0;
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   public void renderAngle(float left, float top, float right, float bottom) {
      int scaleFactor = GuiBackCreatingUtil.getScaledResolution().getScaleFactor();
      GL11.glScissor(
         (int)(left * scaleFactor), (int)((GuiBackCreatingUtil.getScaledResolution().getScaledHeight() - bottom) * scaleFactor), (int)((right - left) * scaleFactor), (int)((bottom - top) * scaleFactor)
      );
   }

   @Override
   public void actionPerformed(GuiButton guiButton5) {
      
      
      
      
      if (guiButton5.enabled) {
         if (guiButton5.id == 0) {
            this.mc.displayGuiScreen(new net.minecraft.client.gui.GuiMainMenu());
         }

         if (guiButton5.id == 4) {
            ConfigCommand.writeString(this.guiButton5);
         }

         if (guiButton5.id == 2) {
            this.mc.displayGuiScreen(new GuiCancel(this));
         }

         if (guiButton5.id == 5) {
            if (id.contains("length")) {
               id = "AZ";
            } else if (id.contains("AZ")) {
               id = "ZA";
            } else if (id.contains("ZA")) {
               id = "length";
            }

            this.initGui();
         }

         if (guiButton5.id == 6) {
            hasGMZV3AYRhqbS = true;
            activeState = false;
         }

         if (guiButton5.id == 7) {
            this.mc.displayGuiScreen(new GuiBackScreen(this));
         }

         if (guiButton5.id == 8) {
            this.mc.displayGuiScreen(new GuiNewProfileName(this));
         }
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.infinite < 0.0F) {
         this.infinite = 0.0F;
      }

      int value = 38 - (int)this.infinite;

      for (String guiButton5 : text2) {
         if (this.canAcceptIndex(mouseX, mouseY, value)) {
            if (guiButton5 == this.guiButton5) {
               this.guiButton2.enabled = true;
               this.guiButton4.enabled = true;
               this.guiButton.enabled = true;
               return;
            }

            this.guiButton2.enabled = true;
            this.guiButton4.enabled = true;
            this.guiButton.enabled = true;
            this.guiButton5 = guiButton5;
            GuiCancel.labelText = this.guiButton5;
         } else {
            this.guiButton2.enabled = false;
            this.guiButton4.enabled = false;
            this.guiButton.enabled = false;
         }

         value += 26;
      }

      try {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }

      this.guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }
}
