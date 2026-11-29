package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.item.ItemFood;
import net.minecraft.network.play.client.C03PacketPlayer;

public final class FastEat extends Module {
   public static boolean activeState = false;

   public FastEat() {
      super("FastEat", "Consume food faster.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.getHeldItem() != null
            && mc.thePlayer.getHeldItem().getItem() instanceof ItemFood
            && mc.thePlayer.getItemInUseCount() == 15
            && mc.thePlayer.onGround) {
            for (int idx = 0; idx < 15; idx++) {
               mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(false));
            }

            this.resetState2();
         }
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
