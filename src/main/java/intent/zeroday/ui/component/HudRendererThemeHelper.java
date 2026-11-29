package intent.zeroday.ui.component;

import com.google.common.collect.Lists;
import intent.zeroday.ui.font.FontManager;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class HudRendererThemeHelper {
   public transient boolean expanded;
   public transient float renderPos;
   public transient List<HudThemeEntry> entries;
   public transient int offsetPx;
   
   public transient float renderPos2;
   public static HudRendererThemeHelper hudRendererThemeHelper;
   
   public transient float renderPos3;
   

   static {
      hudRendererThemeHelper = new HudRendererThemeHelper(325.0F, 325.0F, 1.0F, 2, true);
   }




   public int resolveIndex(ScaledResolution scaledRes, float amountF) {
      float amountF2 = 255.0F - Math.abs(scaledRes.getScaledWidth() / 2 - amountF) * 1.8F;
      Color color2 = new Color(255, 255, 255, (int)Math.min(Math.max(0.0F, amountF2), 255.0F));
      return color2.getRGB();
   }

   

   public HudRendererThemeHelper(float renderPos3, float renderPos, float renderPos2, int offsetPx, boolean expanded) {
      
      this.entries = Lists.newArrayList();
      this.renderPos3 = renderPos3;
      this.renderPos = renderPos;
      this.renderPos2 = renderPos2;
      this.offsetPx = offsetPx;
      this.expanded = expanded;
      this.entries.add(new HudThemeEntry("N", 1));
      this.entries.add(new HudThemeEntry("195", 2));
      this.entries.add(new HudThemeEntry("210", 2));
      this.entries.add(new HudThemeEntry("NE", 3));
      this.entries.add(new HudThemeEntry("240", 2));
      this.entries.add(new HudThemeEntry("255", 2));
      this.entries.add(new HudThemeEntry("E", 1));
      this.entries.add(new HudThemeEntry("285", 2));
      this.entries.add(new HudThemeEntry("300", 2));
      this.entries.add(new HudThemeEntry("SE", 3));
      this.entries.add(new HudThemeEntry("330", 2));
      this.entries.add(new HudThemeEntry("345", 2));
      this.entries.add(new HudThemeEntry("S", 1));
      this.entries.add(new HudThemeEntry("15", 2));
      this.entries.add(new HudThemeEntry("30", 2));
      this.entries.add(new HudThemeEntry("SW", 3));
      this.entries.add(new HudThemeEntry("60", 2));
      this.entries.add(new HudThemeEntry("75", 2));
      this.entries.add(new HudThemeEntry("W", 1));
      this.entries.add(new HudThemeEntry("105", 2));
      this.entries.add(new HudThemeEntry("120", 2));
      this.entries.add(new HudThemeEntry("NW", 3));
      this.entries.add(new HudThemeEntry("150", 2));
      this.entries.add(new HudThemeEntry("165", 2));
   }

   public void renderScaledResolution(ScaledResolution scaledRes2) {
      
      
      
      
      
      
      
      
      
      this.renderOverlay();
      

      boolean expanded = this.expanded;
      if (expanded) {
         GlStateManager.enableBlend();
         Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/theme-assets/Jello/CompassShadow.png"));
         Gui.processDouble10(scaledRes2.getScaledWidth() / 2 - 162.75F, (-8.0), 0.0, 0.0, 325.5, 76.5, 325.5, 76.5);
      }

      float amountF = scaledRes2.getScaledWidth() / 2;
      int value = 0;
      int value2 = 0;
      int value3 = 0;
      int value4 = 0;
      
      float amountF2 = Minecraft.getMinecraft().thePlayer.rotationYaw % 360.0F * 2.0F + 1080.0F;

      for (HudThemeEntry hudThemeEntry : this.entries) {
         float amountF3 = amountF + value * 30 - amountF2;
         byte byteData = 1;
         int count = hudThemeEntry.count;
         float amountF4 = count == byteData
            ? amountF3 - FontManager.customFontRenderer33.resolveIndex4(hudThemeEntry.nameText) / 2
            : (
               hudThemeEntry.count == 2
                  ? amountF3 - FontManager.customFontRenderer18.resolveIndex4(hudThemeEntry.nameText) / 2
                  : amountF3 - FontManager.customFontRenderer22.resolveIndex4(hudThemeEntry.nameText) / 2
            );
         int value5 = this.resolveIndex(scaledRes2, amountF4);
         boolean condition = value5 != 16777215;
         int value6 = this.resolveIndex(scaledRes2, amountF4);
         byte byteData2 = 1;
         int count2 = hudThemeEntry.count;
         if (count2 == byteData2 && value6 != 16777215) {
            if (condition) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer33.resolveIndex2(hudThemeEntry.nameText, (double)amountF4, 25.0F, this.resolveIndex(scaledRes2, amountF4));
            }

            value2++;
         }

         byte byteData3 = 2;
         int count3 = hudThemeEntry.count;
         if (count3 == byteData3 && value6 != 16777215) {
            if (condition) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Gui.processDouble9(amountF3 - 0.5F, 29.0, amountF3 + 0.5F, 34.0, this.resolveIndex(scaledRes2, amountF4));
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer18.resolveIndex2(hudThemeEntry.nameText, (double)amountF4, 37.5F, this.resolveIndex(scaledRes2, amountF4));
            }

            value4++;
         }

         byte byteData4 = 3;
         int count4 = hudThemeEntry.count;
         if (count4 == byteData4 && value6 != 16777215) {
            boolean enabled = condition;
            if (enabled) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer22
                  .resolveIndex2(
                     hudThemeEntry.nameText,
                     (double)amountF4,
                     (float)(25 + FontManager.customFontRenderer33.getHeight() / 2 - FontManager.customFontRenderer22.getHeight() / 2),
                     this.resolveIndex(scaledRes2, amountF4)
                  );
            }

            value3++;
         }

         value++;
      }

      Iterator iter = this.entries.iterator();

      for (Iterator iter2 = iter; iter2.hasNext(); value++) {
         HudThemeEntry hudThemeEntry2 = (HudThemeEntry)iter2.next();
         float amountF5 = amountF + value * 30 - amountF2;
         float amountF6 = hudThemeEntry2.count == 1
            ? amountF5 - FontManager.customFontRenderer33.resolveIndex4(hudThemeEntry2.nameText) / 2
            : (
               hudThemeEntry2.count == 2
                  ? amountF5 - FontManager.customFontRenderer18.resolveIndex4(hudThemeEntry2.nameText) / 2
                  : amountF5 - FontManager.customFontRenderer22.resolveIndex4(hudThemeEntry2.nameText) / 2
            );
         boolean condition2 = this.resolveIndex(scaledRes2, amountF6) != 16777215;
         if (hudThemeEntry2.count == 1) {
            if (condition2) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer33.resolveIndex2(hudThemeEntry2.nameText, (double)amountF6, 25.0F, this.resolveIndex(scaledRes2, amountF6));
            }

            value2++;
         }

         if (hudThemeEntry2.count == 2) {
            if (condition2) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Gui.processDouble9(amountF5 - 0.5F, 29.0, amountF5 + 0.5F, 34.0, this.resolveIndex(scaledRes2, amountF6));
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer18.resolveIndex2(hudThemeEntry2.nameText, (double)amountF6, 37.5F, this.resolveIndex(scaledRes2, amountF6));
            }

            value4++;
         }

         if (hudThemeEntry2.count == 3) {
            if (condition2) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer22
                  .resolveIndex2(
                     hudThemeEntry2.nameText,
                     (double)amountF6,
                     (float)(25 + FontManager.customFontRenderer33.getHeight() / 2 - FontManager.customFontRenderer22.getHeight() / 2),
                     this.resolveIndex(scaledRes2, amountF6)
                  );
            }

            value3++;
         }
      }

      for (HudThemeEntry hudThemeEntry3 : this.entries) {
         float amountF7 = amountF + value * 30 - amountF2;
         float amountF8 = hudThemeEntry3.count == 1
            ? amountF7 - FontManager.customFontRenderer33.resolveIndex4(hudThemeEntry3.nameText) / 2
            : (
               hudThemeEntry3.count == 2
                  ? amountF7 - FontManager.customFontRenderer18.resolveIndex4(hudThemeEntry3.nameText) / 2
                  : amountF7 - FontManager.customFontRenderer22.resolveIndex4(hudThemeEntry3.nameText) / 2
            );
         boolean condition3 = this.resolveIndex(scaledRes2, amountF8) != 16777215;
         if (hudThemeEntry3.count == 1) {
            if (condition3) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer33.resolveIndex2(hudThemeEntry3.nameText, (double)amountF8, 25.0F, this.resolveIndex(scaledRes2, amountF8));
            }

            value2++;
         }

         if (hudThemeEntry3.count == 2) {
            if (condition3) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Gui.processDouble9(amountF7 - 0.5F, 29.0, amountF7 + 0.5F, 34.0, this.resolveIndex(scaledRes2, amountF8));
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer18.resolveIndex2(hudThemeEntry3.nameText, (double)amountF8, 37.5F, this.resolveIndex(scaledRes2, amountF8));
            }

            value4++;
         }

         if (hudThemeEntry3.count == 3) {
            if (condition3) {
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               FontManager.customFontRenderer22
                  .resolveIndex2(
                     hudThemeEntry3.nameText,
                     (double)amountF8,
                     (float)(25 + FontManager.customFontRenderer33.getHeight() / 2 - FontManager.customFontRenderer22.getHeight() / 2),
                     this.resolveIndex(scaledRes2, amountF8)
                  );
            }

            value3++;
         }

         value++;
      }
   }

   public void renderOverlay() {
      GlStateManager.disableAlpha();
      GlStateManager.enableBlend();
   }
}
