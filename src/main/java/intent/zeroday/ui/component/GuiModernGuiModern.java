package intent.zeroday.ui.component;
import intent.zeroday.util.GuiFalseZeroDevelop;


import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class GuiModernGuiModern {
   public transient GuiModernConfigsHelper guiModernConfigsHelper;
   public transient Map<String, ModernConfigCard> lookupMap;

   public ModernConfigCard resolveModernConfigCard(File file) {
      
      
      ModernConfigCard modernConfigCard = new ModernConfigCard(file);
      return modernConfigCard.getName().equals("LF4Kt7xGH20vB") ? null : modernConfigCard;
   }

   public ModernConfigCard transformModernConfigCard(ModernConfigCard modernConfigCard) {
      
      if (modernConfigCard.getName().equals("LF4Kt7xGH20vB")) {
         return null;
      }

      this.lookupMap.put(modernConfigCard.getName(), modernConfigCard);
      return modernConfigCard;
   }

   public ModernConfigCard resolveModernConfigCard2(File file2) {
      
      
      ModernConfigCard modernConfigCard = new ModernConfigCard(file2);
      if (modernConfigCard.getName().equals("LF4Kt7xGH20vB")) {
         return null;
      }

      this.lookupMap.put(modernConfigCard.getName(), modernConfigCard);
      return modernConfigCard;
   }

   public void syncStorage() {
      
      
      
      this.lookupMap.clear();
      File[] fileArr;
      int length = (fileArr = GuiFalseZeroDevelop.getFile7().listFiles()).length;

      for (int idx = 0; idx < length; idx++) {
         File file3 = fileArr[idx];
         ModernConfigCard modernConfigCard = new ModernConfigCard(file3);
         if (!modernConfigCard.getName().equals("LF4Kt7xGH20vB")) {
            this.lookupMap.put(modernConfigCard.getName(), modernConfigCard);
         }
      }
   }

   public void updateModernConfigCard(ModernConfigCard modernConfigCard) {
      if (this.lookupMap.containsKey(modernConfigCard.name)) {
         this.lookupMap.remove(modernConfigCard.name);
      }

      modernConfigCard.syncStorage();
   }

   public void syncStorage2() {
      
      
      
      
      List list = this.lookupMap.keySet().stream().collect(Collectors.toList());
      File[] fileArr2;
         int length = (fileArr2 = GuiFalseZeroDevelop.getFile7().listFiles()).length;

         for (int idx = 0; idx < length; idx++) {
            File file4 = fileArr2[idx];
            ModernConfigCard modernConfigCard = new ModernConfigCard(file4);
            boolean enabled = modernConfigCard.getName().equals("LF4Kt7xGH20vB");
            if (!enabled) {
               boolean enabled2 = this.lookupMap.containsKey(modernConfigCard.getName());
               if (!enabled2) {
                  this.lookupMap.put(modernConfigCard.getName(), modernConfigCard);
               }

               boolean enabled3 = list.contains(modernConfigCard.getName());
               if (enabled3) {
                  list.remove(modernConfigCard.getName());
               }
            }
         }

         list.forEach(this.lookupMap::remove);
   }

   public GuiModernGuiModern() {
      
      
      
      this.lookupMap = new HashMap<>();
      this.guiModernConfigsHelper = new GuiModernConfigsHelper();
      this.syncStorage();
   }
}
