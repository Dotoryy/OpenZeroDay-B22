package intent.zeroday.util;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public final class CheatDetectionVELOCITYHelper {
   public transient boolean active;
   public transient List<CheatDetectionHelper> entries = Lists.newArrayList();
   public transient EntityPlayer entityPlayer;

   public String getString() {
      
      
      String str = "";

      for (CheatDetectionHelper cheatDetectionHelper : this.entries) {
         if (cheatDetectionHelper.cheatDetectionModeType.nameText.equals("VELOCITY")) {
            str = str + "AntiKnockback ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.contains("FLY") && !str.toLowerCase().contains("fly")) {
            str = str + "Fly ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.equals("SPEED")) {
            str = str + "Speed ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.contains("KILLAURA") && !str.toLowerCase().contains("killaura")) {
            str = str + "KillAura ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.contains("CRITICALS") && !str.toLowerCase().contains("criticals")) {
            str = str + "Criticals ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.contains("NOFALL") && !str.toLowerCase().contains("nofall")) {
            str = str + "NoFall ";
         }

         if (cheatDetectionHelper.cheatDetectionModeType.nameText.contains("AUTOARMOR") && !str.toLowerCase().contains("autoarmor")) {
            str = str + "AutoArmor ";
         }
      }

      return str;
   }

   public boolean isActive() {
      float amountF = 0.0F;
      amountF += this.getIndex2() * 10;
      amountF += this.getIndex() * 3;
      return amountF >= 100.0F;
   }

   public CheatDetectionVELOCITYHelper(EntityPlayer player2, CheatDetectionHelper cheatDetectionHelper2) {
      this.entityPlayer = player2;
      this.entries.add(cheatDetectionHelper2);
   }

   public int getIndex() {
      int value = 0;

      for (CheatDetectionHelper cheatDetectionHelper3 : this.entries) {
         value += cheatDetectionHelper3.count;
      }

      return value;
   }

   public CheatDetectionHelper resolveCheatDetectionHelper(CheatDetectionModeType cheatDetectionModeType2) {
      for (CheatDetectionHelper cheatDetectionHelper4 : this.entries) {
         if (cheatDetectionHelper4.cheatDetectionModeType == cheatDetectionModeType2) {
            return cheatDetectionHelper4;
         }
      }

      return null;
   }

   public String getString2() {
      
      String str = "";

      for (CheatDetectionHelper cheatDetectionHelper5 : this.entries) {
         str = str + cheatDetectionHelper5.cheatDetectionModeType.nameText + ", ";
      }

      return str.length() <= 2 ? "" : str.substring(0, str.length() - 2);
   }

   public int getIndex2() {
      return this.entries.size();
   }

   public boolean canAcceptCheatDetectionModeType(CheatDetectionModeType cheatDetectionModeType3) {
      for (CheatDetectionHelper cheatDetectionHelper6 : this.entries) {
         if (cheatDetectionHelper6.cheatDetectionModeType == cheatDetectionModeType3) {
            return true;
         }
      }

      return false;
   }

   public void updateCheatDetectionModeType(CheatDetectionModeType cheatDetectionModeType4) {
      this.entries.add(new CheatDetectionHelper(cheatDetectionModeType4));
   }
}
