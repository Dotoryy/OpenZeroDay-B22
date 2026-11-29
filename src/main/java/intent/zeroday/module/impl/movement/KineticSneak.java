package intent.zeroday.module.impl.movement;

import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;

public final class KineticSneak extends Module {
   public transient boolean hasThePlayer;
   public static boolean activeState = false;

   public KineticSneak() {
      super("KineticSneak", "Always sneak server side when not moving.", 38, -16731141, Category.MOVEMENT);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            boolean moving = mc.thePlayer.isMoving();
            if (!moving && !mc.thePlayer.isSneaking() && !mc.thePlayer.isSprinting() && !this.hasThePlayer) {
               mc.thePlayer.sendQueue.addToSendQueueSilent(new C0BPacketEntityAction(mc.thePlayer, Action.START_SNEAKING));
               this.hasThePlayer = true;
               this.resetState2();
            }

            boolean moving2 = mc.thePlayer.isMoving();
            if ((moving2 || mc.thePlayer.isSprinting()) && !mc.thePlayer.isSneaking()) {
               mc.thePlayer.sendQueue.addToSendQueueSilent(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SNEAKING));
               this.hasThePlayer = false;
               this.resetState2();
            }
         }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (eventNetworkPacket.getPacket() instanceof C0BPacketEntityAction) {
         C0BPacketEntityAction c0BPacketEntityAction = (C0BPacketEntityAction)eventNetworkPacket.getPacket();
         if (c0BPacketEntityAction.getAction().equals(Action.START_SNEAKING)) {
            this.hasThePlayer = true;
            this.resetState2();
         }

         if (c0BPacketEntityAction.getAction().equals(Action.STOP_SNEAKING)) {
            this.hasThePlayer = false;
            this.resetState2();
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
