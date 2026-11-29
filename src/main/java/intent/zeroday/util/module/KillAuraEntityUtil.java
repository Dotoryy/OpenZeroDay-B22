package intent.zeroday.util.module;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public final class KillAuraEntityUtil {
   public static final boolean canAcceptEntity(Entity entity2) {
      
      
      
      
      if (KillAuraCubecraftUtil.isActive2()) {
         String unformattedText = Minecraft.getMinecraft().thePlayer.getDisplayName().getUnformattedText();
         String replace = unformattedText.replace(Minecraft.getMinecraft().thePlayer.getName(), "").replace(" ", "").replace("\u00a7r", "");
         String unformattedText2 = entity2.getDisplayName().getUnformattedText();
         String[] textArr = unformattedText2.replace(entity2.getName(), "").replace(" ", "").replace("\u00a7r", "").split("\u00a7");
         String str = "";
         String[] textArr2 = textArr;
         int length = textArr.length;

         for (int idx = 0; idx < length; idx++) {
            String str2 = textArr2[idx];
            if (str2 != null && !str2.isEmpty()) {
               str = str2;
            }
         }

         return replace != "" && replace.replace("\u00a7", "").equalsIgnoreCase(str);
      } else {
         String unformattedText3 = Minecraft.getMinecraft().thePlayer.getDisplayName().getUnformattedText();
         String replace2 = unformattedText3.replace(Minecraft.getMinecraft().thePlayer.getName(), "");
         String unformattedText4 = entity2.getDisplayName().getUnformattedText();
         String replace3 = unformattedText4.replace(entity2.getName(), "");
         return replace2 != "" && replace2.equalsIgnoreCase(replace3);
      }
   }
}
