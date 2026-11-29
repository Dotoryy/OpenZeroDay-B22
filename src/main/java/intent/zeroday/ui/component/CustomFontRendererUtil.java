package intent.zeroday.ui.component;

import intent.zeroday.ui.font.CustomFontRenderer;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.RenderingHints.Key;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public class CustomFontRendererUtil extends CustomFontRenderer {
   private transient float size;
   public transient DynamicTexture dynamicTexture;
   public transient Font font;
   public transient boolean active;
   public transient boolean active2;
   public transient int count;
   public transient FontGlyphMetrics[] fontGlyphMetricsArray;
   public transient int FONT_HEIGHT;

   public void renderFontGlyphMetricsArray(FontGlyphMetrics[] fontGlyphMetricsArray, char charCode, float amountF, float amountF2) throws ArrayIndexOutOfBoundsException {
      try {
         this.renderAngle(
            amountF,
            amountF2,
            fontGlyphMetricsArray[charCode].count3,
            fontGlyphMetricsArray[charCode].count4,
            fontGlyphMetricsArray[charCode].count,
            fontGlyphMetricsArray[charCode].count2,
            fontGlyphMetricsArray[charCode].count3,
            fontGlyphMetricsArray[charCode].count4
         );
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   public void renderFlag(boolean active2) {
      
      if (this.active2 != active2) {
         this.active2 = active2;
         this.dynamicTexture = this.resolveDynamicTexture(this.font, active2, this.active, this.fontGlyphMetricsArray);
      }
   }

   protected void renderAngle(float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3, float amountF4) {
      float amountF5 = amountF / this.size;
      float amountF6 = amountF2 / this.size;
      float amountF7 = amountF3 / this.size;
      float amountF8 = amountF4 / this.size;
      GL11.glTexCoord2f(amountF5 + amountF7, amountF6);
      GL11.glVertex2d(left + right, top);
      GL11.glTexCoord2f(amountF5, amountF6);
      GL11.glVertex2d(left, top);
      GL11.glTexCoord2f(amountF5, amountF6 + amountF8);
      GL11.glVertex2d(left, top + bottom);
      GL11.glTexCoord2f(amountF5, amountF6 + amountF8);
      GL11.glVertex2d(left, top + bottom);
      GL11.glTexCoord2f(amountF5 + amountF7, amountF6 + amountF8);
      GL11.glVertex2d(left + right, top + bottom);
      GL11.glTexCoord2f(amountF5 + amountF7, amountF6);
      GL11.glVertex2d(left + right, top);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   protected BufferedImage resolveBufferedImage(Font font2, boolean enabled, boolean enabled2, FontGlyphMetrics[] fontGlyphMetricsArray) {
      
      int size = (int)this.size;
      BufferedImage bufferedImage = new BufferedImage(size, size, 2);
      Graphics2D graphics2D = (Graphics2D)bufferedImage.getGraphics();
      graphics2D.setFont(font2);
      
      graphics2D.setColor(new Color(255, 255, 255, 0));
      graphics2D.fillRect(0, 0, size, size);
      graphics2D.setColor(Color.WHITE);
      graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, enabled2 ? RenderingHints.VALUE_FRACTIONALMETRICS_ON : RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
      Key key = RenderingHints.KEY_TEXT_ANTIALIASING;
      Graphics2D graphics2D2 = graphics2D;
      Graphics2D graphics2D3;
      Key key2;
      Object target;
      if (enabled) {
         graphics2D3 = graphics2D2;
         key2 = key;
         target = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;
      } else {
         graphics2D3 = graphics2D2;
         key2 = key;
         target = RenderingHints.VALUE_TEXT_ANTIALIAS_OFF;
      }

      graphics2D3.setRenderingHint(key2, target);
      Key key3 = RenderingHints.KEY_ANTIALIASING;
      Graphics2D graphics2D4 = graphics2D;
      Graphics2D graphics2D5;
      if (enabled) {
         graphics2D5 = graphics2D4;
         key2 = key3;
         target = RenderingHints.VALUE_ANTIALIAS_ON;
      } else {
         graphics2D5 = graphics2D4;
         key2 = key3;
         target = RenderingHints.VALUE_ANTIALIAS_OFF;
      }

      graphics2D5.setRenderingHint(key2, target);
      FontMetrics fontMetrics = graphics2D.getFontMetrics();
      int value = 0;
      int value2 = 0;
      int value3 = 1;
      int value4 = 0;
      if ((value4 >= fontGlyphMetricsArray.length)) {
         return bufferedImage;
      }

      do {
         char charCode = (char)value4;
         FontGlyphMetrics fontGlyphMetrics = new FontGlyphMetrics(this);
         Rectangle2D rectangle2D = fontMetrics.getStringBounds(String.valueOf(charCode), graphics2D);
         fontGlyphMetrics.count3 = rectangle2D.getBounds().width + 8;
         fontGlyphMetrics.count4 = rectangle2D.getBounds().height;
         int value5 = value2 + fontGlyphMetrics.count3;
         int value6 = size;
         int value7 = value5;
         int count4;
         int value8;
         if (value7 >= value6) {
               value2 = 0;
               value3 += value;
               value = 0;
            }

            count4 = fontGlyphMetrics.count4;
            value8 = value;

         int value9 = value8;
         int value10 = count4;
         int count2;
         int value11;
         if (value10 > value9) {
               value = fontGlyphMetrics.count4;
            }

            fontGlyphMetrics.count = value2;
            fontGlyphMetrics.count2 = value3;
            count2 = fontGlyphMetrics.count4;
            value11 = this.FONT_HEIGHT;

         int value12 = value11;
         int value13 = count2;
         int value14;
         int count3;
         if (value13 > value12) {
               this.FONT_HEIGHT = fontGlyphMetrics.count4;
            }

            fontGlyphMetricsArray[value4] = fontGlyphMetrics;
            graphics2D.drawString(String.valueOf(charCode), value2 + 2, value3 + fontMetrics.getAscent());
            value14 = value2;
            count3 = fontGlyphMetrics.count3;

         value2 = value14 + count3;
      } while (++value4 < fontGlyphMetricsArray.length);

      return bufferedImage;
   }

   public boolean isActive2() {
      return this.active2;
   }

   @Override
   public int resolveIndex4(String str) {
      int value = 0;

      for (char charCode : str.toCharArray()) {
         if (charCode < this.fontGlyphMetricsArray.length && charCode >= 0) {
            value += this.fontGlyphMetricsArray[charCode].count3 - 8 + this.count;
         }
      }

      return value / 2;
   }

   public CustomFontRendererUtil(Font font3, boolean active2, boolean active, boolean enabled) {
      super();
      
      
      this.size = 512.0F;
      this.fontGlyphMetricsArray = new FontGlyphMetrics[256];
      this.FONT_HEIGHT = -1;
      this.count = 0;
      if (enabled) {
         this.size = font3.getSize() * 15;
      }

      this.font = font3;
      this.active2 = active2;
      this.active = active;
      this.dynamicTexture = this.resolveDynamicTexture(font3, active2, active, this.fontGlyphMetricsArray);
   }

   public int resolveIndex11(String str) {
      
      
      return this.getHeight();
   }

   public void renderFlag2(boolean active) {
      
      if (this.active != active) {
         this.active = active;
         this.dynamicTexture = this.resolveDynamicTexture(this.font, this.active2, active, this.fontGlyphMetricsArray);
      }
   }

   public void renderFontGlyphMetricsArray2(FontGlyphMetrics[] fontGlyphMetricsArray, char charCode, float amountF, float amountF2) throws ArrayIndexOutOfBoundsException {
      try {
         this.renderAngle(
            amountF,
            amountF2,
            fontGlyphMetricsArray[charCode].count3,
            fontGlyphMetricsArray[charCode].count4,
            fontGlyphMetricsArray[charCode].count,
            fontGlyphMetricsArray[charCode].count2 + 0.2F,
            fontGlyphMetricsArray[charCode].count3,
            fontGlyphMetricsArray[charCode].count4 - 0.4F
         );
      } catch (Exception ex2) {
         ex2.printStackTrace();
      }
   }

   public boolean isActive() {
      return this.active;
   }

   public Font getFont() {
      return this.font;
   }

   public void renderFont(Font font4) {
      
      this.font = font4;
      this.dynamicTexture = this.resolveDynamicTexture(font4, this.active2, this.active, this.fontGlyphMetricsArray);
   }

   public DynamicTexture resolveDynamicTexture(Font font5, boolean enabled, boolean enabled2, FontGlyphMetrics[] fontGlyphMetricsArray) {
      
      
      BufferedImage bufferedImage2 = this.resolveBufferedImage(font5, enabled, enabled2, fontGlyphMetricsArray);

      try {
         return new DynamicTexture(bufferedImage2);
      } catch (Exception ex3) {
         ex3.printStackTrace();
         return null;
      }
   }
}
