package intent.zeroday.module.impl.combat;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.item.ItemBow;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class FastBow extends Module {
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.isUsingItem()
            && mc.thePlayer.onGround
            && mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow
            && mc.thePlayer.getItemInUseDuration() == 7) {
            for (int idx = 0; idx < 3; idx++) {
               mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer());
            }

            mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, new BlockPos(0, 0, 0), EnumFacing.DOWN));
            mc.thePlayer.stopUsingItem();
            this.resetState2();
         }
      }
   }

   public FastBow() {
      super("FastBow", "Shoot the bow faster than normal.", 0, -1113857, Category.COMBAT);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
