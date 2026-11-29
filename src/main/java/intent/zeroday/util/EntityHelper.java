package intent.zeroday.util;
import intent.zeroday.wdl.handler.GuiWdlApiEntry;
import intent.zeroday.wdl.handler.GuiWdlApiUtil;


import net.minecraft.entity.Entity;

public final class EntityHelper implements GuiWdlApiUtil, GuiWdlApiEntry {
   @Override
   public boolean canAcceptString(String str) {
      return true;
   }

   @Override
   public String[] getStringArray() {
      return null;
   }

   @Override
   public String getString() {
      return null;
   }

   @Override
   public boolean canAcceptEntity(Entity entity2) {
      
      int serverPosX = entity2.serverPosX;
      if (entity2.serverPosX == 0 && entity2.serverPosY == 0 && entity2.serverPosZ == 0) {
            return false;
         }

         serverPosX = 1;

      return (((serverPosX) & 1) != 0);
   }

   @Override
   public String transformString(String str) {
      return null;
   }

   private static final double resolveDistance(int value) {
      return value / (32.0);
   }

   @Override
   public String getString2() {
      return "Entity realigner";
   }

   @Override
   public void writeEntity(Entity entity3) {
      System.out.println("Realigning " + entity3);
      entity3.posX = resolveDistance(entity3.serverPosX);
      entity3.posY = resolveDistance(entity3.serverPosY);
      entity3.posZ = resolveDistance(entity3.serverPosZ);
      System.out.println("Realigned " + entity3);
   }

   @Override
   public String getString3() {
      return "Realigns entities to their serverside position to deal with entities that drift clientside (for example, boats).";
   }

   @Override
   public String getString4() {
      return "Pokechu22";
   }
}
