package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.module.KillAuraChestESP;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;

public final class ChestESP extends Module {
   public transient ModeSetting solidSetting;
   public transient ModeSetting outlineSetting;
   public static boolean activeState = false;

   public ChestESP() {
      super("ChestESP", "See chest outlines through walls.", 0, -597760, Category.RENDER);
      
      
      
      this.outlineSetting = new ModeSetting("Mode", this, "Box", "Outline");
      this.solidSetting = new ModeSetting("Color", this, "Distance", "Rainbow", "Solid");
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void renderOverlay() {
      
      ChestESP chestESP = this;
         if (chestESP.isEnabled()) {
            this.setDisplayName(this.name + " \u00a77" + this.outlineSetting.getMode());

            for (Object target : mc.theWorld.loadedTileEntityList) {
               boolean matchesType = target instanceof TileEntityChest;
               if (matchesType && this.outlineSetting.getMode().equals("Box")) {
                  KillAuraChestESP.renderBlockPos(((TileEntityChest)target).getPos());
               } else {
                  boolean matchesType2 = target instanceof TileEntityEnderChest;
                  if (matchesType2 && this.outlineSetting.getMode().equals("Box")) {
                     KillAuraChestESP.renderBlockPos(((TileEntityEnderChest)target).getPos());
                  }
               }
            }
         }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
