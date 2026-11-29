package intent.zeroday.ui.component;

import intent.zeroday.ui.font.CustomFontRenderer;
import net.minecraft.client.Minecraft;

public final class HudRendererMinecraftHelper {
   public transient Minecraft minecraft = Minecraft.getMinecraft();

   public static final void renderString(String str, float amountF, float amountF2, int value, CustomFontRenderer font2, boolean enabled) {
      
      
      
      if (enabled) {
         font2.resolveIndex5(str, amountF, amountF2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.computeIntFromString2(str, (int)amountF, amountF2, value);
      }
   }

   public static final void renderString2(String str, float amountF, float amountF2, int value, CustomFontRenderer font3, boolean enabled) {
      
      
      
      if (enabled) {
         font3.resolveAngle(str, (double)amountF, (double)amountF2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.processString(str, (int)amountF, amountF2, value);
      }
   }

   public static final void renderString3(String str, float amountF, float amountF2, int value, CustomFontRenderer font4, boolean enabled) {
      
      
      
      
      if (enabled) {
         font4.resolveAngle(str, (double)amountF, (double)amountF2, value);
         return;
      }

      Minecraft.getMinecraft().fontRendererObj.processString(str, (int)amountF, amountF2, value);
   }

   public static final void renderString4(String str, float amountF, float amountF2, int value, CustomFontRenderer font5, boolean enabled) {
      
      
      
      if (enabled) {
         font5.resolveIndex9(str, amountF, amountF2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(str, amountF, amountF2, value);
      }
   }

   public static final int resolveIndex(String str, CustomFontRenderer font6, boolean enabled) {
      
      
      
      return enabled ? font6.resolveIndex4(str) : Minecraft.getMinecraft().fontRendererObj.getStringWidth(str);
   }

   public static final void renderString5(String str, float amountF, float amountF2, int value, CustomFontRenderer font7, boolean enabled) {
      
      
      
      
      if (enabled) {
            font7.resolveIndex2(str, (double)amountF, amountF2, value);
         } else {
            Minecraft.getMinecraft().fontRendererObj.computeIntFromString(str, (int)amountF, amountF2, value);
         }
   }

   public static final void renderString6(String str, float amountF, float amountF2, int value, CustomFontRenderer font8, boolean enabled) {
      
      
      
      if (enabled) {
         font8.resolveIndex8(str, amountF, amountF2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.computeIntFromString(str, (int)amountF, amountF2, value);
      }
   }

   public static final void renderString7(String str, float amountF, float amountF2, int value, CustomFontRenderer font9, boolean enabled) {
      
      
      
      if (enabled) {
         font9.resolveIndex10(str, amountF, amountF2, value);
      } else {
         Minecraft.getMinecraft().fontRendererObj.computeIntFromString(str, (int)amountF, amountF2, value);
      }
   }
}
