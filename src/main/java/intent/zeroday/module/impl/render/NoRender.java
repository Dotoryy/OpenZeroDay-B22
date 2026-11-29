package intent.zeroday.module.impl.render;

import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;

public final class NoRender extends Module {
   public static boolean hasLoadedEntityList = false;

   public void onPacket(EventPacket eventPacket) {
      if (eventPacket.getPacket() instanceof S0EPacketSpawnObject) {
         eventPacket.setCancelled(true);
      }

      if (mc.theWorld == null) {
         return;
      }

      for (Object target : mc.theWorld.loadedEntityList) {
         Entity entity2 = (Entity)target;
         if (entity2 instanceof EntityItem) {
            mc.theWorld.removeEntity(entity2);
         }
      }

      for (Object target2 : mc.theWorld.loadedEntityList) {
         Entity entity3 = (Entity)target2;
         if (entity3 instanceof EntityItem) {
            EntityItem entityItem = (EntityItem)entity3;
            entityItem.renderDistanceWeight = 0.0;
         }
      }
   }

   @Override
   public void onEnable() {
      hasLoadedEntityList = true;
   }

   public NoRender() {
      super("NoRender", "Remove lag by not rendering dropped items.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      if (mc.theWorld == null) {
         return;
      }
      for (Object target : mc.theWorld.loadedEntityList) {
         Entity entity4 = (Entity)target;
         if (entity4 instanceof EntityItem) {
            EntityItem entityItem2 = (EntityItem)entity4;
            entityItem2.renderDistanceWeight = 1.0;
         }
      }

      hasLoadedEntityList = false;
   }
}
