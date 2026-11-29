package intent.zeroday.ui.font;
import intent.zeroday.ui.font.CustomFontRenderer;
import java.io.InputStream;
import net.minecraft.util.ResourceLocation;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public final class FontManager {
   public static CustomFontRenderer customFontRenderer;
   public static CustomFontRenderer customFontRenderer2;
   public static Font font;
   public static Font fontRef;
   public static Minecraft minecraft = Minecraft.getMinecraft();
   public static FontRenderer fontRenderer = FontManager.minecraft.fontRendererObj;
   public static Font font2;
   public static Font font3;
   public static Font fontRef2;
   public static Font fontRef3;
   public static CustomFontRenderer customFontRenderer3;
   public static CustomFontRenderer customFontRenderer4;
   public static Font fontRef4;
   public static CustomFontRenderer customFontRenderer5;
   public static CustomFontRenderer customFontRenderer36;
   public static CustomFontRenderer customFontRenderer6;
   public static Font font4;
   public static CustomFontRenderer customFontRenderer7;
   public static CustomFontRenderer customFontRenderer8;
   public static CustomFontRenderer customFontRenderer9;
   public static CustomFontRenderer customFontRenderer10;
   public static CustomFontRenderer customFontRenderer11;
   public static Font font5;
   public static Font fontRef5;
   public static Font fontRef6;
   public static CustomFontRenderer customFontRenderer12;
   public static Font font6;
   public static Font font7;
   public static Font fontRef7;
   public static Font font8;
   public static CustomFontRenderer customFontRenderer13;
   public static Font fontRef8;
   public static Font font9;
   public static CustomFontRenderer customFontRenderer14;
   public static CustomFontRenderer customFontRenderer15;
   public static Font fontRef9;
   public static CustomFontRenderer customFontRenderer16;
   public static Font font10;
   public static CustomFontRenderer customFontRenderer17;
   public static CustomFontRenderer customFontRenderer18;
   public static CustomFontRenderer customFontRenderer19;
   public static Font fontRef10;
   public static Font font11;
   public static Font font12;
   public static Font fontRef11;
   public static CustomFontRenderer customFontRenderer20;
   public static Font fontRef12;
   public static Font font13;
   public static volatile int count;
   public static Font font14;
   public static Font font15;
   public static CustomFontRenderer customFontRenderer21;
   public static CustomFontRenderer customFontRenderer22;
   public static CustomFontRenderer customFontRenderer23;
   public static CustomFontRenderer customFontRenderer24;
   public static Font font16;
   public static Font font17;
   public static CustomFontRenderer customFontRenderer25;
   public static Font font18;
   public static CustomFontRenderer customFontRenderer26;
   public static CustomFontRenderer customFontRenderer27;
   public static CustomFontRenderer customFontRenderer28;
   public static Font fontRef13;
   public static Font font19;
   public static CustomFontRenderer customFontRenderer29;
   public static Font font20;
   public static Font font21;
   public static CustomFontRenderer customFontRenderer30;
   static Map<String, CustomFontRenderer> lookupMap = new HashMap<>();
   public static Font font22;
   static Map<String, Font> lookupMap2 = new HashMap<>();
   public static CustomFontRenderer customFontRenderer31;
   public static CustomFontRenderer customFontRenderer32;
   public static CustomFontRenderer customFontRenderer33;
   public static Font font23;
   public static CustomFontRenderer customFontRenderer34;
   public static CustomFontRenderer customFontRenderer35;

   public static final CustomFontRenderer resolveCustomFontRenderer(int value, String str) {
      
      
      
      
      Map map3 = lookupMap;
      String str2 = value + str;
      if (lookupMap.containsKey(str2)) {
            return lookupMap.get(value + str);
         }

         map3 = lookupMap2;
         str2 = "ZeroDay/" + str;

      CustomFontRenderer font24 = CustomFontRenderer.createFromFont(loadFontFromAsset(map3, str2, value), true);
      lookupMap.put(value + str, font24);
      return font24;
   }

   public static final boolean isReady() {
      
      int value = count;
      if (count >= 4) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public static final Font loadFontFromAsset(Map map, String str, int value) {
        
        
        
        Font font = null;
        
        Map map2 = map;
        String str2 = str;
        
        try {
            if (!map2.containsKey(str2)) {
                InputStream inputStream = Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation(str)).getInputStream();
                font = Font.createFont(0, inputStream);
                map.put(str, font);
                return font.deriveFont(0, value);
            }
            map2 = map;
            str2 = str;
            return ((Font)map2.get(str2)).deriveFont(0, value);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            return new Font("default", 0, 10);
        }
    }
}
