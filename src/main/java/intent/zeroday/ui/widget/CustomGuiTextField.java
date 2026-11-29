package intent.zeroday.ui.widget;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.AllowedTextChars;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public final class CustomGuiTextField extends GuiTextField {
   public transient float renderPos;
   public transient String predicate2 = "";
   private transient int offsetPx;
   private transient boolean expanded;
   public transient TimerUtil timerUtil;
   private transient int offsetPx2;
   private transient float renderPos2;
   private transient boolean expanded2;
   public transient boolean expanded3;
   public transient float renderPos3;
   public transient int customFontRenderer32;
   private transient int customFontRenderer322;
   private transient int offsetPx3 = 32;
   private transient Predicate predicate;
   private transient int offsetPx4;
   private transient int offsetPx5;
   private transient boolean expanded4;
   public transient boolean expanded5;
   private transient boolean expanded6 = true;
   private transient float textWidth;
   private transient float renderPos4;
   private transient int offsetPx6;
   private transient boolean expanded7;
   public transient String labelText;
   public transient int customFontRenderer323;
   private transient int offsetPx7;
   private transient float renderPos5;

   public void handleAngle(float renderPos, float renderPos3, float renderPos5, float renderPos2) {
      this.renderPos = renderPos;
      this.renderPos3 = renderPos3;
      this.renderPos5 = renderPos5;
      this.renderPos2 = renderPos2;
   }

   @Override
   public void updateCursorCounter() {
      this.offsetPx6++;
   }

   @Override
   public void setDisabledTextColour(int offsetPx7) {
      this.offsetPx7 = offsetPx7;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   @Override
   public int getCursorPosition() {
      return this.offsetPx;
   }

   @Override
   public void setText(String predicate2) {
      
      if (this.predicate.apply(predicate2)) {
         if (predicate2.length() > this.offsetPx3) {
            this.predicate2 = predicate2.substring(0, this.offsetPx3);
         } else {
            this.predicate2 = predicate2;
         }

         this.setCursorPositionEnd();
      }
   }

   @Override
   public String getSelectedText() {
      int value = this.offsetPx < this.offsetPx5 ? this.offsetPx : this.offsetPx5;
      int value2 = this.offsetPx < this.offsetPx5 ? this.offsetPx5 : this.offsetPx;
      return this.predicate2.substring(value, value2);
   }

   @Override
   public void setFocused(boolean expanded4) {
      if (expanded4 && !this.expanded4) {
         this.offsetPx6 = 0;
      }

      this.expanded4 = expanded4;
   }

   @Override
   public int computeIntFromInt(int value, int value2, boolean enabled) {
      int value3 = value2;
      boolean condition = value < 0;
      int absVal = Math.abs(value);

      for (int idx = 0; idx < absVal; idx++) {
         if (!condition) {
            int count = this.predicate2.length();
            value3 = this.predicate2.indexOf(32, value3);
            if (value3 == -1) {
               value3 = count;
            } else {
               while (enabled && value3 < count && this.predicate2.charAt(value3) == ' ') {
                  value3++;
               }
            }
         } else {
            while (enabled && value3 > 0 && this.predicate2.charAt(value3 - 1) == ' ') {
               value3--;
            }

            while (value3 > 0 && this.predicate2.charAt(value3 - 1) != ' ') {
               value3--;
            }
         }
      }

      return value3;
   }

   @Override
   public void setValidator(Predicate predicate2) {
      this.predicate = predicate2;
   }

   @Override
   public void setVisible(boolean expanded7) {
      this.expanded7 = expanded7;
   }

   @Override
   public void setCursorPositionEnd() {
      
      this.setCursorPosition(this.predicate2.length());
      this.customFontRenderer32 = 0;
      this.customFontRenderer323 = this.predicate2.length();
   }

   public void handleIndex(int posX, int posY, int posZ) {
      this.expanded3 = false;
   }

   public int getOffsetPx4() {
      return this.offsetPx4;
   }

   public void handleIndex2(int value, int value2, float amountF) {
      
      
      this.handleIndex3(value, value2, amountF, false);
   }

   @Override
   public boolean textboxKeyTyped(char charCode, int value) {
      
      
      
      
      
      
      
      
      if (this.getVisible()) {
         if (!this.expanded4) {
            return false;
         }

         if (!this.expanded4) {
            return false;
         }

         if (GuiScreen.isKeyComboCtrlA(value)) {
            this.setCursorPositionEnd();
            this.setSelectionPos(0);
            return true;
         }

         if (GuiScreen.isKeyComboCtrlC(value)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            return true;
         }

         if (GuiScreen.isKeyComboCtrlV(value)) {
            if (this.expanded) {
               this.writeText(GuiScreen.getClipboardString());
            }

            return true;
         } else if (GuiScreen.isKeyComboCtrlX(value)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            if (this.expanded) {
               this.writeText("");
            }

            return true;
         } else {
            switch (value) {
               case 14:
                  if (GuiScreen.isCtrlKeyDown()) {
                     if (this.expanded) {
                        this.deleteWords(-1);
                     }
                  } else if (this.expanded) {
                     this.deleteFromCursor(-1);
                  }

                  return true;
               case 199:
                  if (GuiScreen.isShiftKeyDown()) {
                     this.setSelectionPos(0);
                  } else {
                     this.setCursorPositionZero();
                  }

                  return true;
               case 203:
                  if (GuiScreen.isShiftKeyDown()) {
                     if (GuiScreen.isCtrlKeyDown()) {
                        this.setSelectionPos(this.getNthWordFromPos(-1, this.getSelectionEnd()));
                     } else {
                        this.setSelectionPos(this.getSelectionEnd() - 1);
                     }
                  } else if (GuiScreen.isCtrlKeyDown()) {
                     this.setCursorPosition(this.getNthWordFromCursor(-1));
                  } else {
                     this.moveCursorBy(-1);
                  }

                  return true;
               case 205:
                  if (GuiScreen.isShiftKeyDown()) {
                     if (GuiScreen.isCtrlKeyDown()) {
                        this.setSelectionPos(this.getNthWordFromPos(1, this.getSelectionEnd()));
                     } else {
                        this.setSelectionPos(this.getSelectionEnd() + 1);
                     }
                  } else if (GuiScreen.isCtrlKeyDown()) {
                     this.setCursorPosition(this.getNthWordFromCursor(1));
                  } else {
                     this.moveCursorBy(1);
                  }

                  return true;
               case 207:
                  if (GuiScreen.isShiftKeyDown()) {
                     this.setSelectionPos(this.predicate2.length());
                  } else {
                     this.setCursorPositionEnd();
                  }

                  return true;
               case 211:
                  if (GuiScreen.isCtrlKeyDown()) {
                     if (this.expanded) {
                        this.deleteWords(1);
                     }
                  } else if (this.expanded) {
                     this.deleteFromCursor(1);
                  }

                  return true;
               default:
                  if (AllowedTextChars.canAcceptChar(charCode)) {
                     if (this.expanded) {
                        this.writeText(Character.toString(charCode));
                     }

                     return true;
                  } else {
                     return false;
                  }
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public int getWidth() {
      return (int)(this.getEnableBackgroundDrawing() ? this.renderPos5 - 8.0F : this.renderPos5);
   }

   public int transformIndex(int value, float amountF) {
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      Color color2 = new Color(value);
      Color color3 = new Color(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, amountF2 * amountF);
      return color3.getRGB();
   }

   @Override
   public void setEnabled(boolean expanded) {
      this.expanded = expanded;
   }

   public void renderIndex(int value, int value2, float amountF) {
      
      
      
      
      
      
      
      
      
      if (this.getVisible()) {
         float amountF2 = this.textWidth * Minecraft.getMinecraft().timer.elapsedPartialTicks
            + this.renderPos4 * (1.0F - Minecraft.getMinecraft().timer.elapsedPartialTicks);
         String predicate2 = this.predicate2;
         if (this.getEnableBackgroundDrawing()) {
            GlStateManager.disableBlend();
            GlStateManager.enableBlend();
            processDouble9(
               this.renderPos - 1.0F,
               this.renderPos3 + this.renderPos2 - 4.0F,
               this.renderPos + this.renderPos5 + 1.0F,
               this.renderPos3 + this.renderPos2 + 1.0F - 4.0F,
               this.transformIndex(this.expanded4 ? -3487286 : -1710875, amountF)
            );
         }

         if (this.expanded3 && value >= this.renderPos + this.renderPos5) {
            this.setSelectionPos(this.getSelectionEnd() + 1);
         }

         if (this.expanded4 && this.expanded3) {
            int value3 = (int)(value - this.renderPos);
            if (this.expanded6) {
               value3++;
            }

            String transformString3 = FontManager.customFontRenderer32.transformString3(predicate2.substring(this.customFontRenderer322), this.getWidth(), false);
            this.customFontRenderer323 = FontManager.customFontRenderer32.transformString3(transformString3, value3, false).length() + this.customFontRenderer322;
            this.setSelectionPos(this.customFontRenderer323);
         }

         byte byteData = -1;
         int value4 = this.offsetPx - this.customFontRenderer322;
         int value5 = this.offsetPx5 - this.customFontRenderer322;
         String substring = predicate2.substring(0, this.customFontRenderer322);
         boolean condition = value4 >= 0 && value4 <= predicate2.length();
         boolean condition2 = this.expanded4 && this.offsetPx6 / 6 % 2 == 0 && condition;
         float amountF3 = this.expanded6 ? this.renderPos + 4.0F : this.renderPos;
         float amountF4 = this.expanded6 ? this.renderPos3 + (this.renderPos2 - 8.0F) / 2.0F : this.renderPos3;
         float amountF5 = amountF3;
         if (value5 > predicate2.length()) {
            value5 = predicate2.length();
         }

         HudRendererMinecraftUtil.renderFlag2(false);
         Gui.processDouble9(
            this.renderPos - 1.0F,
            this.renderPos3,
            this.renderPos + this.renderPos5 + 1.0F,
            this.renderPos3 + this.renderPos2,
            -1
         );
         HudRendererMinecraftUtil.renderFlag4(true);
         if (this.getText().isEmpty() && !this.labelText.isEmpty() && !this.expanded4) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer32.resolveIndex10(this.labelText, amountF3 - 3.5F, amountF4 - 1.5F, this.transformIndex(-1, amountF));
         }

         if (predicate2.length() > 0) {
            String str = condition ? predicate2.substring(0, value4) : predicate2;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            amountF5 = FontManager.customFontRenderer32
               .resolveIndex7(str, (double)(amountF3 - 3.5F), amountF4 - 5.0F, this.transformIndex(-1, amountF));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         boolean condition3 = this.offsetPx < predicate2.length() || predicate2.length() >= this.getMaxStringLength();
         if (!condition) {
            if (value4 > 0) {
               float amountF6 = amountF3 + this.renderPos5;
            }
         } else if (condition3) {
            
            amountF5--;
         }

         boolean enabled = false;
         if (value5 != value4) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            double amountD = amountF3 + FontManager.customFontRenderer32.resolveDistance(predicate2.substring(0, value5)) - (3.5);
            int value6 = this.customFontRenderer32 > this.customFontRenderer323 ? this.customFontRenderer323 : this.customFontRenderer32;
            int value7 = this.customFontRenderer32 < this.customFontRenderer323 ? this.customFontRenderer323 : this.customFontRenderer32;
            if (4.0F + this.renderPos
                  + FontManager.customFontRenderer32.resolveDistance(predicate2.substring(0, value6))
                  - amountF2
                  - (3.5)
                  - (
                     4.0F + this.renderPos
                        + FontManager.customFontRenderer32.resolveDistance(predicate2.substring(0, value6))
                        - amountF2
                        + FontManager.customFontRenderer32.resolveDistance(predicate2.substring(value6, value7))
                        - (3.5)
                  )
               != 0.0) {
               enabled = true;
            }

            Gui.processDouble9(
               4.0F
                  + this.renderPos
                  + (float)FontManager.customFontRenderer32.resolveDistance(predicate2.substring(0, value6))
                  - amountF2
                  - 3.5F,
               this.renderPos3 + 2.0F - 5.0F + 4.0F,
               4.0F
                  + this.renderPos
                  + (float)FontManager.customFontRenderer32.resolveDistance(predicate2.substring(0, value6))
                  - amountF2
                  + (float)FontManager.customFontRenderer32.resolveDistance(predicate2.substring(value6, value7))
                  - 3.5F,
               this.renderPos3 + this.renderPos2 - 1.5F - 2.0F - 2.0F,
               this.transformIndex(-1877249537, amountF)
            );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (predicate2.length() > 0) {
            if (condition) {
               predicate2.substring(0, value4);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            amountF5 = FontManager.customFontRenderer32
               .resolveIndex7(predicate2, (double)(amountF3 - amountF2 - 3.5F), amountF4 - 1.5F + 6.0F - 9.5F, this.transformIndex(byteData, amountF));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (condition2) {
            if (condition3) {
               String str2 = "";
               int minVal = (int)Math.min(
                  255L,
                  (
                        System.currentTimeMillis() / 3L % 255L > 127L
                           ? Math.abs(Math.abs(System.currentTimeMillis() / 3L) % 255L - 255L)
                           : System.currentTimeMillis() / 3L % 255L
                     )
                     * 2L
               );
               if (this.customFontRenderer32 > 0) {
                  str2 = predicate2.substring(0, this.customFontRenderer32);
               }

               if (!enabled) {
                  if (this.customFontRenderer32 > this.customFontRenderer323) {
                     Gui.processDouble9(
                        this.renderPos + (float)FontManager.customFontRenderer32.resolveDistance(str2) + 3.5F - amountF2 - 3.5F,
                        amountF4 - 5.0F,
                        this.renderPos
                           + (float)FontManager.customFontRenderer32.resolveDistance(str2)
                           + 0.5F
                           + 3.5F
                           - amountF2
                           - 3.5F,
                        amountF4 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                        this.transformIndex(minVal > 127.5F ? -1 : 1090519039, amountF)
                     );
                  } else {
                     Gui.processDouble9(
                        this.renderPos + (float)FontManager.customFontRenderer32.resolveDistance(str2) + 4.0F - amountF2 - 3.5F,
                        amountF4 - 5.0F,
                        this.renderPos + (float)FontManager.customFontRenderer32.resolveDistance(str2) + 4.5F - amountF2 - 3.5F,
                        amountF4 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                        this.transformIndex(minVal > 127.5F ? -1 : 1090519039, amountF)
                     );
                  }
               }
            } else {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               int minVal2 = (int)Math.min(255.0F, System.currentTimeMillis() / 3L % 255L > 127L ? 255.0F : 127.5F);
               if (!enabled) {
                  Gui.processDouble9(
                     this.renderPos + (float)FontManager.customFontRenderer32.resolveDistance(predicate2) + 4.5F - amountF2 - 4.0F,
                     amountF4 - 5.0F,
                     this.renderPos + (float)FontManager.customFontRenderer32.resolveDistance(predicate2) + 0.5F + 4.5F - amountF2 - 4.0F,
                     amountF4 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                     this.transformIndex(minVal2 > 127.5F ? -1 : 1090519039, amountF)
                  );
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }

         HudRendererMinecraftUtil.renderOverlay2();
      }
   }

   @Override
   public boolean getEnableBackgroundDrawing() {
      return this.expanded6;
   }

   public void renderIndex2(int value, int value2, float amountF, boolean enabled, boolean enabled2) {
      
      
      
      
      
      
      
      
      
      if (this.getVisible()) {
         String str = enabled ? this.predicate2.replaceAll(".", "*") : this.predicate2;
         float amountF2 = this.textWidth * Minecraft.getMinecraft().timer.elapsedPartialTicks
            + this.renderPos4 * (1.0F - Minecraft.getMinecraft().timer.elapsedPartialTicks);
         float amountF3 = amountF;
         if (this.getEnableBackgroundDrawing()) {
            GlStateManager.disableBlend();
            GlStateManager.enableBlend();
            processDouble9(
               this.renderPos - 1.0F,
               this.renderPos3 + this.renderPos2 + -4.0F,
               this.renderPos + this.renderPos5 + 1.0F,
               this.renderPos3 + this.renderPos2 + 1.0F + -4.0F,
               this.transformIndex(this.expanded4 ? -3487286 : -1710875, amountF3)
            );
         }

         if (this.expanded3 && value >= this.renderPos + this.renderPos5) {
            this.setSelectionPos(this.getSelectionEnd() + 1);
         }

         if (this.expanded4 && this.expanded3) {
            int value3 = (int)(value - this.renderPos);
            if (this.expanded6) {
               value3 += 4;
            }

            String transformString2 = FontManager.customFontRenderer32.transformString2(str.substring(this.customFontRenderer322), this.getWidth());
            this.customFontRenderer323 = FontManager.customFontRenderer32.transformString2(transformString2, value3).length() + this.customFontRenderer322;
            this.setSelectionPos(this.customFontRenderer323);
         }

         int value4 = this.transformIndex(this.expanded ? (this.expanded4 ? -1 : -1) : -1, amountF3);
         int value5 = this.offsetPx - this.customFontRenderer322;
         int value6 = this.offsetPx5 - this.customFontRenderer322;
         String str2 = str;
         String substring = str.substring(0, this.customFontRenderer322);
         boolean condition = value5 >= 0 && value5 <= str2.length();
         boolean condition2 = this.expanded4 && this.offsetPx6 / 6 % 2 == 0 && condition;
         float amountF4 = this.expanded6 ? this.renderPos + 4.0F : this.renderPos;
         float amountF5 = this.expanded6 ? this.renderPos3 + (this.renderPos2 - 8.0F) / 2.0F : this.renderPos3;
         float amountF6 = amountF4;
         if (value6 > str2.length()) {
            value6 = str2.length();
         }

         if (!this.expanded4) {
         }

         if (enabled2) {
            HudRendererMinecraftUtil.renderFlag2(false);
            Gui.processDouble9(
               this.renderPos - 1.0F,
               this.renderPos3,
               this.renderPos + this.renderPos5 + 1.0F,
               this.renderPos3 + this.renderPos2,
               -1
            );
            HudRendererMinecraftUtil.renderFlag4(true);
         }

         if (this.getText().isEmpty() && !this.labelText.isEmpty() && !this.expanded4) {
            FontManager.customFontRenderer32.resolveIndex8(this.labelText, amountF4 - 3.5F, amountF5 - 1.5F, this.transformIndex(-1, amountF3));
         }

         if (str2.length() > 0) {
            if (condition) {
               str2.substring(0, value5);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            amountF6 = 0.0F;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         boolean condition3 = this.offsetPx < str.length() || str.length() >= this.getMaxStringLength();
         if (!condition) {
            if (value5 > 0) {
               float amountF7 = amountF4 + this.renderPos5;
            }
         } else if (condition3) {
            
            amountF6--;
         }

         boolean enabled3 = false;
         if (value6 != value5) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            double amountD = amountF4 + FontManager.customFontRenderer32.getStringWidth(str2.substring(0, value6)) - 3.5F;
            int value7 = this.customFontRenderer32 > this.customFontRenderer323 ? this.customFontRenderer323 : this.customFontRenderer32;
            int value8 = this.customFontRenderer32 < this.customFontRenderer323 ? this.customFontRenderer323 : this.customFontRenderer32;
            if (4.0F
                  + this.renderPos
                  + FontManager.customFontRenderer32.getStringWidth(str2.substring(0, value7))
                  - amountF2
                  - 3.5F
                  - (
                     4.0F
                        + this.renderPos
                        + FontManager.customFontRenderer32.getStringWidth(str2.substring(0, value7))
                        - amountF2
                        + FontManager.customFontRenderer32.getStringWidth(str2.substring(value7, value8))
                        - 3.5F
                  )
               != 0.0F) {
               enabled3 = true;
            }

            Gui.processDouble9(
               4.0F + this.renderPos + FontManager.customFontRenderer32.getStringWidth(str2.substring(0, value7)) - amountF2 - 3.5F,
               this.renderPos3 + 2.0F - 5.0F + 4.0F,
               4.0F
                  + this.renderPos
                  + FontManager.customFontRenderer32.getStringWidth(str2.substring(0, value7))
                  - amountF2
                  + FontManager.customFontRenderer32.getStringWidth(str2.substring(value7, value8))
                  - 3.5F,
               this.renderPos3 + this.renderPos2 - 1.5F - 4.0F,
               -1877249537
            );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (str2.length() > 0) {
            if (condition) {
               str2.substring(0, value5);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            amountF6 = FontManager.customFontRenderer32
               .resolveIndex8(str2, amountF4 - amountF2 - 3.5F, amountF5 + -1.5F, this.transformIndex(value4, amountF3));
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (condition2) {
            if (condition3) {
               String str3 = "";
               int minVal = (int)Math.min(
                  255L,
                  (
                        System.currentTimeMillis() / 3L % 255L > 127L
                           ? Math.abs(Math.abs(System.currentTimeMillis() / 3L) % 255L - 255L)
                           : System.currentTimeMillis() / 3L % 255L
                     )
                     * 2L
               );
               int value9 = this.transformIndex(minVal > 127.5F ? -1 : 1090519039, amountF3);
               if (this.customFontRenderer32 > 0) {
                  str3 = str2.substring(0, this.customFontRenderer32);
               }

               if (!enabled3) {
                  if (this.customFontRenderer32 > this.customFontRenderer323) {
                     Gui.processDouble9(
                        this.renderPos + FontManager.customFontRenderer32.getStringWidth(str3) + 3.5F - amountF2 - 3.5F,
                        amountF5 - 5.0F,
                        this.renderPos + FontManager.customFontRenderer32.getStringWidth(str3) + 0.5F + 3.5F - amountF2 - 3.5F,
                        amountF5 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                        value9
                     );
                  } else {
                     Gui.processDouble9(
                        this.renderPos + FontManager.customFontRenderer32.getStringWidth(str3) + 4.0F - amountF2 - 3.5F,
                        amountF5 - 5.0F,
                        this.renderPos + FontManager.customFontRenderer32.getStringWidth(str3) + 4.5F - amountF2 - 3.5F,
                        amountF5 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                        value9
                     );
                  }
               }
            } else {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               int minVal2 = (int)Math.min(255.0F, System.currentTimeMillis() / 3L % 255L > 127L ? 255.0F : 127.5F);
               int value10 = this.transformIndex(minVal2 > 127.5F ? -1 : 1090519039, amountF3);
               if (!enabled3) {
                  Gui.processDouble9(
                     this.renderPos + FontManager.customFontRenderer32.getStringWidth(str2) + 4.5F - amountF2 - 4.0F,
                     amountF5 - 5.0F,
                     this.renderPos + FontManager.customFontRenderer32.getStringWidth(str2) + 0.5F + 4.5F - amountF2 - 4.0F,
                     amountF5 + 1.0F + FontManager.customFontRenderer32.getHeight() - 2.0F,
                     value10
                  );
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }

         if (!this.expanded4) {
         }

         if (enabled2) {
            HudRendererMinecraftUtil.renderOverlay2();
         }
      }
   }

   @Override
   public void setSelectionPos(int offsetPx5) {
      
      
      int customFontRenderer322 = this.predicate2.length();
      if (offsetPx5 > customFontRenderer322) {
         offsetPx5 = customFontRenderer322;
      }

      if (offsetPx5 < 0) {
         offsetPx5 = 0;
      }

      this.offsetPx5 = offsetPx5;
      if (this.customFontRenderer322 > customFontRenderer322) {
         this.customFontRenderer322 = customFontRenderer322;
      }

      float width = this.getWidth();
      String str = this.expanded5
         ? FontManager.customFontRenderer32.transformString3(this.predicate2.substring(this.customFontRenderer322), (int)width, false)
         : FontManager.customFontRenderer32.transformString(this.predicate2.substring(this.customFontRenderer322), (int)width, false);
      float amountF = str.length() + this.customFontRenderer322;
      if (offsetPx5 == this.customFontRenderer322) {
         this.customFontRenderer322 = this.customFontRenderer322
            - (
               this.expanded5
                  ? FontManager.customFontRenderer32.transformString3(this.predicate2, (int)width, true).length()
                  : FontManager.customFontRenderer32.transformString(this.predicate2, (int)width, true).length()
            );
      }

      if (offsetPx5 > amountF) {
         this.customFontRenderer322 = (int)(this.customFontRenderer322 + (offsetPx5 - amountF));
      } else if (offsetPx5 <= this.customFontRenderer322) {
         this.customFontRenderer322 = this.customFontRenderer322 - (this.customFontRenderer322 - offsetPx5);
      }

      this.customFontRenderer322 = MathHelper.clamp_int(this.customFontRenderer322, 0, customFontRenderer322);
   }

   @Override
   public void setMaxStringLength(int offsetPx3) {
      this.offsetPx3 = offsetPx3;
      if (this.predicate2.length() > offsetPx3) {
         this.predicate2 = this.predicate2.substring(0, offsetPx3);
      }
   }

   @Override
   public boolean getVisible() {
      return this.expanded7;
   }

   @Override
   public void setEnableBackgroundDrawing(boolean expanded6) {
      this.expanded6 = expanded6;
   }

   @Override
   public String getText() {
      return this.predicate2;
   }

   public CustomGuiTextField(int offsetPx4, FontRenderer font2, float renderPos, float renderPos3, float renderPos5, float renderPos2) {
      super(offsetPx4, font2, (int)renderPos, (int)renderPos3, (int)renderPos5, (int)renderPos2);
      this.expanded2 = true;
      this.expanded = true;
      this.offsetPx2 = 14737632;
      this.offsetPx7 = 7368816;
      this.expanded7 = true;
      this.predicate = Predicates.alwaysTrue();
      this.timerUtil = new TimerUtil();
      this.labelText = "";
      this.offsetPx4 = offsetPx4;
      this.renderPos = renderPos;
      this.renderPos3 = renderPos3;
      this.renderPos5 = renderPos5;
      this.renderPos2 = renderPos2;
   }

   @Override
   public int getSelectionEnd() {
      return this.offsetPx5;
   }

   @Override
   public void deleteWords(int value) {
      
      
      if (this.predicate2.length() != 0) {
         if (this.offsetPx5 != this.offsetPx) {
            this.writeText("");
         } else {
            this.deleteFromCursor(this.getNthWordFromCursor(value) - this.offsetPx);
         }
      }
   }

   @Override
   public void setTextColor(int offsetPx2) {
      this.offsetPx2 = offsetPx2;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      
      
      
      if (this.getVisible()) {
         boolean condition = mouseX >= this.renderPos
            && mouseX < this.renderPos + this.renderPos5
            && mouseY >= this.renderPos3
            && mouseY < this.renderPos3 + this.renderPos2 - 3.0F;
         if (this.expanded2) {
            if (!condition) {
               float amountF = mouseX - this.renderPos;
               if (this.expanded6) {
                  amountF += this.expanded5 ? 1 : 4;
               }

               if (this.expanded5) {
                  String transformString3 = FontManager.customFontRenderer32
                     .transformString3(this.predicate2.substring(this.customFontRenderer322), this.getWidth(), false);
                  this.setCursorPosition(FontManager.customFontRenderer32.transformString3(transformString3, (int)amountF, false).length() + this.customFontRenderer322);
                  this.customFontRenderer32 = FontManager.customFontRenderer32.transformString3(transformString3, (int)amountF, false).length()
                     + this.customFontRenderer322;
               } else {
                  String transformString = FontManager.customFontRenderer32
                     .transformString(this.predicate2.substring(this.customFontRenderer322), this.getWidth(), false);
                  this.setCursorPosition(
                     FontManager.customFontRenderer32.transformString(transformString, (int)amountF, false).length() + this.customFontRenderer322
                  );
                  this.customFontRenderer32 = FontManager.customFontRenderer32.transformString(transformString, (int)amountF, false).length()
                     + this.customFontRenderer322;
               }

               this.expanded3 = false;
               this.customFontRenderer322 = 0;
            }

            this.setFocused(condition);
         }

         if (this.expanded4 && condition && mouseButton == 0) {
            float amountF2 = mouseX - this.renderPos;
            if (this.expanded6) {
               amountF2 += this.expanded5 ? 1 : 4;
            }

            if (this.expanded5) {
               String transformString2 = FontManager.customFontRenderer32
                  .transformString3(this.predicate2.substring(this.customFontRenderer322), this.getWidth(), false);
               this.setCursorPosition(FontManager.customFontRenderer32.transformString3(transformString2, (int)amountF2, false).length() + this.customFontRenderer322);
               this.customFontRenderer32 = FontManager.customFontRenderer32.transformString3(transformString2, (int)amountF2, false).length()
                  + this.customFontRenderer322;
            } else {
               String transformString4 = FontManager.customFontRenderer32
                  .transformString(this.predicate2.substring(this.customFontRenderer322), this.getWidth(), false);
               this.setCursorPosition(
                  FontManager.customFontRenderer32.transformString(transformString4, (int)amountF2, false).length() + this.customFontRenderer322
               );
               this.customFontRenderer32 = FontManager.customFontRenderer32.transformString(transformString4, (int)amountF2, false).length()
                  + this.customFontRenderer322;
            }

            this.expanded3 = true;
         }
      }
   }

   @Override
   public int getNthWordFromCursor(int value) {
      return this.getNthWordFromPos(value, this.getCursorPosition());
   }

   @Override
   public boolean isFocused() {
      return this.expanded4;
   }

   @Override
   public void setCanLoseFocus(boolean expanded2) {
      this.expanded2 = expanded2;
   }

   @Override
   public int getMaxStringLength() {
      return this.offsetPx3;
   }

   @Override
   public void moveCursorBy(int value) {
      
      this.setCursorPosition(this.offsetPx5 + value);
   }

   @Override
   public void deleteFromCursor(int value) {
      
      
      if (this.predicate2.length() != 0) {
         if (this.offsetPx5 != this.offsetPx) {
            this.writeText("");
         } else {
            boolean condition = value < 0;
            int value2 = condition ? this.offsetPx + value : this.offsetPx;
            int value3 = condition ? this.offsetPx : this.offsetPx + value;
            String predicate2 = "";
            if (value2 >= 0) {
               predicate2 = this.predicate2.substring(0, value2);
            }

            if (value3 < this.predicate2.length()) {
               predicate2 = predicate2 + this.predicate2.substring(value3);
            }

            this.predicate2 = predicate2;
            if (condition) {
               this.moveCursorBy(value);
            }
         }
      }
   }

   public float resolveAngle(double amountD, double amountD2) {
      return (float)(amountD * Minecraft.getMinecraft().timer.renderPartialTicks + amountD2 * (1.0F - Minecraft.getMinecraft().timer.renderPartialTicks));
   }

   public void handleIndex3(int value, int value2, float amountF, boolean enabled) {
      
      
      this.renderIndex2(value, value2, amountF, false, true);
   }

   @Override
   public void setCursorPositionZero() {
      
      this.setCursorPosition(0);
   }

   @Override
   public void setCursorPosition(int offsetPx) {
      
      this.offsetPx = offsetPx;
      this.customFontRenderer32 = offsetPx;
      this.customFontRenderer323 = offsetPx;
      int count = this.predicate2.length();
      this.offsetPx = MathHelper.clamp_int(this.offsetPx, 0, count);
      this.setSelectionPos(this.offsetPx);
   }

   public void handleIndex4(int value, int value2) {
      
      
      this.handleIndex2(value, value2, 1.0F);
   }

   public void renderOverlay() {
      
      
      
      
      
      this.renderPos4 = this.textWidth;
      String substring = this.predicate2.substring(0, this.customFontRenderer322);
      this.textWidth = (float)(
         this.textWidth
            + (
               (
                        (
                              this.expanded5
                                 ? FontManager.customFontRenderer32.resolveDistance(substring)
                                 : FontManager.customFontRenderer32.getStringWidth(substring)
                           )
                           - this.textWidth
                     )
                     / (2.0)
                  + (0.01)
            )
      );
      if (Keyboard.isKeyDown(14)) {
         if (this.getText().length() > 0 && this.timerUtil.hasTimeElapsed(500L, false) && this.expanded4) {
            this.setText(this.getText().substring(0, this.getText().length() - 1));
         }
      } else {
         this.timerUtil.reset();
      }
   }

   private void handleAngle2(float amountF, float amountF2, float amountF3, float amountF4) {
      
      
      if (amountF < amountF3) {
         float amountF5 = amountF;
         amountF = amountF3;
         amountF3 = amountF5;
      }

      if (amountF2 < amountF4) {
         float amountF6 = amountF2;
         amountF2 = amountF4;
         amountF4 = amountF6;
      }

      if (amountF3 > this.renderPos + this.renderPos5) {
         amountF3 = this.renderPos + this.renderPos5;
      }

      if (amountF > this.renderPos + this.renderPos5) {
         amountF = this.renderPos + this.renderPos5;
      }

      Gui.processDouble9(amountF + 1.5F, amountF2 + 0.5F, amountF3 + 0.5F, amountF4 - 1.0F, -5386242);
   }

   @Override
   public void writeText(String str) {
      
      String predicate2 = "";
      String transformString = AllowedTextChars.transformString(str);
      int value = this.offsetPx < this.offsetPx5 ? this.offsetPx : this.offsetPx5;
      int value2 = this.offsetPx < this.offsetPx5 ? this.offsetPx5 : this.offsetPx;
      int value3 = this.offsetPx3 - this.predicate2.length() - (value - value2);
      if (this.predicate2.length() > 0) {
         predicate2 = predicate2 + this.predicate2.substring(0, value);
      }

      int value4;
      if (value3 < transformString.length()) {
         predicate2 = predicate2 + transformString.substring(0, value3);
         value4 = value3;
      } else {
         predicate2 = predicate2 + transformString;
         value4 = transformString.length();
      }

      if (this.predicate2.length() > 0 && value2 < this.predicate2.length()) {
         predicate2 = predicate2 + this.predicate2.substring(value2);
      }

      if (this.predicate.apply(predicate2)) {
         this.predicate2 = predicate2;
         this.moveCursorBy(value - this.offsetPx5 + value4);
      }
   }

   @Override
   public int getNthWordFromPos(int value, int value2) {
      return this.computeIntFromInt(value, value2, true);
   }
}
