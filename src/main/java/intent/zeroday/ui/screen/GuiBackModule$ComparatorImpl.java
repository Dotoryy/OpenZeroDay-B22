package intent.zeroday.ui.screen;

import java.util.Comparator;
import net.minecraft.client.Minecraft;

// $VF: synthetic class
public final class GuiBackModule$ComparatorImpl implements Comparator {

   public int compare(Object target, Object target2) {
      
      return this.resolveIndex((String)target, (String)target2);
   }

   public int resolveIndex(String str, String str2) {
      
      
      
      int textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(str);
      int textWidth2 = Minecraft.getMinecraft().fontRendererObj.getStringWidth(str2);
      if (textWidth < textWidth2) {
            return 1;
         }

         textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(str);
         textWidth2 = Minecraft.getMinecraft().fontRendererObj.getStringWidth(str2);

      return textWidth > textWidth2 ? -1 : 0;
   }
}
