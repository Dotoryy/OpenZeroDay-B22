package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.module.KillAuraChestESP;
import java.util.Iterator;
import net.minecraft.entity.item.EntityItem;

public final class ItemESP extends Module {
   public static boolean activeState = false;
   public transient ModeSetting solidSetting;

   @Override
   public void renderOverlay() {
      
      if (this.isEnabled()) {
            for (Object target : mc.theWorld.loadedEntityList) {
               if (target instanceof EntityItem && target != mc.thePlayer) {
                  if (this.solidSetting.getMode().equals("Solid")) {
                     KillAuraChestESP.renderEntity3((EntityItem)target, 36);
                  } else {
                     KillAuraChestESP.renderEntity3((EntityItem)target, 37);
                  }
               }
            }
         }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public ItemESP() {
      super("ItemESP", "Draw a box around all dropped items.", 0, -597760, Category.RENDER);
      
      
      
      this.solidSetting = new ModeSetting("Color", this, "Distance", "Solid");
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
