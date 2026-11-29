package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiBackModule extends GuiScreen {
   public static List<String> entries = new ArrayList<>();
   private transient float infinite;
   public transient Module module;
   public transient FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
   private transient List<String> text;
   public static String id = "AZ";
   private transient int focused;
   private transient GuiScreen guiScreen;
   private transient String labelText;
   private transient GuiTextField guiTextField;
   private transient GuiTextField guiTextField2;
   public transient GuiTextField guiTextField3;
   public static boolean hasViewHeight;
   private transient String text2;

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.focused < 0) {
         this.focused = 0;
      }

      int value = 38 - this.focused;
      this.guiTextField3.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height - 35, "Back"));
      int value = this.height - 28;
      this.guiTextField3 = new GuiTextField(2, Minecraft.getMinecraft().fontRendererObj, 5, value, 75, 20);
      entries.clear();
      id.equalsIgnoreCase("ZA");

      for (Module module2 : ZeroDayClient.getModules()) {
         entries.add(module2.getName());
      }

      Collections.sort(entries, new GuiBackModule$ComparatorImpl());
   }

   private BufferedReader resolveBufferedReader(String str) throws Exception, FileNotFoundException {
      return new BufferedReader(new InputStreamReader(new URL(str).openStream()));
   }

   public GuiBackModule(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
      this.module = null;
      this.text = entries;
      this.text2 = "";
   }

   @Override
   public void actionPerformed(GuiButton guiButton) {
      
      
      if (guiButton.enabled) {
         if (guiButton.id == 1) {
            this.mc.displayGuiScreen(this.guiScreen);
         }

         if (guiButton.id == 2) {
            this.mc.displayGuiScreen(new GuiFalse(this));
         }

         if (guiButton.id == 3) {
            this.mc.displayGuiScreen(new GuiDone(this));
         }

         if (guiButton.id == 5) {
            if (id.contains("length")) {
               id = "AZ";
            } else if (id.contains("AZ")) {
               id = "ZA";
            } else if (id.contains("ZA")) {
               id = "length";
            }

            this.initGui();
         }
      }
   }

   private boolean canAcceptIndex(int value) {
      return value - this.focused <= this.height - 50;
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
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      if (keyCode != 200 && keyCode != 208 && keyCode != 57) {
         this.guiTextField3.textboxKeyTyped(typedChar, keyCode);
      }

      if (this.guiTextField3.isFocused()) {
         this.focused = 0;
      }
   }

   public static final String[] transformStringArray(String[] textArr) {
      String[] textArr2 = (String[])textArr.clone();

      for (int idx = 0; idx < textArr2.length; idx++) {
         for (int idx2 = idx + 1; idx2 < textArr2.length; idx2++) {
            int value = textArr2[idx].compareTo(textArr2[idx2]);
            if (value > 0 && idx != idx2) {
               String str = textArr2[idx2];
               textArr2[idx2] = textArr2[idx];
               textArr2[idx] = str;
            }
         }
      }

      return textArr2;
   }

   public void renderAngle(float left, float top, float right, float bottom) {
      int scaleFactor = GuiBackCreatingUtil.getScaledResolution().getScaleFactor();
      GL11.glScissor(
         (int)(left * scaleFactor), (int)((GuiBackCreatingUtil.getScaledResolution().getScaledHeight() - bottom) * scaleFactor), (int)((right - left) * scaleFactor), (int)((bottom - top) * scaleFactor)
      );
   }

   private boolean canAcceptIndex2(int posX, int posY, int posZ) {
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
      
      
      
      
      
      
      
      if (this.guiTextField3.getText() != this.text2) {
         this.text = this.resolveList(this.guiTextField3.getText());
         this.text2 = this.guiTextField3.getText();
      }

      if (Float.isNaN(this.infinite) || Float.isInfinite(this.infinite)) {
         this.infinite = 0.0F;
      }

      if (this.infinite < this.focused) {
         double infinite = this.infinite;
         double amountD = this.focused - this.infinite;
         Minecraft.getMinecraft();
         this.infinite = (float)(infinite + amountD / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      if (this.infinite > this.focused) {
         double infinite2 = this.infinite;
         double amountD2 = this.focused - this.infinite;
         Minecraft.getMinecraft();
         this.infinite = (float)(infinite2 + amountD2 / (3 * Minecraft.getDebugFPS() * (0.04)));
      }

      if (Mouse.hasWheel()) {
         int dWheel = Mouse.getDWheel();
         if (dWheel < 0) {
            if (!hasViewHeight) {
               this.focused += 26;
            }

            if (this.focused < 0) {
               this.focused = 0;
            }
         } else if (dWheel > 0) {
            this.focused -= 26;
            if (this.focused < 0) {
               this.focused = 0;
            }
         }
      }

      this.applyLong5();
      this.processFontRenderer2(this.mc.fontRendererObj, "Module Info - " + entries.size() + " Total Modules", this.width / 2, 13.0F, -1);
      this.processFontRenderer(this.mc.fontRendererObj, "Search Modules", 4.0F, this.height - 40, -1);
      GuiBackCreatingUtil.renderAngle2(50.0F, 33.0F, this.width - 50, this.height - 50, 1.0F, -16777216, Integer.MIN_VALUE);
      GL11.glPushMatrix();
      this.renderAngle(0.0F, 33.0F, this.width, this.height - 50);
      GL11.glEnable(3089);
      byte byteData = 38;
      boolean enabled = false;

      for (String str : this.text) {
         if (!this.canAcceptIndex(byteData)) {
            hasViewHeight = false;
         } else {
            hasViewHeight = true;
         }

         if (this.canAcceptIndex(byteData)) {
            if (enabled) {
               GuiBackCreatingUtil.renderAngle2(52.0F, byteData - this.infinite - 4.0F, this.width - 52, byteData - this.infinite + 20.0F, 1.0F, -16777216, -2142943931);
            }

            enabled = !enabled;
            this.processFontRenderer2(
               this.fontRendererObj,
               str
                  + (
                     ZeroDayClient.resolveModule(str).getKeyBind() != 0
                        ? " - Bound to \u00a7a" + Keyboard.getKeyName(ZeroDayClient.resolveModule(str).getKeyBind())
                        : ""
                  ),
               this.width / 2,
               byteData - this.infinite,
               -1
            );
            this.processFontRenderer2(
               this.fontRendererObj,
               ZeroDayClient.resolveModule(str).getDescription() != null ? ZeroDayClient.resolveModule(str).getDescription() : "",
               this.width / 2,
               byteData - this.infinite + 10.0F,
               -7303024
            );
            byteData += 26;
         }
      }

      GL11.glDisable(3089);
      GL11.glPopMatrix();
      super.drawScreen(mouseX, mouseY, partialTicks);
      if (Keyboard.isKeyDown(200)) {
         this.focused -= 26;
         if (this.focused < 0) {
            this.focused = 0;
         }
      } else if (Keyboard.isKeyDown(208)) {
         if (!hasViewHeight && !this.guiTextField3.isFocused()) {
            this.focused += 26;
         }

         if (this.focused < 0) {
            this.focused = 0;
         }
      }

      this.guiTextField3.drawTextBox();
      if (this.guiTextField3.getText() != this.text2) {
         this.text = this.resolveList(this.guiTextField3.getText());
         this.text2 = this.guiTextField3.getText();
      }
   }
}
