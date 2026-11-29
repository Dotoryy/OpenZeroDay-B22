package intent.zeroday.util;
import intent.zeroday.wdl.handler.GuiWdlApiEntry;
import intent.zeroday.wdl.handler.GuiWdlApiHandler;


import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public final class EntityListExt implements GuiWdlApiHandler, GuiWdlApiEntry {
   @Override
   public String getString3() {
      return "Provides basic support for disabling holograms.";
   }

   @Override
   public String getString() {
      return null;
   }

   @Override
   public String resolveString(Entity entity2) {
      
      
      

      boolean matchesType = entity2 instanceof EntityArmorStand;
      if (matchesType) {
         boolean invisible = entity2.isInvisible();
         if (invisible && entity2.hasCustomName()) {
            return "Hologram";
         }
      }

      return null;
   }

   @Override
   public int resolveIndex(String str) {
      return -1;
   }

   @Override
   public String transformString(String str) {
      return null;
   }

   @Override
   public boolean canAcceptString(String str) {
      return true;
   }

   @Override
   public Multimap getMultimap() {
      HashMultimap hashMultimap = HashMultimap.create();
      hashMultimap.put("ArmorStand", "Hologram");
      return hashMultimap;
   }

   @Override
   public String getString2() {
      return "Hologram support";
   }

   @Override
   public String[] getStringArray() {
      return null;
   }

   @Override
   public String transformString2(String str) {
      
      String str2 = str;
      if (!str.equals("Hologram")) {
            return null;
         }

         str2 = "Other";

      return str2;
   }

   @Override
   public String getString4() {
      return "Pokechu22";
   }
}
